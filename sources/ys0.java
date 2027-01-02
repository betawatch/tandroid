// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ys0 implements SensorEventListener {
    public final /* synthetic */ byte a;
    public long b;
    public float[] c;
    public final /* synthetic */ ct0 d;

    public ys0(ct0 ct0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = ct0Var;
                this.c = new float[3];
                break;
            default:
                this.d = ct0Var;
                break;
        }
    }

    public final void c() {
        byte b = this.a;
        ct0 ct0Var = this.d;
        switch (b) {
            case 0:
                if (ct0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        ct0Var.k.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                float[] fArr = this.c;
                if (ct0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        ct0Var.k.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
                    } catch (Exception unused2) {
                    }
                    fArr[0] = 0.0f;
                    fArr[1] = 0.0f;
                    fArr[2] = 0.0f;
                    break;
                }
                break;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        byte b = this.a;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        byte b = this.a;
        ct0 ct0Var = this.d;
        switch (b) {
            case 0:
                lz lzVar = ct0Var.m;
                if (lzVar != null) {
                    pm.r(lzVar);
                    ct0Var.m = null;
                }
                if (!ct0Var.l && ct0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = ct0Var.c;
                    if (currentTimeMillis >= j) {
                        c();
                        break;
                    } else {
                        lz lzVar2 = new lz(this, (byte) 29);
                        ct0Var.m = lzVar2;
                        pm.i3(lzVar2, j - currentTimeMillis);
                        break;
                    }
                }
                break;
            default:
                zs0 zs0Var = ct0Var.o;
                if (zs0Var != null) {
                    pm.r(zs0Var);
                    ct0Var.o = null;
                }
                if (!ct0Var.l && ct0Var.k != null) {
                    float[] fArr = this.c;
                    byte b2 = 0;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = ct0Var.e;
                    if (currentTimeMillis2 >= j2) {
                        c();
                        break;
                    } else {
                        zs0 zs0Var2 = new zs0(this, b2);
                        ct0Var.o = zs0Var2;
                        pm.i3(zs0Var2, j2 - currentTimeMillis2);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(Sensor sensor, int i) {
    }

    private final void b(Sensor sensor, int i) {
    }
}
