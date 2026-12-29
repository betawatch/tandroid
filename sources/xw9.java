// default package

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class xw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix9 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ xw9(ix9 ix9Var, boolean z, byte b) {
        this.a = b;
        this.b = ix9Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraDevice cameraDevice;
        gx9 gx9Var;
        Surface surface;
        boolean z = false;
        switch (this.a) {
            case 0:
                ix9 ix9Var = this.b;
                boolean z2 = this.c;
                if (ix9Var.P != z2) {
                    ix9Var.P = z2;
                    CameraCaptureSession cameraCaptureSession = ix9Var.A;
                    lx9 lx9Var = ix9Var.j;
                    StringBuilder sb = new StringBuilder("standby torch requested: enabled=");
                    sb.append(z2);
                    sb.append(", available=");
                    gx9 gx9Var2 = ix9Var.t0;
                    if (gx9Var2 != null && gx9Var2.b == cz9.b && ix9.D(gx9Var2.c)) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(", standbyId=");
                    CameraDevice cameraDevice2 = ix9Var.s0;
                    sb.append(cameraDevice2 != null ? cameraDevice2.getId() : null);
                    lx9Var.b(sb.toString());
                    if (ix9Var.n0 && cameraCaptureSession != null && (cameraDevice = ix9Var.s0) != null && (gx9Var = ix9Var.t0) != null && (surface = ix9Var.u) != null) {
                        try {
                            CaptureRequest.Builder v = ix9Var.v(cameraDevice, surface, gx9Var, false, false);
                            ix9Var.C = v;
                            cameraCaptureSession.setRepeatingRequest(v.build(), ix9Var.B1, ix9Var.n);
                            break;
                        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                            ix9Var.j.b("standby torch request failed: " + e.getMessage());
                            return;
                        }
                    }
                }
                break;
            default:
                ix9 ix9Var2 = this.b;
                boolean z3 = this.c;
                ix9Var2.O = z3;
                ix9Var2.Q = ix9Var2.I();
                ix9Var2.R = 0;
                ix9Var2.S = 0;
                ix9Var2.j.b("torch requested: enabled=" + z3 + ", available=" + ix9Var2.I() + ", cameraId=" + ix9Var2.o + ", facing=" + ix9Var2.F);
                ix9Var2.a();
                break;
        }
    }
}
