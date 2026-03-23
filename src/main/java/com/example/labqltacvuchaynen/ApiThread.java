package com.example.labqltacvuchaynen;

import android.content.Context;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiThread extends Thread {
    String apiUrl;
    Context context;
    public ApiThread(String apiUrl, Context context){
        this.apiUrl = apiUrl;
        this.context = context;
    }

    @Override
    public void run(){
        try{
            URL url = new URL(apiUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();

//          Doc du lieu tu api
            InputStream inputStream = connection.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

            StringBuilder response = new StringBuilder();
            String line;

//          Doc tung dong du lieu
            while((line = reader.readLine()) != null){
                response.append(line);
            }
            JSONObject jsonObject = new JSONObject(response.toString());
            String quote = jsonObject.getString("quote");
            String author = jsonObject.getString("author");

            ((MainActivity)context).runOnUiThread(()->{
                ((MainActivity)context).textView.setText("\""+quote+"\""+"\n"+" by "+ author);
            });
            reader.close();
            inputStream.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
