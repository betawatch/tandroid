// default package

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class xs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaController b;

    public /* synthetic */ xs6(MediaController mediaController, byte b) {
        this.a = b;
        this.b = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        MediaController mediaController = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                try {
                    mediaController.q0 = li7.e1().getFloat("playbackSpeed", 1.0f);
                    mediaController.r0 = li7.e1().getFloat("musicPlaybackSpeed", 1.0f);
                    mediaController.s0 = li7.e1().getFloat("fastPlaybackSpeed", 1.8f);
                    mediaController.t0 = li7.e1().getFloat("fastMusicPlaybackSpeed", 1.8f);
                    SensorManager sensorManager = (SensorManager) a.b.getSystemService("sensor");
                    mediaController.c = sensorManager;
                    mediaController.h = sensorManager.getDefaultSensor(10);
                    Sensor defaultSensor = mediaController.c.getDefaultSensor(9);
                    mediaController.n = defaultSensor;
                    if (mediaController.h == null || defaultSensor == null) {
                        if (o21.a) {
                            lf4.b("gravity or linear sensor not found");
                        }
                        mediaController.f = mediaController.c.getDefaultSensor(1);
                        mediaController.h = null;
                        mediaController.n = null;
                    }
                    mediaController.e = mediaController.c.getDefaultSensor(8);
                    mediaController.d = ((PowerManager) a.b.getSystemService("power")).newWakeLock(32, "telegram:proximity_lock");
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                try {
                    ht6 ht6Var = new ht6(mediaController);
                    TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                    if (telephonyManager != null) {
                        telephonyManager.listen(ht6Var, 32);
                        break;
                    }
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.J1;
                for (int i = 0; i < 4; i++) {
                    ru7.f(i).a(mediaController, ru7.a2);
                    ru7.f(i).a(mediaController, ru7.T1);
                    ru7.f(i).a(mediaController, 1);
                    ru7.f(i).a(mediaController, 7);
                    ru7.f(i).a(mediaController, 44);
                    ru7.f(i).a(mediaController, 76);
                    ru7.f(i).a(mediaController, 35);
                    ru7.f(i).a(mediaController, ru7.X3);
                    ru7.e().a(mediaController, ru7.M4);
                }
                break;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.J1;
                Sensor sensor = mediaController.h;
                if (sensor != null) {
                    mediaController.c.unregisterListener(mediaController, sensor);
                }
                Sensor sensor2 = mediaController.n;
                if (sensor2 != null) {
                    mediaController.c.unregisterListener(mediaController, sensor2);
                }
                Sensor sensor3 = mediaController.f;
                if (sensor3 != null) {
                    mediaController.c.unregisterListener(mediaController, sensor3);
                }
                mediaController.c.unregisterListener(mediaController, mediaController.e);
                break;
            default:
                ConcurrentHashMap concurrentHashMap4 = MediaController.J1;
                Sensor sensor4 = mediaController.n;
                if (sensor4 != null) {
                    mediaController.c.registerListener(mediaController, sensor4, 30000);
                }
                Sensor sensor5 = mediaController.h;
                if (sensor5 != null) {
                    mediaController.c.registerListener(mediaController, sensor5, 30000);
                }
                Sensor sensor6 = mediaController.f;
                if (sensor6 != null) {
                    mediaController.c.registerListener(mediaController, sensor6, 30000);
                }
                mediaController.c.registerListener(mediaController, mediaController.e, 3);
                break;
        }
    }
}
