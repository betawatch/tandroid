// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class wm9 extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn9 b;

    public /* synthetic */ wm9(cn9 cn9Var, byte b) {
        this.a = b;
        this.b = cn9Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        cn9 cn9Var = this.b;
        switch (b) {
            case 0:
                cn9Var.J(cameraDevice);
                break;
            default:
                cn9Var.J(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.w0.contains(cameraDevice));
                if (!this.b.w0.contains(cameraDevice)) {
                    cn9 cn9Var = this.b;
                    if (cameraDevice != cn9Var.s0) {
                        boolean z = (!cn9Var.V || this.b.Z || this.b.W) ? false : true;
                        cn9 cn9Var2 = this.b;
                        if (cn9Var2.y == cameraDevice) {
                            cn9Var2.k();
                            cn9Var2 = this.b;
                            cn9Var2.y = null;
                        }
                        cn9Var2.l(cameraDevice, 1);
                        if (z) {
                            this.b.Q(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        cn9Var.C(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                cn9 cn9Var3 = this.b;
                fn9 fn9Var = cn9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = cn9Var3.w0;
                sb.append(arrayList.contains(cameraDevice));
                fn9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    cn9Var3.C(cameraDevice, "disconnected", null);
                    break;
                } else {
                    cameraDevice.close();
                    break;
                }
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        cn9 cn9Var = this.b;
        switch (b) {
            case 0:
                fn9 fn9Var = cn9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(cn9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = cn9Var.w0;
                sb.append(arrayList.contains(cameraDevice));
                fn9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != cn9Var.s0) {
                        if (cn9Var.y == cameraDevice) {
                            cn9Var.k();
                            cn9Var.y = null;
                        }
                        cn9Var.l(cameraDevice, 1);
                        cn9Var.Q(new IllegalStateException("Camera device error: " + cn9.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        cn9Var.C(cameraDevice, "error=" + cn9.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                fn9 fn9Var2 = cn9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(cn9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = cn9Var.w0;
                sb2.append(arrayList2.contains(cameraDevice));
                fn9Var2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    cn9Var.C(cameraDevice, "error=" + cn9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + cn9.e(i) + " (" + i + ")"));
                    break;
                } else {
                    cameraDevice.close();
                    break;
                }
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        switch (this.a) {
            case 0:
                fn9 fn9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(cn9.y(this.b.H0));
                if (this.b.X) {
                    str = ", switchElapsedMs=" + cn9.y(this.b.J0);
                } else {
                    str = "";
                }
                sb.append(str);
                fn9Var.b(sb.toString());
                if (this.b.V) {
                    cn9 cn9Var = this.b;
                    if (!cn9Var.W) {
                        cn9Var.y = cameraDevice;
                        boolean z = cn9Var.n0;
                        cn9 cn9Var2 = this.b;
                        if (!z) {
                            cn9Var2.r();
                            break;
                        } else if (cn9Var2.z0 == null && cn9Var2.s0 != null) {
                            cn9Var2.s();
                            break;
                        } else {
                            cn9Var2.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                cn9 cn9Var3 = this.b;
                cn9Var3.l(cameraDevice, cn9Var3.W ? 2 : 1);
                break;
            default:
                if (!this.b.V || this.b.Z || !this.b.n0 || this.b.t0 == null || !cameraDevice.getId().equals(this.b.t0.a)) {
                    this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                    this.b.l(cameraDevice, 1);
                    break;
                } else {
                    cn9 cn9Var4 = this.b;
                    cn9Var4.s0 = cameraDevice;
                    cn9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.t0.b + ", elapsedMs=" + cn9.y(this.b.C0));
                    cn9 cn9Var5 = this.b;
                    if (cn9Var5.y != null && cn9Var5.z == null && !cn9Var5.W) {
                        cn9Var5.j.b("both camera devices opened; configuring dual sessions");
                        this.b.s();
                        break;
                    }
                }
                break;
        }
    }
}
