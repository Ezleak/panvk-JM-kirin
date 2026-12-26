package org.ezleak.panvk.launcherdriver;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public final class DriverInfoActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView message = new TextView(this);
        message.setGravity(Gravity.CENTER);
        message.setPadding(24, 24, 24, 24);
        message.setText("PanVK Vulkan driver for Mali GPUs using the Arm kbase kernel driver.\n\n"
                + "Select PanVK Mali (kbase) in FoldCraftLauncher or ZalithLauncher 2. "
                + "This is a Vulkan driver, not a standalone OpenGL renderer.");
        setContentView(message);
    }
}
