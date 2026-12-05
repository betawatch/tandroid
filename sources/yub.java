// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yub implements SensorEventListener {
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
            lvb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            lvb.h = ceil;
        }
        if (ceil > lvb.q) {
            if (lvb.k) {
                lvb.k = false;
                pl.r(lvb.m);
            }
            if (lvb.j) {
                return;
            }
            lvb.j = true;
            pl.f3(lvb.l, Math.abs(lvb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController z = MediaController.z();
        if (z.J) {
            if (z.I()) {
                return;
            }
            e97 e97Var = z.v0;
            if (e97Var != null && (e97.R4(e97Var.k) || z.v0.h4())) {
                return;
            }
        }
        if (lvb.j) {
            lvb.j = false;
            pl.r(lvb.l);
        }
        if (lvb.k) {
            return;
        }
        lvb.k = true;
        pl.f3(lvb.m, Math.abs(lvb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
