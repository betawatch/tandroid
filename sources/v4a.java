// default package

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class v4a extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ w4a f;

    public v4a(w4a w4aVar, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = w4aVar;
        this.a = stateCallback;
        this.b = z;
        w4aVar.A0++;
    }

    public final void a() {
        boolean z = this.b;
        w4a w4aVar = this.f;
        if (z) {
            if (w4aVar.z0 == this) {
                w4aVar.z0 = null;
            }
        } else if (w4aVar.y0 == this) {
            w4aVar.y0 = null;
        }
    }

    public final boolean b() {
        if (this.f.x0) {
            return false;
        }
        boolean z = this.b;
        w4a w4aVar = this.f;
        return (z ? w4aVar.z0 : w4aVar.y0) == this;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        w4a w4aVar = this.f;
        int i = w4aVar.A0 - 1;
        w4aVar.A0 = i;
        HandlerThread handlerThread = w4aVar.B0;
        if (i > 0 || handlerThread == null) {
            return;
        }
        w4aVar.B0 = null;
        w4aVar.j.b("camera open results settled after release; quitting thread");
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
        this.f.j.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + w4a.e(i) + ", warm=" + this.b);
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
