package org.godotengine.godot.plugin;

import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import org.godotengine.godot.Godot;
import org.godotengine.godot.plugin.GodotPlugin;
import org.godotengine.godot.plugin.UsedByGodot;

public class Share extends GodotPlugin {

    public Share(Godot godot) {
        super(godot);
    }

    @Override
    public String getPluginName() {
        return "Share";
    }

    @UsedByGodot
    public void shareText(String text) {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, text);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        getActivity().startActivity(Intent.createChooser(intent, "Share"));
    }

    @UsedByGodot
    public void shareFile(String path, String mimeType) {
        try {
            File file = new File(path);
            if (!file.exists()) {
                return;
            }
            String authority = getActivity().getPackageName() + ".provider";
            Uri uri = FileProvider.getUriForFile(getActivity(), authority, file);
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType(mimeType);
            intent.putExtra(Intent.EXTRA_STREAM, uri);
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            getActivity().startActivity(Intent.createChooser(intent, "Share"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
