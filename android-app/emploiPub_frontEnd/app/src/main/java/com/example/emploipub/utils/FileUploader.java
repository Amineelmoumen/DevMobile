package com.example.emploipub.utils;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class FileUploader {

    public interface UploadListener {
        void onUploadSuccess(String response);
        void onUploadError(String error);
        void onProgress(int progress);
    }

    public static void uploadFile(Context context, Uri fileUri, String title,
                                  String uploadUrl, String token, UploadListener listener) {
        new UploadTask(context, fileUri, title, uploadUrl, token, listener).execute();
    }

    private static class UploadTask extends AsyncTask<Void, Integer, String> {
        private Context context;
        private Uri fileUri;
        private String title;
        private String uploadUrl;
        private String token;
        private UploadListener listener;
        private Exception exception;

        public UploadTask(Context context, Uri fileUri, String title,
                          String uploadUrl, String token, UploadListener listener) {
            this.context = context;
            this.fileUri = fileUri;
            this.title = title;
            this.uploadUrl = uploadUrl;
            this.token = token;
            this.listener = listener;
        }

        @Override
        protected String doInBackground(Void... voids) {
            try {
                // Convertir Uri en File
                File file = getFileFromUri(context, fileUri);
                if (file == null) {
                    return "Erreur: Impossible de lire le fichier";
                }

                // Créer le client HTTP
                OkHttpClient client = new OkHttpClient();

                // Créer le body multipart
                RequestBody requestBody = new MultipartBody.Builder()
                        .setType(MultipartBody.FORM)
                        .addFormDataPart("title", title)
                        .addFormDataPart("file", file.getName(),
                                RequestBody.create(MediaType.parse("application/pdf"), file))
                        .build();

                // Créer la requête
                Request request = new Request.Builder()
                        .url(uploadUrl)
                        .post(requestBody)
                        .addHeader("Authorization", "Bearer " + token)
                        .addHeader("Accept", "application/json")
                        .build();

                // Exécuter la requête
                Response response = client.newCall(request).execute();

                if (response.isSuccessful()) {
                    return response.body().string();
                } else {
                    return "Erreur: " + response.code() + " - " + response.message();
                }

            } catch (Exception e) {
                exception = e;
                return "Erreur: " + e.getMessage();
            }
        }

        @Override
        protected void onPostExecute(String result) {
            if (exception != null) {
                listener.onUploadError(exception.getMessage());
            } else if (result.startsWith("Erreur")) {
                listener.onUploadError(result);
            } else {
                listener.onUploadSuccess(result);
            }
        }

        @Override
        protected void onProgressUpdate(Integer... values) {
            if (listener != null) {
                listener.onProgress(values[0]);
            }
        }

        private File getFileFromUri(Context context, Uri uri) {
            try {
                InputStream inputStream = context.getContentResolver().openInputStream(uri);
                if (inputStream == null) return null;

                // Créer un fichier temporaire
                File file = new File(context.getCacheDir(), "temp_cv.pdf");
                FileOutputStream outputStream = new FileOutputStream(file);

                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }

                outputStream.close();
                inputStream.close();
                return file;

            } catch (IOException e) {
                Log.e("FileUploader", "Error getting file from URI", e);
                return null;
            }
        }
    }
}