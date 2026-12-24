// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class z4a extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ d5a a;

    public z4a(d5a d5aVar) {
        this.a = d5aVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        d5a d5aVar = this.a;
        g5a g5aVar = d5aVar.j;
        if (cameraCaptureSession == d5aVar.z) {
            if (d5aVar.Q) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == d5aVar.U) {
                    d5aVar.R++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !d5aVar.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !d5aVar.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        g5aVar.b("torch result confirmed: enabled=" + d5aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + d5aVar.R + ", retries=" + d5aVar.S);
                        d5aVar.Q = false;
                    } else {
                        int i2 = d5aVar.R;
                        if (i2 == 3 && (i = d5aVar.S) == 0) {
                            d5aVar.S = i + 1;
                            d5aVar.R = 0;
                            g5aVar.b("torch result not applied; rebuilding request: enabled=" + d5aVar.O + ", resultMode=" + num + ", flashState=" + num2);
                            d5aVar.a();
                        } else if (i2 >= 6) {
                            g5aVar.b("torch result failed: enabled=" + d5aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + d5aVar.S);
                            d5aVar.Q = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= d5aVar.Z0) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (d5aVar.Y0 == 0) {
                d5aVar.Y0 = l.longValue();
                d5aVar.a1 = 1L;
            } else {
                long longValue = l.longValue() - d5aVar.Z0;
                d5aVar.c1++;
                d5aVar.d1 += longValue;
                double d = longValue;
                d5aVar.e1 = (d * d) + d5aVar.e1;
                long j = d5aVar.f1;
                if (j == 0 || longValue < j) {
                    d5aVar.f1 = longValue;
                }
                d5aVar.g1 = Math.max(d5aVar.g1, longValue);
                if (longValue > 50000000) {
                    d5aVar.h1++;
                }
                if (longValue > 100000000) {
                    d5aVar.i1++;
                }
                d5aVar.a1++;
            }
            long j2 = d5aVar.b1;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                d5aVar.j1++;
                d5aVar.k1 += j3;
                d5aVar.l1 = Math.max(d5aVar.l1, j3);
            }
            d5aVar.b1 = elapsedRealtimeNanos;
            d5aVar.Z0 = l.longValue();
            long longValue2 = l.longValue() - d5aVar.Y0;
            if (longValue2 >= 3000000000L) {
                float f = ((d5aVar.a1 - 1) * 1.0E9f) / longValue2;
                a7a a7aVar = d5aVar.I;
                byte b = a7aVar == null ? (byte) 0 : a7aVar.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) d5aVar.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(d5aVar.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(d5a.d(d5aVar.d1, d5aVar.c1));
                sb.append(", min=");
                sb.append(d5aVar.f1 / 1000000.0f);
                sb.append(", max=");
                sb.append(d5aVar.g1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(d5a.W(d5aVar.e1, d5aVar.d1, d5aVar.c1));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(d5aVar.h1);
                sb.append(", over100ms=");
                sb.append(d5aVar.i1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(d5a.d(d5aVar.k1, d5aVar.j1));
                sb.append(", max=");
                sb.append(d5aVar.l1 / 1000000.0f);
                sb.append("}");
                g5aVar.b(sb.toString());
                d5aVar.Q();
                d5aVar.Y0 = l.longValue();
                d5aVar.Z0 = l.longValue();
                d5aVar.a1 = 1L;
                d5aVar.b1 = elapsedRealtimeNanos;
            }
        }
    }
}
