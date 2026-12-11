// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vvb implements SensorEventListener {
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
            jwb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            jwb.h = ceil;
        }
        if (ceil > jwb.q) {
            if (jwb.k) {
                jwb.k = false;
                am.r(jwb.m);
            }
            if (jwb.j) {
                return;
            }
            jwb.j = true;
            am.g3(jwb.l, Math.abs(jwb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController y = MediaController.y();
        if (y.J) {
            if (y.J()) {
                return;
            }
            ca7 ca7Var = y.v0;
            if (ca7Var != null && (ca7.R4(ca7Var.k) || y.v0.h4())) {
                return;
            }
        }
        if (jwb.j) {
            jwb.j = false;
            am.r(jwb.l);
        }
        if (jwb.k) {
            return;
        }
        jwb.k = true;
        am.g3(jwb.m, Math.abs(jwb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
