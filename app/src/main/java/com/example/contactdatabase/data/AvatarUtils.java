package com.example.contactdatabase.data;

import com.example.contactdatabase.R;

public class AvatarUtils {
    public static int toResId(String name) {
        if (name == null) return R.drawable.boy;
        switch (name) {
            case "Girl":  return R.drawable.girl;
            default:      return R.drawable.boy;
        }
    }
}
