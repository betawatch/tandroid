// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ym9 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ cn9 a;

    public ym9(cn9 cn9Var) {
        this.a = cn9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        cn9 cn9Var = this.a;
        fn9 fn9Var = cn9Var.j;
        if (cameraCaptureSession == cn9Var.z) {
            if (cn9Var.Q) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == cn9Var.U) {
                    cn9Var.R++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !cn9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !cn9Var.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        fn9Var.b("torch result confirmed: enabled=" + cn9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + cn9Var.R + ", retries=" + cn9Var.S);
                        cn9Var.Q = false;
                    } else {
                        int i2 = cn9Var.R;
                        if (i2 == 3 && (i = cn9Var.S) == 0) {
                            cn9Var.S = i + 1;
                            cn9Var.R = 0;
                            fn9Var.b("torch result not applied; rebuilding request: enabled=" + cn9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            cn9Var.a();
                        } else if (i2 >= 6) {
                            fn9Var.b("torch result failed: enabled=" + cn9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + cn9Var.S);
                            cn9Var.Q = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= cn9Var.a1) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (cn9Var.Z0 == 0) {
                cn9Var.Z0 = l.longValue();
                cn9Var.b1 = 1L;
            } else {
                long longValue = l.longValue() - cn9Var.a1;
                cn9Var.d1++;
                cn9Var.e1 += longValue;
                double d = longValue;
                cn9Var.f1 = (d * d) + cn9Var.f1;
                long j = cn9Var.g1;
                if (j == 0 || longValue < j) {
                    cn9Var.g1 = longValue;
                }
                cn9Var.h1 = Math.max(cn9Var.h1, longValue);
                if (longValue > 50000000) {
                    cn9Var.i1++;
                }
                if (longValue > 100000000) {
                    cn9Var.j1++;
                }
                cn9Var.b1++;
            }
            long j2 = cn9Var.c1;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                cn9Var.k1++;
                cn9Var.l1 += j3;
                cn9Var.m1 = Math.max(cn9Var.m1, j3);
            }
            cn9Var.c1 = elapsedRealtimeNanos;
            cn9Var.a1 = l.longValue();
            long longValue2 = l.longValue() - cn9Var.Z0;
            if (longValue2 >= 3000000000L) {
                float f = ((cn9Var.b1 - 1) * 1.0E9f) / longValue2;
                xo9 xo9Var = cn9Var.I;
                byte b = xo9Var == null ? (byte) 0 : xo9Var.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) cn9Var.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(cn9Var.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(cn9.d(cn9Var.e1, cn9Var.d1));
                sb.append(", min=");
                sb.append(cn9Var.g1 / 1000000.0f);
                sb.append(", max=");
                sb.append(cn9Var.h1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(cn9.Y(cn9Var.f1, cn9Var.e1, cn9Var.d1));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(cn9Var.i1);
                sb.append(", over100ms=");
                sb.append(cn9Var.j1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(cn9.d(cn9Var.l1, cn9Var.k1));
                sb.append(", max=");
                sb.append(cn9Var.m1 / 1000000.0f);
                sb.append("}");
                fn9Var.b(sb.toString());
                cn9Var.S();
                cn9Var.Z0 = l.longValue();
                cn9Var.a1 = l.longValue();
                cn9Var.b1 = 1L;
                cn9Var.c1 = elapsedRealtimeNanos;
            }
        }
    }
}
