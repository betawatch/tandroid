// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y7c implements SensorEventListener {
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
            l8c.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            l8c.h = ceil;
        }
        if (ceil > l8c.q) {
            if (l8c.k) {
                l8c.k = false;
                cn.r(l8c.m);
            }
            if (l8c.j) {
                return;
            }
            l8c.j = true;
            cn.h3(l8c.l, Math.abs(l8c.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController x = MediaController.x();
        if (x.M) {
            if (x.I()) {
                return;
            }
            fi7 fi7Var = x.y0;
            if (fi7Var != null && (fi7.d5(fi7Var.k) || x.y0.s4())) {
                return;
            }
        }
        if (l8c.j) {
            l8c.j = false;
            cn.r(l8c.l);
        }
        if (l8c.k) {
            return;
        }
        l8c.k = true;
        cn.h3(l8c.m, Math.abs(l8c.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
