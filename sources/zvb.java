// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zvb implements SensorEventListener {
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
            nwb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            nwb.h = ceil;
        }
        if (ceil > nwb.q) {
            if (nwb.k) {
                nwb.k = false;
                bm.r(nwb.m);
            }
            if (nwb.j) {
                return;
            }
            nwb.j = true;
            bm.g3(nwb.l, Math.abs(nwb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController z = MediaController.z();
        if (z.J) {
            if (z.I()) {
                return;
            }
            pa7 pa7Var = z.v0;
            if (pa7Var != null && (pa7.R4(pa7Var.k) || z.v0.h4())) {
                return;
            }
        }
        if (nwb.j) {
            nwb.j = false;
            bm.r(nwb.l);
        }
        if (nwb.k) {
            return;
        }
        nwb.k = true;
        bm.g3(nwb.m, Math.abs(nwb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
