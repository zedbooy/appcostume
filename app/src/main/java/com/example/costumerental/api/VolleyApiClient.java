package com.example.costumerental.api;

import android.content.Context;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;

/**
 * Volley API Client Singleton
 * Manages the request queue for all network operations
 */
public class VolleyApiClient {

    private static VolleyApiClient instance;
    private RequestQueue requestQueue;
    private static Context ctx;

    // Base URL for Laravel API
    // Base URL for Laravel API (via localtunnel)
    public static final String BASE_URL = "http://192.168.1.13:8000/api/";

    private VolleyApiClient(Context context) {
        ctx = context;
        requestQueue = getRequestQueue();
    }

    public static synchronized VolleyApiClient getInstance(Context context) {
        if (instance == null) {
            instance = new VolleyApiClient(context);
        }
        return instance;
    }

    public RequestQueue getRequestQueue() {
        if (requestQueue == null) {
            // getApplicationContext() is key, it keeps you from leaking the
            // Activity or BroadcastReceiver if someone passes one in.
            requestQueue = Volley.newRequestQueue(ctx.getApplicationContext());
        }
        return requestQueue;
    }

    public <T> void addToRequestQueue(Request<T> req) {
        getRequestQueue().add(req);
    }
}
