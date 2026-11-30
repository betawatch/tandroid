// default package

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class xp9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ yp9 f;

    public xp9(yp9 yp9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = yp9Var;
        this.a = stateCallback;
        this.b = z;
        yp9Var.w0++;
    }

    public final void a() {
        boolean z = this.b;
        yp9 yp9Var = this.f;
        if (z) {
            if (yp9Var.v0 == this) {
                yp9Var.v0 = null;
            }
        } else if (yp9Var.u0 == this) {
            yp9Var.u0 = null;
        }
    }

    public final boolean b() {
        if (this.f.t0) {
            return false;
        }
        boolean z = this.b;
        yp9 yp9Var = this.f;
        return (z ? yp9Var.v0 : yp9Var.u0) == this;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        yp9 yp9Var = this.f;
        int i = yp9Var.w0 - 1;
        yp9Var.w0 = i;
        HandlerThread handlerThread = yp9Var.x0;
        if (i > 0 || handlerThread == null) {
            return;
        }
        yp9Var.x0 = null;
        yp9Var.j.b("camera open results settled after release; quitting thread");
        handlerThread.quitSafely();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        if (!this.e || this.f.t0) {
            return;
        }
        this.a.onClosed(cameraDevice);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean b = b();
        c();
        if (this.f.t0 || !(this.d || b)) {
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
        if (!this.f.t0 && (this.d || b)) {
            a();
            this.e = true;
            this.a.onError(cameraDevice, i);
            return;
        }
        this.f.j.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + yp9.e(i) + ", warm=" + this.b);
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
            this.f.r0.add(cameraDevice);
            this.a.onOpened(cameraDevice);
            return;
        }
        this.f.j.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.t0);
        cameraDevice.close();
    }
}
