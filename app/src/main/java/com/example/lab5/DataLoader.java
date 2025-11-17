package com.example.lab5;

import android.os.AsyncTask;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class DataLoader extends AsyncTask<String, Void, ArrayList<CurrencyRate>> {

    public interface DataLoadListener {
        void onDataLoaded(ArrayList<CurrencyRate> data);
        void onError(String msg);
    }

    DataLoadListener listener;

    public DataLoader(DataLoadListener l) {
        listener = l;
    }

    @Override
    protected ArrayList<CurrencyRate> doInBackground(String... urls) {
        try {
            URL url = new URL(urls[0]);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.connect();

            InputStream stream = conn.getInputStream();

            return Parser.parseXml(stream);

        } catch (Exception e) {
            return null;
        }
    }

    @Override
    protected void onPostExecute(ArrayList<CurrencyRate> data) {
        if (data != null) {
            listener.onDataLoaded(data);
        } else {
            listener.onError("Failed to load data");
        }
    }
}
