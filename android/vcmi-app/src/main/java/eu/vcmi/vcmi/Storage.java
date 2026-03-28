package eu.vcmi.vcmi;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import eu.vcmi.vcmi.util.Log;

public class Storage
{
    private static final String PREFS_NAME = "VCMI_STORAGE";
    private static final String KEY_SELECTED_STORAGE = "selected_storage_path";

    public static File getVcmiDataDir(Context context)
    {
        String savedPath = getSelectedStoragePath(context);
        if (savedPath != null)
        {
            File customRoot = new File(savedPath);
            if (customRoot.exists() || customRoot.mkdirs())
            {
                return new File(customRoot, Const.VCMI_DATA_ROOT_FOLDER_NAME);
            }
        }

        File root = context.getExternalFilesDir(null);
        if (root == null)
        {
            Log.e("External files dir is null!");
            return new File(context.getFilesDir(), Const.VCMI_DATA_ROOT_FOLDER_NAME);
        }
        return new File(root, Const.VCMI_DATA_ROOT_FOLDER_NAME);
    }

    public static String[] getAvailableStoragePaths(Context context)
    {
        List<String> paths = new ArrayList<>();
        File[] externalFilesDirs = context.getExternalFilesDirs(null);
        for (File dir : externalFilesDirs)
        {
            if (dir != null)
            {
                paths.add(dir.getAbsolutePath());
            }
        }
        return paths.toArray(new String[0]);
    }

    public static String getStorageLabel(Context context, String path)
    {
        File file = new File(path);
        if (Environment.isExternalStorageEmulated(file))
        {
            return "Internal Storage";
        }
        return "SD Card (" + file.getName() + ")";
    }

    public static String getSelectedStoragePath(Context context)
    {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getString(KEY_SELECTED_STORAGE, null);
    }

    public static void setSelectedStoragePath(Context context, String path)
    {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY_SELECTED_STORAGE, path).apply();
    }
}
