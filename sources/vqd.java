// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLUtils;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vqd extends kv3 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public volatile boolean W;
    public final ArrayList X;
    public final ArrayList Y;
    public boolean Z;
    public boolean a;
    public final ArrayList a0;
    public final AtomicBoolean b;
    public final SurfaceTexture c;
    public sqd d;
    public int e;
    public int f;
    public EGL10 h;
    public EGLDisplay n;
    public EGLConfig r;
    public EGLSurface s;
    public EGLContext w;
    public int x;
    public int y;

    public vqd(SurfaceTexture surfaceTexture, sqd sqdVar, sqd sqdVar2, int i, int i2) {
        super("ThanosEffect.DrawingThread", false);
        this.b = new AtomicBoolean(true);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = false;
        this.a0 = new ArrayList();
        this.c = surfaceTexture;
        this.d = sqdVar2;
        this.e = i;
        this.f = i2;
        start();
    }

    public final void a(uqd uqdVar) {
        int i = 0;
        GLES20.glGenTextures(1, uqdVar.A, 0);
        GLES20.glBindTexture(3553, uqdVar.A[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, uqdVar.C, 0);
        GLES20.glBindTexture(3553, 0);
        uqdVar.C.recycle();
        uqdVar.C = null;
        if (uqdVar.D) {
            ArrayList arrayList = this.X;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((uqd) obj).a();
            }
            this.X.clear();
        }
        this.X.add(uqdVar);
        this.W = true;
    }

    public final void b(float f, View view, Runnable runnable) {
        if (this.b.get()) {
            uqd uqdVar = new uqd(this, view, f, runnable);
            getHandler();
            this.W = true;
            postRunnable(new tqd(this, uqdVar, (byte) 2));
            return;
        }
        if (view != null) {
            view.setVisibility(8);
        }
        if (runnable != null) {
            an.h3(runnable);
        }
        sqd sqdVar = this.d;
        if (sqdVar != null) {
            an.h3(sqdVar);
            this.d = null;
        }
    }

    public final void c(Matrix matrix, Bitmap bitmap, Runnable runnable, Runnable runnable2) {
        if (!this.b.get()) {
            an.h3(new ohb(runnable, runnable2, (byte) 1));
            xqd.b(this.d);
            this.d = null;
        } else {
            uqd uqdVar = new uqd(this, matrix, bitmap, runnable, runnable2);
            getHandler();
            this.W = true;
            postRunnable(new tqd(this, uqdVar, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(ArrayList arrayList, Runnable runnable) {
        Object[] objArr = 0;
        if (this.b.get()) {
            uqd uqdVar = new uqd(this, arrayList, runnable);
            this.W = true;
            postRunnable(new tqd(this, uqdVar, objArr == true ? 1 : 0));
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).setVisibility(8);
        }
        if (runnable != null) {
            an.h3(runnable);
        }
        sqd sqdVar = this.d;
        if (sqdVar != null) {
            an.h3(sqdVar);
            this.d = null;
        }
    }

    public final void e() {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        int i2;
        int i3;
        int i4;
        if (this.b.get()) {
            GLES20.glClear(TLObject.FLAG_14);
            int i5 = 0;
            int i6 = 0;
            while (i6 < this.X.size()) {
                uqd uqdVar = (uqd) this.X.get(i6);
                if (uqdVar.d) {
                    ArrayList arrayList3 = this.X;
                    int i7 = 0;
                    for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                        i7 += ((uqd) arrayList3.get(i8)).u;
                    }
                    float f = uqdVar.u;
                    float f2 = f / i7;
                    int[] iArr = uqdVar.B;
                    int i9 = uqdVar.t;
                    int o = pxa.o();
                    int i10 = uqdVar.E.a ? 120000 : o != 1 ? o != 2 ? 30000 : 120000 : 60000;
                    if (uqdVar.D) {
                        i10 /= 2;
                    }
                    float max = Math.max(an.O(0.4f), 1.0f);
                    uqdVar.s = Utilities.j((int) ((r5 * i9) / (max * max)), (int) (i10 * f2), 10);
                    float f3 = i9;
                    float f4 = f3 / f;
                    int round = (int) Math.round(Math.sqrt(r5 / f4));
                    uqdVar.w = round;
                    uqdVar.v = Math.round(uqdVar.s / round);
                    while (true) {
                        i2 = uqdVar.v;
                        i3 = uqdVar.w;
                        i4 = i2 * i3;
                        if (i4 >= uqdVar.s) {
                            break;
                        } else if (i2 / i3 < f4) {
                            uqdVar.v = i2 + 1;
                        } else {
                            uqdVar.w = i3 + 1;
                        }
                    }
                    uqdVar.s = i4;
                    uqdVar.x = Math.max(f3 / i2, f / i3);
                    GLES20.glGenBuffers(2, iArr, 0);
                    for (int i11 = 0; i11 < 2; i11++) {
                        GLES20.glBindBuffer(34962, iArr[i11]);
                        GLES20.glBufferData(34962, uqdVar.s * 28, null, 35048);
                    }
                    if (uqdVar.e != null) {
                        this.Y.add(uqdVar);
                    }
                }
                this.Z = true;
                int[] iArr2 = uqdVar.B;
                boolean z = uqdVar.D;
                float f5 = uqdVar.m;
                int i12 = uqdVar.u;
                int i13 = uqdVar.t;
                Matrix matrix = uqdVar.r;
                vqd vqdVar = uqdVar.E;
                long nanoTime = System.nanoTime();
                double d = uqdVar.b < 0 ? 0.0d : (nanoTime - r8) / 1.0E9d;
                uqdVar.b = nanoTime;
                if (uqdVar.n && !uqdVar.o) {
                    matrix.reset();
                    matrix.postScale(i13, i12);
                    matrix.postTranslate(uqdVar.i, uqdVar.j);
                    uqdVar.c();
                }
                uqdVar.c = (float) ((f5 * d) + uqdVar.c);
                GLES20.glUniformMatrix3fv(vqdVar.y, 1, false, uqdVar.p, 0);
                GLES20.glUniform1f(vqdVar.H, uqdVar.d ? 1.0f : 0.0f);
                GLES20.glUniform1f(vqdVar.I, uqdVar.c);
                GLES20.glUniform1f(vqdVar.J, ((float) d) * f5);
                GLES20.glUniform1f(vqdVar.K, uqdVar.s);
                GLES20.glUniform3f(vqdVar.M, uqdVar.v, uqdVar.w, uqdVar.x);
                GLES20.glUniform2f(vqdVar.T, uqdVar.g, uqdVar.h);
                GLES20.glUniform1f(vqdVar.U, z ? 0.8f : 1.0f);
                GLES20.glUniform1f(vqdVar.V, z ? 1.0f : 0.6f);
                GLES20.glUniform2f(vqdVar.N, i13, i12);
                GLES20.glUniform1f(vqdVar.O, uqdVar.y);
                GLES20.glUniform2f(vqdVar.P, 0.0f, 0.0f);
                GLES20.glUniform1f(vqdVar.R, uqdVar.k);
                GLES20.glUniform1f(vqdVar.S, uqdVar.l);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, uqdVar.A[0]);
                GLES20.glUniform1i(vqdVar.Q, 0);
                GLES20.glBindBuffer(34962, iArr2[uqdVar.z]);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 28, 0);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 28, 8);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glVertexAttribPointer(2, 2, 5126, false, 28, 16);
                GLES20.glEnableVertexAttribArray(2);
                GLES20.glVertexAttribPointer(3, 1, 5126, false, 28, 24);
                GLES20.glEnableVertexAttribArray(3);
                GLES30.glBindBufferBase(35982, 0, iArr2[1 - uqdVar.z]);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 28, 0);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 28, 8);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glVertexAttribPointer(2, 2, 5126, false, 28, 16);
                GLES20.glEnableVertexAttribArray(2);
                GLES20.glVertexAttribPointer(3, 1, 5126, false, 28, 24);
                GLES20.glEnableVertexAttribArray(3);
                GLES30.glBeginTransformFeedback(0);
                GLES20.glDrawArrays(0, 0, uqdVar.s);
                GLES30.glEndTransformFeedback();
                GLES20.glBindBuffer(34962, 0);
                GLES20.glBindBuffer(35982, 0);
                uqdVar.d = false;
                uqdVar.z = 1 - uqdVar.z;
                if (uqdVar.c > uqdVar.l + (uqdVar.D ? 2.0f : 0.9f)) {
                    uqdVar.a();
                    this.X.remove(i6);
                    i = 1;
                    this.W = !this.X.isEmpty();
                    i6--;
                } else {
                    i = 1;
                }
                i6 += i;
            }
            while (true) {
                int glGetError = GLES20.glGetError();
                if (glGetError != 0) {
                    mk4.d("thanos gles error " + glGetError);
                } else {
                    try {
                        break;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        int i14 = 0;
                        while (true) {
                            int size = this.Y.size();
                            arrayList = this.Y;
                            if (i14 >= size) {
                                break;
                            }
                            an.h3(((uqd) arrayList.get(i14)).e);
                            i14++;
                        }
                        arrayList.clear();
                        while (true) {
                            int size2 = this.X.size();
                            ArrayList arrayList4 = this.X;
                            if (i5 >= size2) {
                                arrayList4.clear();
                                an.h3(new wbb((byte) 7));
                                h();
                                return;
                            }
                            ((uqd) arrayList4.get(i5)).a();
                            i5++;
                        }
                    }
                }
            }
            this.h.eglSwapBuffers(this.n, this.s);
            while (true) {
                int size3 = this.Y.size();
                arrayList2 = this.Y;
                if (i5 >= size3) {
                    break;
                }
                an.h3(((uqd) arrayList2.get(i5)).e);
                i5++;
            }
            arrayList2.clear();
            if (this.X.isEmpty() && this.Z) {
                h();
            }
        }
    }

    public final void f() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.h = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(0);
        this.n = eglGetDisplay;
        EGL10 egl102 = this.h;
        if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            mk4.d("ThanosEffect: eglDisplay == egl.EGL_NO_DISPLAY");
            h();
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            mk4.d("ThanosEffect: failed eglInitialize");
            h();
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!this.h.eglChooseConfig(this.n, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 64, 12344}, eGLConfigArr, 1, new int[1])) {
            mk4.d("ThanosEffect: failed eglChooseConfig");
            g();
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.r = eGLConfig;
        EGLContext eglCreateContext = this.h.eglCreateContext(this.n, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 3, 12344});
        this.w = eglCreateContext;
        if (eglCreateContext == null) {
            mk4.d("ThanosEffect: eglContext == null");
            h();
            return;
        }
        EGLSurface eglCreateWindowSurface = this.h.eglCreateWindowSurface(this.n, this.r, this.c, null);
        this.s = eglCreateWindowSurface;
        if (eglCreateWindowSurface == null) {
            mk4.d("ThanosEffect: eglSurface == null");
            h();
            return;
        }
        if (!this.h.eglMakeCurrent(this.n, eglCreateWindowSurface, eglCreateWindowSurface, this.w)) {
            mk4.d("ThanosEffect: failed eglMakeCurrent");
            h();
            return;
        }
        int glCreateShader = GLES20.glCreateShader(35633);
        int glCreateShader2 = GLES20.glCreateShader(35632);
        if (glCreateShader == 0 || glCreateShader2 == 0) {
            mk4.d("ThanosEffect: vertexShader == 0 || fragmentShader == 0");
            h();
            return;
        }
        GLES20.glShaderSource(glCreateShader, an.z2(null, R.raw.thanos_vertex));
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            mk4.d("ThanosEffect, compile vertex shader error: " + GLES20.glGetShaderInfoLog(glCreateShader));
            GLES20.glDeleteShader(glCreateShader);
            h();
            return;
        }
        GLES20.glShaderSource(glCreateShader2, an.z2(null, R.raw.thanos_fragment));
        GLES20.glCompileShader(glCreateShader2);
        GLES20.glGetShaderiv(glCreateShader2, 35713, iArr, 0);
        if (iArr[0] != 1) {
            mk4.d("ThanosEffect, compile fragment shader error: " + GLES20.glGetShaderInfoLog(glCreateShader2));
            GLES20.glDeleteShader(glCreateShader2);
            h();
            return;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        this.x = glCreateProgram;
        if (glCreateProgram == 0) {
            mk4.d("ThanosEffect: drawProgram == 0");
            h();
            return;
        }
        GLES20.glAttachShader(glCreateProgram, glCreateShader);
        GLES20.glAttachShader(this.x, glCreateShader2);
        GLES30.glTransformFeedbackVaryings(this.x, new String[]{"outUV", "outPosition", "outVelocity", "outTime"}, 35980);
        GLES20.glLinkProgram(this.x);
        GLES20.glGetProgramiv(this.x, 35714, iArr, 0);
        int i = iArr[0];
        int i2 = this.x;
        if (i != 1) {
            mk4.d("ThanosEffect, link program error: " + GLES20.glGetProgramInfoLog(i2));
            h();
            return;
        }
        this.y = GLES20.glGetUniformLocation(i2, "matrix");
        this.N = GLES20.glGetUniformLocation(this.x, "rectSize");
        this.P = GLES20.glGetUniformLocation(this.x, "rectPos");
        this.H = GLES20.glGetUniformLocation(this.x, "reset");
        this.I = GLES20.glGetUniformLocation(this.x, "time");
        this.J = GLES20.glGetUniformLocation(this.x, "deltaTime");
        this.K = GLES20.glGetUniformLocation(this.x, "particlesCount");
        this.L = GLES20.glGetUniformLocation(this.x, "size");
        this.M = GLES20.glGetUniformLocation(this.x, "gridSize");
        this.Q = GLES20.glGetUniformLocation(this.x, "tex");
        this.O = GLES20.glGetUniformLocation(this.x, "seed");
        this.R = GLES20.glGetUniformLocation(this.x, "dp");
        this.S = GLES20.glGetUniformLocation(this.x, "longevity");
        this.T = GLES20.glGetUniformLocation(this.x, "offset");
        this.U = GLES20.glGetUniformLocation(this.x, "scale");
        this.V = GLES20.glGetUniformLocation(this.x, "uvOffset");
        GLES20.glViewport(0, 0, this.e, this.f);
        GLES20.glDisable(3042);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glUseProgram(this.x);
        GLES20.glUniform2f(this.L, this.e, this.f);
    }

    public final void g() {
        if (!this.b.get()) {
            mk4.b("ThanosEffect: kill failed, already dead");
            return;
        }
        mk4.b("ThanosEffect: kill");
        try {
            Handler handler = getHandler();
            if (handler != null) {
                handler.sendMessage(handler.obtainMessage(2));
            }
        } catch (Exception unused) {
        }
    }

    public final void h() {
        ArrayList arrayList;
        AtomicBoolean atomicBoolean = this.b;
        if (!atomicBoolean.get()) {
            mk4.b("ThanosEffect: killInternal failed, already dead");
            return;
        }
        mk4.b("ThanosEffect: killInternal");
        int i = 0;
        atomicBoolean.set(false);
        while (true) {
            arrayList = this.X;
            if (i >= arrayList.size()) {
                break;
            }
            ((uqd) arrayList.get(i)).a();
            i++;
        }
        arrayList.clear();
        SurfaceTexture surfaceTexture = this.c;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        xqd.b(this.d);
        this.d = null;
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            myLooper.quit();
        }
    }

    @Override // kv3
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            e();
            return;
        }
        int i2 = 0;
        if (i == 1) {
            int i3 = message.arg1;
            int i4 = message.arg2;
            if (this.b.get()) {
                this.e = i3;
                this.f = i4;
                GLES20.glViewport(0, 0, i3, i4);
                GLES20.glUniform2f(this.L, i3, i4);
            }
            e();
            return;
        }
        if (i == 2) {
            h();
            return;
        }
        if (i == 3) {
            a((uqd) message.obj);
            return;
        }
        ArrayList arrayList = this.X;
        if (i == 4) {
            while (i2 < arrayList.size()) {
                uqd uqdVar = (uqd) arrayList.get(i2);
                uqdVar.g += message.arg1;
                uqdVar.h += message.arg2;
                i2++;
            }
            return;
        }
        if (i == 5) {
            View view = (View) message.obj;
            while (i2 < arrayList.size()) {
                uqd uqdVar2 = (uqd) arrayList.get(i2);
                if (uqdVar2.a.contains(view)) {
                    uqdVar2.a();
                    arrayList.remove(i2);
                    i2--;
                }
                i2++;
            }
        }
    }

    @Override // kv3, java.lang.Thread, java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.a0;
        int i = 0;
        try {
            f();
            if (!arrayList.isEmpty()) {
                while (i < arrayList.size()) {
                    a((uqd) arrayList.get(i));
                    i++;
                }
                arrayList.clear();
            }
            super.run();
        } catch (Exception e) {
            mk4.g(e, true);
            while (i < arrayList.size()) {
                uqd uqdVar = (uqd) arrayList.get(i);
                Runnable runnable = uqdVar.e;
                if (runnable != null) {
                    an.h3(runnable);
                }
                uqdVar.a();
                i++;
            }
            arrayList.clear();
            an.h3(new wbb((byte) 6));
            h();
        }
    }
}
