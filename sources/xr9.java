// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xr9 extends kv3 {
    public final /* synthetic */ zr9 H;
    public final SurfaceTexture a;
    public EGL10 b;
    public EGLDisplay c;
    public EGLContext d;
    public EGLSurface e;
    public boolean f;
    public volatile boolean h;
    public int n;
    public int r;
    public wr9 s;
    public final po0 w;
    public final ak7 x;
    public final wr9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr9(zr9 zr9Var, SurfaceTexture surfaceTexture, po0 po0Var) {
        super("CanvasInternal", true);
        this.H = zr9Var;
        this.x = new ak7(this, (byte) 17);
        this.y = new wr9(this, (byte) 0);
        this.w = po0Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        if (this.f) {
            if (this.d.equals(this.b.eglGetCurrentContext()) && this.e.equals(this.b.eglGetCurrentSurface(12377))) {
                return;
            }
            EGL10 egl10 = this.b;
            EGLDisplay eGLDisplay = this.c;
            EGLSurface eGLSurface = this.e;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.d);
        }
    }

    public final void finish() {
        po0 po0Var = this.w;
        if (this.e != null) {
            EGL10 egl10 = this.b;
            EGLDisplay eGLDisplay = this.c;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            this.b.eglDestroySurface(this.c, this.e);
            this.e = null;
        }
        EGLContext eGLContext = this.d;
        if (eGLContext != null) {
            if (po0Var != null) {
                synchronized (po0Var.f) {
                    if (po0Var.g == eGLContext) {
                        po0Var.g = null;
                    }
                }
            }
            this.b.eglDestroyContext(this.c, this.d);
            this.d = null;
        }
        EGLDisplay eGLDisplay2 = this.c;
        if (eGLDisplay2 != null) {
            this.b.eglTerminate(eGLDisplay2);
            this.c = null;
        }
        if (po0Var != null) {
            wr9 wr9Var = this.y;
            ArrayList arrayList = po0Var.e;
            arrayList.remove(wr9Var);
            if (arrayList.isEmpty() && po0Var.d.isEmpty()) {
                po0Var.n.a();
            }
        }
    }

    @Override // kv3, java.lang.Thread, java.lang.Runnable
    public final void run() {
        EGLContext eGLContext;
        int i;
        zr9 zr9Var = this.H;
        Bitmap bitmap = zr9Var.h;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        SurfaceTexture surfaceTexture = this.a;
        po0 po0Var = this.w;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.b = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.c = eglGetDisplay;
        int i2 = 0;
        r6 = false;
        r6 = false;
        r6 = false;
        r6 = false;
        boolean z = false;
        if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            if (a41.a) {
                w50.x(this.b, new StringBuilder("eglGetDisplay failed "));
            }
            finish();
        } else {
            if (this.b.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (this.b.eglChooseConfig(this.c, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
                    if (iArr[0] > 0) {
                        EGLConfig eGLConfig = eGLConfigArr[0];
                        int[] iArr2 = {12440, 2, 12344};
                        if (po0Var != null) {
                            synchronized (po0Var.f) {
                                eGLContext = po0Var.g;
                                if (eGLContext == null) {
                                    eGLContext = EGL10.EGL_NO_CONTEXT;
                                }
                            }
                        } else {
                            eGLContext = EGL10.EGL_NO_CONTEXT;
                        }
                        EGLContext eglCreateContext = this.b.eglCreateContext(this.c, eGLConfig, eGLContext, iArr2);
                        this.d = eglCreateContext;
                        if (eglCreateContext == null) {
                            if (a41.a) {
                                w50.x(this.b, new StringBuilder("eglCreateContext failed "));
                            }
                            finish();
                        } else {
                            if (po0Var != null) {
                                po0Var.a(eglCreateContext);
                                po0Var.e.add(this.y);
                            }
                            if (surfaceTexture != null) {
                                EGLSurface eglCreateWindowSurface = this.b.eglCreateWindowSurface(this.c, eGLConfig, surfaceTexture, null);
                                this.e = eglCreateWindowSurface;
                                if (eglCreateWindowSurface == null || eglCreateWindowSurface == EGL10.EGL_NO_SURFACE) {
                                    if (a41.a) {
                                        w50.x(this.b, new StringBuilder("createWindowSurface failed "));
                                    }
                                    finish();
                                } else if (this.b.eglMakeCurrent(this.c, eglCreateWindowSurface, eglCreateWindowSurface, this.d)) {
                                    GLES20.glEnable(3042);
                                    GLES20.glDisable(3024);
                                    GLES20.glDisable(2960);
                                    GLES20.glDisable(2929);
                                    ce8 ce8Var = zr9Var.c;
                                    ce8Var.getClass();
                                    Map map = hva.a;
                                    HashMap hashMap = new HashMap();
                                    for (Map.Entry entry : hva.a.entrySet()) {
                                        Map map2 = (Map) entry.getValue();
                                        String str = (String) map2.get("vertex");
                                        String str2 = (String) map2.get("fragment");
                                        String[] strArr = (String[]) map2.get("attributes");
                                        String[] strArr2 = (String[]) map2.get("uniforms");
                                        fva fvaVar = new fva();
                                        fvaVar.b = new HashMap();
                                        fvaVar.a = GLES20.glCreateProgram();
                                        ai9 b = fva.b(35633, str);
                                        int i3 = b.b;
                                        if (b.c == 0) {
                                            if (a41.a) {
                                                mk4.d("Vertex shader compilation failed");
                                            }
                                            fva.c(i3, i2, fvaVar.a);
                                        } else {
                                            ai9 b2 = fva.b(35632, str2);
                                            int i4 = b2.b;
                                            if (b2.c == 0) {
                                                if (a41.a) {
                                                    mk4.d("Fragment shader compilation failed");
                                                }
                                                fva.c(i3, i4, fvaVar.a);
                                            } else {
                                                GLES20.glAttachShader(fvaVar.a, i3);
                                                GLES20.glAttachShader(fvaVar.a, i4);
                                                int i5 = i2;
                                                while (true) {
                                                    int length = strArr.length;
                                                    i = fvaVar.a;
                                                    if (i5 >= length) {
                                                        break;
                                                    }
                                                    GLES20.glBindAttribLocation(i, i5, strArr[i5]);
                                                    i5++;
                                                }
                                                GLES20.glLinkProgram(i);
                                                int[] iArr3 = new int[1];
                                                GLES20.glGetProgramiv(i, 35714, iArr3, i2);
                                                if (iArr3[i2] == 0 && a41.a) {
                                                    mk4.d(GLES20.glGetProgramInfoLog(i));
                                                }
                                                if (iArr3[i2] == 0) {
                                                    fva.c(i3, i4, fvaVar.a);
                                                } else {
                                                    int length2 = strArr2.length;
                                                    for (int i6 = i2; i6 < length2; i6++) {
                                                        String str3 = strArr2[i6];
                                                        fvaVar.b.put(str3, Integer.valueOf(GLES20.glGetUniformLocation(fvaVar.a, str3)));
                                                    }
                                                    if (i3 != 0) {
                                                        GLES20.glDeleteShader(i3);
                                                    }
                                                    if (i4 != 0) {
                                                        GLES20.glDeleteShader(i4);
                                                    }
                                                }
                                            }
                                        }
                                        hashMap.put((String) entry.getKey(), fvaVar);
                                        i2 = 0;
                                    }
                                    ce8Var.r = DesugarCollections.unmodifiableMap(hashMap);
                                    v5b v5bVar = ce8Var.g;
                                    if (zr9Var.h.getWidth() != v5bVar.a || zr9Var.h.getHeight() != v5bVar.b) {
                                        Bitmap createBitmap = Bitmap.createBitmap((int) v5bVar.a, (int) v5bVar.b, Bitmap.Config.ARGB_8888);
                                        new Canvas(createBitmap).drawBitmap(zr9Var.h, (Rect) null, new RectF(0.0f, 0.0f, v5bVar.a, v5bVar.b), (Paint) null);
                                        zr9Var.h = createBitmap;
                                        zr9Var.r = true;
                                    }
                                    if (zr9Var.n != null && (r5.getWidth() != v5bVar.a || zr9Var.n.getHeight() != v5bVar.b)) {
                                        Bitmap createBitmap2 = Bitmap.createBitmap((int) v5bVar.a, (int) v5bVar.b, Bitmap.Config.ARGB_8888);
                                        new Canvas(createBitmap2).drawBitmap(zr9Var.n, (Rect) null, new RectF(0.0f, 0.0f, v5bVar.a, v5bVar.b), (Paint) null);
                                        zr9Var.n = createBitmap2;
                                        zr9Var.r = true;
                                    }
                                    Bitmap bitmap2 = zr9Var.h;
                                    Bitmap bitmap3 = zr9Var.n;
                                    if (ce8Var.k == null) {
                                        ce8Var.k = new nqd(bitmap2);
                                    }
                                    if (ce8Var.D == null) {
                                        ce8Var.D = new nqd(bitmap3);
                                    }
                                    if (ce8Var.G && ce8Var.l == null) {
                                        ce8Var.l = new nqd(ce8Var.A);
                                    }
                                    uah.a();
                                    z = true;
                                } else {
                                    if (a41.a) {
                                        w50.x(this.b, new StringBuilder("eglMakeCurrent failed "));
                                    }
                                    finish();
                                }
                            } else {
                                finish();
                            }
                        }
                    } else {
                        if (a41.a) {
                            mk4.d("eglConfig not initialized");
                        }
                        finish();
                    }
                    z = false;
                } else {
                    if (a41.a) {
                        w50.x(this.b, new StringBuilder("eglChooseConfig failed "));
                    }
                    finish();
                }
            } else {
                if (a41.a) {
                    w50.x(this.b, new StringBuilder("eglInitialize failed "));
                }
                finish();
            }
        }
        this.f = z;
        super.run();
    }
}
