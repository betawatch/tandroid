// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class x4a extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d5a b;

    public /* synthetic */ x4a(d5a d5aVar, byte b) {
        this.a = b;
        this.b = d5aVar;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        d5a d5aVar = this.b;
        switch (b) {
            case 0:
                d5aVar.H(cameraDevice);
                break;
            default:
                d5aVar.H(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.v0.contains(cameraDevice));
                if (!this.b.v0.contains(cameraDevice)) {
                    d5a d5aVar = this.b;
                    if (cameraDevice != d5aVar.r0) {
                        boolean z = (!d5aVar.V || this.b.Z || this.b.W) ? false : true;
                        d5a d5aVar2 = this.b;
                        if (d5aVar2.y == cameraDevice) {
                            d5aVar2.k();
                            d5aVar2 = this.b;
                            d5aVar2.y = null;
                        }
                        d5aVar2.l(cameraDevice, 1);
                        if (z) {
                            this.b.O(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        d5aVar.C(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                d5a d5aVar3 = this.b;
                g5a g5aVar = d5aVar3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = d5aVar3.v0;
                sb.append(arrayList.contains(cameraDevice));
                g5aVar.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    d5aVar3.C(cameraDevice, "disconnected", null);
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
        d5a d5aVar = this.b;
        switch (b) {
            case 0:
                g5a g5aVar = d5aVar.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(d5a.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = d5aVar.v0;
                sb.append(arrayList.contains(cameraDevice));
                g5aVar.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != d5aVar.r0) {
                        if (d5aVar.y == cameraDevice) {
                            d5aVar.k();
                            d5aVar.y = null;
                        }
                        d5aVar.l(cameraDevice, 1);
                        d5aVar.O(new IllegalStateException("Camera device error: " + d5a.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        d5aVar.C(cameraDevice, "error=" + d5a.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                g5a g5aVar2 = d5aVar.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(d5a.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = d5aVar.v0;
                sb2.append(arrayList2.contains(cameraDevice));
                g5aVar2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    d5aVar.C(cameraDevice, "error=" + d5a.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + d5a.e(i) + " (" + i + ")"));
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
                g5a g5aVar = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(d5a.y(this.b.G0));
                if (this.b.X) {
                    str = ", switchElapsedMs=" + d5a.y(this.b.I0);
                } else {
                    str = "";
                }
                sb.append(str);
                g5aVar.b(sb.toString());
                if (this.b.V) {
                    d5a d5aVar = this.b;
                    if (!d5aVar.W) {
                        d5aVar.y = cameraDevice;
                        if (!d5aVar.n0) {
                            d5aVar.r();
                            break;
                        } else if (d5aVar.y0 == null && d5aVar.r0 != null) {
                            d5aVar.s();
                            break;
                        } else {
                            d5aVar.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                d5a d5aVar2 = this.b;
                d5aVar2.l(cameraDevice, d5aVar2.W ? 2 : 1);
                break;
            default:
                if (this.b.V && !this.b.Z) {
                    d5a d5aVar3 = this.b;
                    if (d5aVar3.n0 && d5aVar3.s0 != null && cameraDevice.getId().equals(this.b.s0.a)) {
                        d5a d5aVar4 = this.b;
                        d5aVar4.r0 = cameraDevice;
                        d5aVar4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.s0.b + ", elapsedMs=" + d5a.y(this.b.B0));
                        d5a d5aVar5 = this.b;
                        if (d5aVar5.y != null && d5aVar5.z == null && !d5aVar5.W) {
                            d5aVar5.j.b("both camera devices opened; configuring dual sessions");
                            this.b.s();
                            break;
                        }
                    }
                }
                this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                this.b.l(cameraDevice, 1);
                break;
        }
    }
}
