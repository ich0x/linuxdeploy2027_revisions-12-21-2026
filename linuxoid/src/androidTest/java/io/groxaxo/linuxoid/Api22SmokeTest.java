package io.groxaxo.linuxoid;

import static org.junit.Assert.*;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class Api22SmokeTest {
  @Test
  public void mainActivityLaunchesOnAndroid511() {
    assertEquals("This smoke test must run on Android 5.1.1", 22, Build.VERSION.SDK_INT);
    android.app.Instrumentation instrumentation =
        InstrumentationRegistry.getInstrumentation();
    Intent intent =
        new Intent(instrumentation.getTargetContext(), MainActivity.class)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
    Activity activity = instrumentation.startActivitySync(intent);
    try {
      assertNotNull(activity);
      assertFalse(activity.isFinishing());
    } finally {
      instrumentation.runOnMainSync(activity::finish);
    }
  }
}
