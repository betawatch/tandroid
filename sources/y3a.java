// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class y3a extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ c4a a;

    public y3a(c4a c4aVar) {
        this.a = c4aVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        c4a c4aVar = this.a;
        f4a f4aVar = c4aVar.j;
        if (cameraCaptureSession == c4aVar.z) {
            if (c4aVar.Q) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == c4aVar.U) {
                    c4aVar.R++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !c4aVar.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !c4aVar.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        f4aVar.b("torch result confirmed: enabled=" + c4aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + c4aVar.R + ", retries=" + c4aVar.S);
                        c4aVar.Q = false;
                    } else {
                        int i2 = c4aVar.R;
                        if (i2 == 3 && (i = c4aVar.S) == 0) {
                            c4aVar.S = i + 1;
                            c4aVar.R = 0;
                            f4aVar.b("torch result not applied; rebuilding request: enabled=" + c4aVar.O + ", resultMode=" + num + ", flashState=" + num2);
                            c4aVar.a();
                        } else if (i2 >= 6) {
                            f4aVar.b("torch result failed: enabled=" + c4aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + c4aVar.S);
                            c4aVar.Q = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= c4aVar.a1) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (c4aVar.Z0 == 0) {
                c4aVar.Z0 = l.longValue();
                c4aVar.b1 = 1L;
            } else {
                long longValue = l.longValue() - c4aVar.a1;
                c4aVar.d1++;
                c4aVar.e1 += longValue;
                double d = longValue;
                c4aVar.f1 = (d * d) + c4aVar.f1;
                long j = c4aVar.g1;
                if (j == 0 || longValue < j) {
                    c4aVar.g1 = longValue;
                }
                c4aVar.h1 = Math.max(c4aVar.h1, longValue);
                if (longValue > 50000000) {
                    c4aVar.i1++;
                }
                if (longValue > 100000000) {
                    c4aVar.j1++;
                }
                c4aVar.b1++;
            }
            long j2 = c4aVar.c1;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                c4aVar.k1++;
                c4aVar.l1 += j3;
                c4aVar.m1 = Math.max(c4aVar.m1, j3);
            }
            c4aVar.c1 = elapsedRealtimeNanos;
            c4aVar.a1 = l.longValue();
            long longValue2 = l.longValue() - c4aVar.Z0;
            if (longValue2 >= 3000000000L) {
                float f = ((c4aVar.b1 - 1) * 1.0E9f) / longValue2;
                a6a a6aVar = c4aVar.I;
                byte b = a6aVar == null ? (byte) 0 : a6aVar.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) c4aVar.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(c4aVar.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(c4a.d(c4aVar.e1, c4aVar.d1));
                sb.append(", min=");
                sb.append(c4aVar.g1 / 1000000.0f);
                sb.append(", max=");
                sb.append(c4aVar.h1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(c4a.Y(c4aVar.f1, c4aVar.e1, c4aVar.d1));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(c4aVar.i1);
                sb.append(", over100ms=");
                sb.append(c4aVar.j1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(c4a.d(c4aVar.l1, c4aVar.k1));
                sb.append(", max=");
                sb.append(c4aVar.m1 / 1000000.0f);
                sb.append("}");
                f4aVar.b(sb.toString());
                c4aVar.S();
                c4aVar.Z0 = l.longValue();
                c4aVar.a1 = l.longValue();
                c4aVar.b1 = 1L;
                c4aVar.c1 = elapsedRealtimeNanos;
            }
        }
    }
}
