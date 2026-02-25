package com.safebox.mbl.progress;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;

public class ProgressNotify extends DialogFragment {

    private ProgressDialog progressDialog;

    private static ProgressNotify instance;

    private ProgressNotify() {}

    public static ProgressNotify get() {
        if(instance == null) {
            instance = new ProgressNotify();
        }
        return instance;
    }

    @Override
    public Dialog onCreateDialog(final Bundle savedInstanceState) {

        progressDialog = new ProgressDialog(getActivity());
        this.setStyle(STYLE_NO_TITLE, getTheme()); // You can use styles or inflate a view
        progressDialog.setMessage("Communicating with server.."); // set your messages if not inflated from XML

        progressDialog.setCancelable(false);

        return progressDialog;
    }
}
