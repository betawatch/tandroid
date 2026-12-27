// default package

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class w3a extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ x3a f;

    public w3a(x3a x3aVar, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = x3aVar;
        this.a = stateCallback;
        this.b = z;
        x3aVar.A0++;
    }

    public final void a() {
        boolean z = this.b;
        x3a x3aVar = this.f;
        if (z) {
            if (x3aVar.z0 == this) {
                x3aVar.z0 = null;
            }
        } else if (x3aVar.y0 == this) {
            x3aVar.y0 = null;
        }
    }

    public final boolean b() {
        if (this.f.x0) {
            return false;
        }
        boolean z = this.b;
        x3a x3aVar = this.f;
        return (z ? x3aVar.z0 : x3aVar.y0) == this;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        x3a x3aVar = this.f;
        int i = x3aVar.A0 - 1;
        x3aVar.A0 = i;
        HandlerThread handlerThread = x3aVar.B0;
        if (i > 0 || handlerThread == null) {
            return;
        }
        x3aVar.B0 = null;
        x3aVar.j.b("camera open results settled after release; quitting thread");
        handlerThread.quitSafely();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        if (!this.e || this.f.x0) {
            return;
        }
        this.a.onClosed(cameraDevice);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean b = b();
        c();
        if (this.f.x0 || !(this.d || b)) {
            cameraDevice.close();
            return;
        }
        a();
        this.e = true;
        this.a.onDisconnected(cameraDevice);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        boolean b = b();
        c();
        if (!this.f.x0 && (this.d || b)) {
            a();
            this.e = true;
            this.a.onError(cameraDevice, i);
            return;
        }
        this.f.j.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + x3a.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (b) {
            this.d = true;
            this.e = true;
            this.f.v0.add(cameraDevice);
            this.a.onOpened(cameraDevice);
            return;
        }
        this.f.j.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.x0);
        cameraDevice.close();
    }
}
