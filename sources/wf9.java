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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wf9 extends vq3 {
    public final /* synthetic */ yf9 E;
    public final SurfaceTexture a;
    public EGL10 b;
    public EGLDisplay c;
    public EGLContext d;
    public EGLSurface e;
    public boolean f;
    public volatile boolean h;
    public int n;
    public int r;
    public vf9 s;
    public final qm0 w;
    public final y87 x;
    public final vf9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf9(yf9 yf9Var, SurfaceTexture surfaceTexture, qm0 qm0Var) {
        super("CanvasInternal", true);
        this.E = yf9Var;
        this.x = new y87(this, (byte) 18);
        this.y = new vf9(this, (byte) 0);
        this.w = qm0Var;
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
        qm0 qm0Var = this.w;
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
            if (qm0Var != null) {
                synchronized (qm0Var.f) {
                    if (qm0Var.g == eGLContext) {
                        qm0Var.g = null;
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
        if (qm0Var != null) {
            vf9 vf9Var = this.y;
            ArrayList arrayList = qm0Var.e;
            arrayList.remove(vf9Var);
            if (arrayList.isEmpty() && qm0Var.d.isEmpty()) {
                qm0Var.n.a();
            }
        }
    }

    @Override // vq3, java.lang.Thread, java.lang.Runnable
    public final void run() {
        EGLContext eGLContext;
        int i;
        yf9 yf9Var = this.E;
        Bitmap bitmap = yf9Var.h;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        SurfaceTexture surfaceTexture = this.a;
        qm0 qm0Var = this.w;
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
            if (d21.a) {
                z00.w(this.b, new StringBuilder("eglGetDisplay failed "));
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
                        if (qm0Var != null) {
                            synchronized (qm0Var.f) {
                                eGLContext = qm0Var.g;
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
                            if (d21.a) {
                                z00.w(this.b, new StringBuilder("eglCreateContext failed "));
                            }
                            finish();
                        } else {
                            if (qm0Var != null) {
                                qm0Var.a(eglCreateContext);
                                qm0Var.e.add(this.y);
                            }
                            if (surfaceTexture != null) {
                                EGLSurface eglCreateWindowSurface = this.b.eglCreateWindowSurface(this.c, eGLConfig, surfaceTexture, null);
                                this.e = eglCreateWindowSurface;
                                if (eglCreateWindowSurface == null || eglCreateWindowSurface == EGL10.EGL_NO_SURFACE) {
                                    if (d21.a) {
                                        z00.w(this.b, new StringBuilder("createWindowSurface failed "));
                                    }
                                    finish();
                                } else if (this.b.eglMakeCurrent(this.c, eglCreateWindowSurface, eglCreateWindowSurface, this.d)) {
                                    GLES20.glEnable(3042);
                                    GLES20.glDisable(3024);
                                    GLES20.glDisable(2960);
                                    GLES20.glDisable(2929);
                                    l28 l28Var = yf9Var.c;
                                    l28Var.getClass();
                                    Map map = dia.a;
                                    HashMap hashMap = new HashMap();
                                    for (Map.Entry entry : dia.a.entrySet()) {
                                        Map map2 = (Map) entry.getValue();
                                        String str = (String) map2.get("vertex");
                                        String str2 = (String) map2.get("fragment");
                                        String[] strArr = (String[]) map2.get("attributes");
                                        String[] strArr2 = (String[]) map2.get("uniforms");
                                        bia biaVar = new bia();
                                        biaVar.b = new HashMap();
                                        biaVar.a = GLES20.glCreateProgram();
                                        v59 b = bia.b(35633, str);
                                        int i3 = b.b;
                                        if (b.c == 0) {
                                            if (d21.a) {
                                                ue4.d("Vertex shader compilation failed");
                                            }
                                            bia.c(i3, i2, biaVar.a);
                                        } else {
                                            v59 b2 = bia.b(35632, str2);
                                            int i4 = b2.b;
                                            if (b2.c == 0) {
                                                if (d21.a) {
                                                    ue4.d("Fragment shader compilation failed");
                                                }
                                                bia.c(i3, i4, biaVar.a);
                                            } else {
                                                GLES20.glAttachShader(biaVar.a, i3);
                                                GLES20.glAttachShader(biaVar.a, i4);
                                                int i5 = i2;
                                                while (true) {
                                                    int length = strArr.length;
                                                    i = biaVar.a;
                                                    if (i5 >= length) {
                                                        break;
                                                    }
                                                    GLES20.glBindAttribLocation(i, i5, strArr[i5]);
                                                    i5++;
                                                }
                                                GLES20.glLinkProgram(i);
                                                int[] iArr3 = new int[1];
                                                GLES20.glGetProgramiv(i, 35714, iArr3, i2);
                                                if (iArr3[i2] == 0 && d21.a) {
                                                    ue4.d(GLES20.glGetProgramInfoLog(i));
                                                }
                                                if (iArr3[i2] == 0) {
                                                    bia.c(i3, i4, biaVar.a);
                                                } else {
                                                    int length2 = strArr2.length;
                                                    for (int i6 = i2; i6 < length2; i6++) {
                                                        String str3 = strArr2[i6];
                                                        biaVar.b.put(str3, Integer.valueOf(GLES20.glGetUniformLocation(biaVar.a, str3)));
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
                                        hashMap.put((String) entry.getKey(), biaVar);
                                        i2 = 0;
                                    }
                                    l28Var.r = DesugarCollections.unmodifiableMap(hashMap);
                                    fsa fsaVar = l28Var.g;
                                    if (yf9Var.h.getWidth() != fsaVar.a || yf9Var.h.getHeight() != fsaVar.b) {
                                        Bitmap createBitmap = Bitmap.createBitmap((int) fsaVar.a, (int) fsaVar.b, Bitmap.Config.ARGB_8888);
                                        new Canvas(createBitmap).drawBitmap(yf9Var.h, (Rect) null, new RectF(0.0f, 0.0f, fsaVar.a, fsaVar.b), (Paint) null);
                                        yf9Var.h = createBitmap;
                                        yf9Var.r = true;
                                    }
                                    if (yf9Var.n != null && (r5.getWidth() != fsaVar.a || yf9Var.n.getHeight() != fsaVar.b)) {
                                        Bitmap createBitmap2 = Bitmap.createBitmap((int) fsaVar.a, (int) fsaVar.b, Bitmap.Config.ARGB_8888);
                                        new Canvas(createBitmap2).drawBitmap(yf9Var.n, (Rect) null, new RectF(0.0f, 0.0f, fsaVar.a, fsaVar.b), (Paint) null);
                                        yf9Var.n = createBitmap2;
                                        yf9Var.r = true;
                                    }
                                    Bitmap bitmap2 = yf9Var.h;
                                    Bitmap bitmap3 = yf9Var.n;
                                    if (l28Var.k == null) {
                                        l28Var.k = new vsb(bitmap2);
                                    }
                                    if (l28Var.D == null) {
                                        l28Var.D = new vsb(bitmap3);
                                    }
                                    if (l28Var.G && l28Var.l == null) {
                                        l28Var.l = new vsb(l28Var.A);
                                    }
                                    f9f.a();
                                    z = true;
                                } else {
                                    if (d21.a) {
                                        z00.w(this.b, new StringBuilder("eglMakeCurrent failed "));
                                    }
                                    finish();
                                }
                            } else {
                                finish();
                            }
                        }
                    } else {
                        if (d21.a) {
                            ue4.d("eglConfig not initialized");
                        }
                        finish();
                    }
                    z = false;
                } else {
                    if (d21.a) {
                        z00.w(this.b, new StringBuilder("eglChooseConfig failed "));
                    }
                    finish();
                }
            } else {
                if (d21.a) {
                    z00.w(this.b, new StringBuilder("eglInitialize failed "));
                }
                finish();
            }
        }
        this.f = z;
        super.run();
    }
}
