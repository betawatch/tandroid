// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yv4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ zv4 d;

    public yv4(zv4 zv4Var, SurfaceTexture surfaceTexture) {
        this.d = zv4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        zv4 zv4Var;
        pv4 pv4Var;
        zv4 zv4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        zv4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        zv4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = zv4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            qkc.d(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            qkc.d(GLUtils.getEGLErrorString(zv4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = f54.l(zv4Var2.getContext()).h() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, zv4Var2.getMsaaSamples(), 12344};
        zv4Var2.s = null;
        if (!f54.l(zv4Var2.getContext()).h() && zv4Var2.r.eglChooseConfig(zv4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            zv4Var2.s = eGLConfigArr[0];
        } else if (!zv4Var2.r.eglChooseConfig(zv4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            k32.b(GLUtils.getEGLErrorString(zv4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            zv4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = zv4Var2.s;
        if (eGLConfig == null) {
            dl4.i("eglConfig not initialized");
            return;
        }
        int i = zv4Var2.T == 4 ? 3 : 2;
        EGL10 egl103 = zv4Var2.r;
        EGLDisplay eGLDisplay2 = zv4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        zv4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            g7d.g(zv4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        zv4Var2.c();
        zv4Var2.h = zv4Var2.r.eglCreateWindowSurface(zv4Var2.f, zv4Var2.s, zv4Var2.c, null);
        zv4Var2.c();
        EGLSurface eGLSurface = zv4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = zv4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                qkc.d(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            ue4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!zv4Var2.r.eglMakeCurrent(zv4Var2.f, eGLSurface, eGLSurface, zv4Var2.n)) {
            qkc.d(GLUtils.getEGLErrorString(zv4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            zv4Var2.c();
            zv4Var2.w = (GL10) zv4Var2.n.getGL();
            zv4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.I && (pv4Var = (zv4Var = this.d).b) != null) {
                    zv4Var.f(pv4Var);
                    this.d.I = false;
                }
            }
            zv4 zv4Var3 = this.d;
            if (zv4Var3.b != null && !zv4Var3.H) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    ol.d3(new xv4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                zv4 zv4Var4 = this.d;
                if (zv4Var4.b == null || zv4Var4.H) {
                    Thread.sleep(100L);
                } else {
                    long nanoTime3 = this.d.x - (System.nanoTime() - nanoTime);
                    if (nanoTime3 > 0) {
                        Thread.sleep(nanoTime3 / 1000000, (int) (nanoTime3 % 1000000));
                    }
                }
            } catch (InterruptedException unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [zv4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            zv4 zv4Var = this.d;
            zv4Var.c = this.a;
            zv4Var.I = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        ue4.g(e, true);
                        ol.d3(new xv4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
