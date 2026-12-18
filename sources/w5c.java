// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w5c implements SensorEventListener {
    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float ceil;
        float f = sensorEvent.values[0];
        if (f <= 0.0f) {
            f = 0.1f;
        }
        if (a.x || !a.w) {
            return;
        }
        if (f > 500.0f) {
            ceil = 1.0f;
            j6c.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            j6c.h = ceil;
        }
        if (ceil > j6c.q) {
            if (j6c.k) {
                j6c.k = false;
                cm.r(j6c.m);
            }
            if (j6c.j) {
                return;
            }
            j6c.j = true;
            cm.g3(j6c.l, Math.abs(j6c.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController x = MediaController.x();
        if (x.M) {
            if (x.I()) {
                return;
            }
            ug7 ug7Var = x.y0;
            if (ug7Var != null && (ug7.W4(ug7Var.k) || x.y0.l4())) {
                return;
            }
        }
        if (j6c.j) {
            j6c.j = false;
            cm.r(j6c.l);
        }
        if (j6c.k) {
            return;
        }
        j6c.k = true;
        cm.g3(j6c.m, Math.abs(j6c.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
