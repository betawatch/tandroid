// default package

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Size;
import android.view.Choreographer;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_videomessage;
import org.webrtc.EglBase;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class v5a {
    public long A0;
    public long A1;
    public final u5a B;
    public long B0;
    public long B1;
    public final u4a C;
    public long C0;
    public long C1;
    public HandlerThread D;
    public long D0;
    public volatile boolean D1;
    public Handler E;
    public int E0;
    public int E1;
    public SurfaceTexture F;
    public float F0;
    public final float[] F1;
    public Surface G;
    public y6a G0;
    public final s5a G1;
    public SurfaceTexture H;
    public y6a H0;
    public long H1;
    public Surface I;
    public int I0;
    public volatile long I1;
    public long J0;
    public volatile boolean J1;
    public long K0;
    public final r5a K1;
    public EGLSurface L;
    public long L0;
    public long L1;
    public EGLSurface M;
    public long M0;
    public volatile long M1;
    public int N;
    public boolean N0;
    public volatile float N1;
    public int O;
    public volatile boolean O0;
    public volatile float O1;
    public volatile boolean P;
    public long P0;
    public int P1;
    public int Q;
    public long Q0;
    public volatile int Q1;
    public int R;
    public long R0;
    public volatile int R1;
    public int S;
    public int S0;
    public long S1;
    public int T;
    public int T0;
    public long T1;
    public final int[] U;
    public long U0;
    public long U1;
    public final float[] V;
    public long V0;
    public float V1;
    public final float[] W;
    public volatile boolean W0;
    public float W1;
    public e6a X;
    public volatile int X0;
    public float X1;
    public g6a Y;
    public volatile boolean Y0;
    public volatile long Y1;
    public qh6 Z;
    public volatile r4a Z0;
    public volatile boolean Z1;
    public volatile l32 a;
    public q7a a0;
    public t4a a1;
    public volatile int a2;
    public int b;
    public volatile long b0;
    public boolean b1;
    public final float[] b2;
    public int c;
    public volatile long c0;
    public volatile RuntimeException c1;
    public final float[] c2;
    public int d;
    public long d0;
    public final r5a d1;
    public boolean d2;
    public int e;
    public long e0;
    public j5a e1;
    public boolean e2;
    public ByteBuffer f;
    public long f0;
    public i5a f1;
    public final s5a f2;
    public boolean g;
    public int g0;
    public v4a g1;
    public long h0;
    public boolean h1;
    public boolean i0;
    public final ArrayList i1;
    public int j;
    public volatile float[] j0;
    public final int[] j1;
    public Size k;
    public float[] k0;
    public final FloatBuffer[] k1;
    public Size l;
    public volatile boolean l0;
    public final int[] l1;
    public Size m;
    public volatile float m0;
    public long m1;
    public final Surface n;
    public volatile float n0;
    public long n1;
    public final Surface o;
    public volatile float o0;
    public boolean o1;
    public final boolean p;
    public volatile float p0;
    public boolean p1;
    public final short q;
    public volatile float q0;
    public boolean q1;
    public final boolean r;
    public int r0;
    public int r1;
    public final g5a s;
    public long s0;
    public int s1;
    public int t;
    public long t0;
    public boolean t1;
    public int u;
    public long u0;
    public boolean u1;
    public int v;
    public long v0;
    public boolean v1;
    public boolean w;
    public boolean w0;
    public int w1;
    public boolean x;
    public boolean x0;
    public byte x1;
    public boolean y;
    public boolean y0;
    public float y1;
    public volatile long z;
    public byte z0;
    public float z1;
    public long h = Long.MIN_VALUE;
    public long i = -1;
    public volatile long A = Long.MAX_VALUE;
    public EGLDisplay J = EGL14.EGL_NO_DISPLAY;
    public EGLContext K = EGL14.EGL_NO_CONTEXT;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [s5a] */
    /* JADX WARN: Type inference failed for: r3v3, types: [s5a] */
    public v5a(Size size, Surface surface, Surface surface2, boolean z, int i, int i2, boolean z2, boolean z3, g5a g5aVar, u5a u5aVar, u4a u4aVar) {
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        this.L = eGLSurface;
        this.M = eGLSurface;
        final byte b = 1;
        this.U = new int[1];
        this.V = new float[16];
        this.W = new float[16];
        this.p0 = 1.0f;
        this.t0 = -1L;
        this.v0 = -1L;
        this.d1 = new r5a(this, (byte) 1);
        this.i1 = new ArrayList();
        this.j1 = new int[3];
        this.k1 = new FloatBuffer[2];
        this.l1 = new int[2];
        this.F1 = new float[16];
        final byte b2 = 0;
        this.G1 = new Choreographer.FrameCallback(this) { // from class: s5a
            public final /* synthetic */ v5a b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                switch (b2) {
                    case 0:
                        v5a v5aVar = this.b;
                        v5aVar.L1 = j;
                        r5a r5aVar = new r5a(v5aVar, (byte) 4);
                        Handler handler = v5aVar.E;
                        if (handler != null) {
                            handler.postAtTime(new gp6((Object) v5aVar, j, (Object) r5aVar, (byte) 27), (j / 1000000) + 8);
                            break;
                        }
                        break;
                    default:
                        v5a v5aVar2 = this.b;
                        r5a r5aVar2 = new r5a(v5aVar2, (byte) 3);
                        Handler handler2 = v5aVar2.E;
                        if (handler2 != null) {
                            handler2.postAtTime(new gp6((Object) v5aVar2, j, (Object) r5aVar2, (byte) 27), (j / 1000000) + 8);
                            break;
                        }
                        break;
                }
            }
        };
        this.K1 = new r5a(this, (byte) 2);
        this.b2 = new float[3];
        this.c2 = new float[3];
        this.f2 = new Choreographer.FrameCallback(this) { // from class: s5a
            public final /* synthetic */ v5a b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                switch (b) {
                    case 0:
                        v5a v5aVar = this.b;
                        v5aVar.L1 = j;
                        r5a r5aVar = new r5a(v5aVar, (byte) 4);
                        Handler handler = v5aVar.E;
                        if (handler != null) {
                            handler.postAtTime(new gp6((Object) v5aVar, j, (Object) r5aVar, (byte) 27), (j / 1000000) + 8);
                            break;
                        }
                        break;
                    default:
                        v5a v5aVar2 = this.b;
                        r5a r5aVar2 = new r5a(v5aVar2, (byte) 3);
                        Handler handler2 = v5aVar2.E;
                        if (handler2 != null) {
                            handler2.postAtTime(new gp6((Object) v5aVar2, j, (Object) r5aVar2, (byte) 27), (j / 1000000) + 8);
                            break;
                        }
                        break;
                }
            }
        };
        this.k = size;
        this.l = size;
        this.m = size;
        this.n = surface;
        this.o = surface2;
        this.p = z;
        this.q = i;
        this.t = i2;
        this.u = i2;
        this.v = i2;
        this.w = z2;
        this.x = z2;
        this.y = z2;
        this.r = z3;
        this.s = g5aVar;
        this.Q = i;
        this.R = i;
        this.z = 0L;
        this.Y0 = false;
        this.B = u5aVar;
        this.C = u4aVar;
    }

    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        w5c.k(y50.l(str, ": 0x"), Integer.toHexString(EGL14.eglGetError()));
    }

    public final int A() {
        float[] fArr = this.j0;
        if (fArr == null) {
            return 0;
        }
        qh6 qh6Var = this.Z;
        if (qh6Var == null) {
            qh6Var = new qh6();
            this.Z = qh6Var;
        }
        if (fArr != this.k0) {
            qh6Var.a(fArr);
            this.k0 = fArr;
        }
        return ((int[]) this.Z.d)[0];
    }

    public final void B() {
        long j = this.H1;
        if (j == 0) {
            j = System.nanoTime();
        }
        EGLExt.eglPresentationTimeANDROID(this.J, this.M, j);
        if (!this.l0) {
            this.I1 = 0L;
            this.J1 = false;
        } else if (this.I1 == 0) {
            this.I1 = j;
        }
    }

    public final void C() {
        Handler handler = this.E;
        HandlerThread handlerThread = this.D;
        if (handler != null) {
            handler.removeCallbacks(this.d1);
        }
        this.E = null;
        this.D = null;
        this.W0 = false;
        if (handler == null || handlerThread == null) {
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        handler.post(new dd9(this, handlerThread, countDownLatch, (byte) 13));
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public final void D(long j) {
        long j2;
        ArrayList arrayList;
        boolean z;
        long j3;
        this.v0 = j;
        boolean z2 = true;
        try {
            c();
            y(j);
        } catch (RuntimeException e) {
            this.s.b("keyframe capture failed: " + e);
            this.g = true;
            this.i = -1L;
        }
        EGLExt.eglPresentationTimeANDROID(this.J, this.L, j);
        long nanoTime = System.nanoTime();
        if (!EGL14.eglSwapBuffers(this.J, this.L)) {
            ff5.p(Integer.toHexString(EGL14.eglGetError()), "Unable to swap EGL buffers: 0x");
            return;
        }
        long nanoTime2 = System.nanoTime();
        this.R0++;
        i5a i5aVar = this.f1;
        long j4 = 1000;
        if (i5aVar == null || this.i1.isEmpty()) {
            j2 = 1000;
        } else {
            int i = 0;
            while (true) {
                int size = this.i1.size();
                arrayList = this.i1;
                if (i >= size) {
                    break;
                }
                TL_videomessage.TL_videoMessageTrackEvent tL_videoMessageTrackEvent = (TL_videomessage.TL_videoMessageTrackEvent) arrayList.get(i);
                long j5 = j / j4;
                boolean z3 = tL_videoMessageTrackEvent.instant;
                TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData = tL_videoMessageTrackEvent.data;
                synchronized (i5aVar) {
                    z = z2;
                    j3 = j4;
                    i5aVar.a.add(new h5a(j5, z3, videoMessageTrackEventData));
                }
                i++;
                z2 = z;
                j4 = j3;
            }
            j2 = j4;
            arrayList.clear();
        }
        long j6 = nanoTime2 - nanoTime;
        this.I0++;
        this.J0 += j6;
        this.K0 = Math.max(this.K0, j6);
        if (this.I0 % 30 == 0) {
            this.s.b("encoder swap: average=" + ((this.J0 / this.I0) / 1000000.0f) + " ms, max=" + (this.K0 / 1000000.0f) + " ms");
        }
        u5a u5aVar = this.B;
        if (u5aVar != null) {
            ((f5a) u5aVar).j(j / j2, nanoTime2);
        }
    }

    public final float E() {
        if (this.M1 == 0) {
            return this.q0;
        }
        float max = Math.max(0.0f, Math.min(1.0f, (((this.L1 == 0 || !this.d2) ? (SystemClock.uptimeMillis() - r0) * 1000 : (r4 / 1000) - (r0 * 1000)) / 1000.0f) / 460.0f));
        if (max >= 1.0f) {
            return this.O1;
        }
        return (n7a.d(max, 0.3f, 0.0f, 0.2f) * (this.O1 - this.N1)) + this.N1;
    }

    public final void F() {
        if (this.W0 && r() && this.E1 != 0) {
            try {
                long nanoTime = System.nanoTime();
                v(this.E1, this.F1);
                long nanoTime2 = System.nanoTime() - nanoTime;
                this.P1++;
                this.T1 += nanoTime2;
                this.U1 = Math.max(this.U1, nanoTime2);
                try {
                    Choreographer.getInstance().postFrameCallback(this.G1);
                    return;
                } catch (RuntimeException unused) {
                    Handler handler = this.E;
                    if (handler != null) {
                        handler.postDelayed(this.K1, 8L);
                        return;
                    } else {
                        this.D1 = false;
                        return;
                    }
                }
            } catch (RuntimeException e) {
                this.D1 = false;
                x(e);
                return;
            }
        }
        if (this.P1 > 0) {
            this.s.b("swap ticks=" + this.P1 + ", shown=" + this.Q1 + ", distinct=" + this.R1 + ", renderAvgMs=" + ((this.T1 / this.P1) / 1000000.0f) + ", renderMaxMs=" + (this.U1 / 1000000.0f));
        }
        this.Q1 = 0;
        this.R1 = 0;
        this.P1 = 0;
        this.U1 = 0L;
        this.T1 = 0L;
        if (this.M1 != 0 && SystemClock.uptimeMillis() - this.M1 > 460) {
            this.M1 = 0L;
        }
        this.D1 = false;
    }

    public final TL_videomessage.TL_videoMessageTrackEventDataTrackMap G() {
        TL_videomessage.TL_videoMessageTrackEventDataTrackMap tL_videoMessageTrackEventDataTrackMap = new TL_videomessage.TL_videoMessageTrackEventDataTrackMap();
        boolean z = this.q1;
        short s = this.q;
        int[] iArr = this.j1;
        if (z) {
            p5a.a(this.s1 == this.r1 ? 0 : 1, s, this.R, iArr);
            tL_videoMessageTrackEventDataTrackMap.primary = p5a.b(iArr[0], iArr[1], iArr[2]);
            p5a.a(this.s1 == this.r1 ? 1 : 0, s, this.R, iArr);
            tL_videoMessageTrackEventDataTrackMap.secondary = p5a.b(iArr[0], iArr[1], iArr[2]);
            return tL_videoMessageTrackEventDataTrackMap;
        }
        if (!this.h1) {
            tL_videoMessageTrackEventDataTrackMap.primary = p5a.b(0, 0, this.Q);
            return tL_videoMessageTrackEventDataTrackMap;
        }
        p5a.a(0, s, this.R, iArr);
        tL_videoMessageTrackEventDataTrackMap.primary = p5a.b(iArr[0], iArr[1], iArr[2]);
        return tL_videoMessageTrackEventDataTrackMap;
    }

    public final void H() {
        if (!this.q1 || this.f1 == null) {
            return;
        }
        this.q1 = false;
        this.B1 = 0L;
        j(true, G());
        if (this.t1 || this.u1) {
            this.t1 = false;
            this.u1 = false;
            j(true, new TL_videomessage.TL_videoMessageTrackEventDataLayout());
        }
        v4a v4aVar = this.g1;
        if (v4aVar != null) {
            v4aVar.run();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x007e, code lost:
    
        if (r20 < r10) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(long j) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        v4a v4aVar;
        j5a j5aVar = this.e1;
        if (j5aVar == null || this.f1 == null) {
            return;
        }
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean z5 = this.P;
        int i3 = j5aVar.b;
        boolean z6 = true;
        boolean z7 = (i3 & 1) != 0;
        boolean z8 = (i3 & 2) != 0;
        Object[] objArr = this.h1 && this.p && this.O != 0 && elapsedRealtimeNanos - this.m1 < 500000000 && elapsedRealtimeNanos - this.n1 < 500000000;
        Object[] objArr2 = z7 && objArr == true;
        boolean z9 = this.o1;
        boolean z10 = !z9;
        this.o1 = true;
        if (!z9) {
            this.p1 = z7;
        }
        if (objArr2 == true) {
            this.B1 = 0L;
            z2 = this.q1;
            if (!z2) {
                this.q1 = true;
                this.r1 = z5 ? 1 : 0;
                this.s1 = z8 ? 1 - (z5 ? 1 : 0) : z5 ? 1 : 0;
                z2 = true;
            }
            z6 = z10;
        } else {
            boolean z11 = this.q1;
            if (z11) {
                if (objArr != false) {
                    z = z11;
                    long j2 = this.B1;
                    if (j2 == 0) {
                        this.B1 = 560000000 + j;
                    }
                }
                this.q1 = false;
                this.B1 = 0L;
                z2 = false;
                z6 = true;
            } else {
                z = z11;
            }
            z2 = z;
            z6 = z10;
        }
        if (z2) {
            if (z8 ^ (z5 != this.r1)) {
                z3 = true;
                i = this.r1;
                if (z3) {
                    i = 1 - i;
                }
                if (z2 && this.s1 != i && j >= this.C1) {
                    this.s1 = i;
                    z6 = true;
                }
                if (z6) {
                    j(true, G());
                    if (z9 && (v4aVar = this.g1) != null) {
                        v4aVar.run();
                    }
                }
                z4 = !this.q1 && objArr2 == true;
                if (z9 || z4 != this.t1 || z3 != this.u1) {
                    if (z3 != this.u1) {
                        this.C1 = 460000000 + j;
                    }
                    this.t1 = z4;
                    this.u1 = z3;
                    TL_videomessage.TL_videoMessageTrackEventDataLayout tL_videoMessageTrackEventDataLayout = new TL_videomessage.TL_videoMessageTrackEventDataLayout();
                    tL_videoMessageTrackEventDataLayout.swapped = z3;
                    tL_videoMessageTrackEventDataLayout.pip = z4;
                    j(z9 || !objArr == true || this.p1, tL_videoMessageTrackEventDataLayout);
                }
                if (z7 || this.q1) {
                    this.p1 = false;
                }
                i2 = j5aVar.a;
                if (z9 || i2 != this.w1) {
                    this.w1 = i2;
                    TL_videomessage.TL_videoMessageTrackEventDataShape tL_videoMessageTrackEventDataShape = new TL_videomessage.TL_videoMessageTrackEventDataShape();
                    tL_videoMessageTrackEventDataShape.shape = i2 == 1 ? i2 != 2 ? i2 != 3 ? new TL_videomessage.TL_videoMessageShapeCircle() : new TL_videomessage.TL_videoMessageShapeSquircle() : new TL_videomessage.TL_videoMessageShapeHexagon() : new TL_videomessage.TL_videoMessageShapeHeart();
                    j(z10, tL_videoMessageTrackEventDataShape);
                }
                if (j5aVar.d || !this.q1) {
                    if (!z9 && this.v1 && j5aVar.c == this.x1) {
                        return;
                    }
                    this.v1 = true;
                    this.x1 = j5aVar.c;
                    this.z1 = -1.0f;
                    this.y1 = -1.0f;
                    TL_videomessage.TL_videoMessageTrackEventDataPipCorner tL_videoMessageTrackEventDataPipCorner = new TL_videomessage.TL_videoMessageTrackEventDataPipCorner();
                    byte b = this.x1;
                    tL_videoMessageTrackEventDataPipCorner.left = b != 2 || b == 3;
                    tL_videoMessageTrackEventDataPipCorner.bottom = b != 1 || b == 2;
                    j(z10, tL_videoMessageTrackEventDataPipCorner);
                }
                float f = j5aVar.e;
                float f2 = j5aVar.f;
                if (j - this.A1 >= 100000000) {
                    if (Math.abs(f2 - this.z1) + Math.abs(f - this.y1) > 0.01f) {
                        this.A1 = j;
                        this.y1 = f;
                        this.z1 = f2;
                        this.v1 = false;
                        p5a.a(this.s1 == i ? 0 : 1, this.q, this.R, this.j1);
                        TL_videomessage.TL_videoMessageTrackEventDataPipMove tL_videoMessageTrackEventDataPipMove = new TL_videomessage.TL_videoMessageTrackEventDataPipMove();
                        tL_videoMessageTrackEventDataPipMove.x = Math.round(f * this.j1[2] * 10.0f);
                        tL_videoMessageTrackEventDataPipMove.y = Math.round(f2 * this.j1[2] * 10.0f);
                        j(false, tL_videoMessageTrackEventDataPipMove);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z3 = false;
        i = this.r1;
        if (z3) {
        }
        if (z2) {
            this.s1 = i;
            z6 = true;
        }
        if (z6) {
        }
        if (this.q1) {
        }
        if (z9) {
        }
        if (z3 != this.u1) {
        }
        this.t1 = z4;
        this.u1 = z3;
        TL_videomessage.TL_videoMessageTrackEventDataLayout tL_videoMessageTrackEventDataLayout2 = new TL_videomessage.TL_videoMessageTrackEventDataLayout();
        tL_videoMessageTrackEventDataLayout2.swapped = z3;
        tL_videoMessageTrackEventDataLayout2.pip = z4;
        j(z9 || !objArr == true || this.p1, tL_videoMessageTrackEventDataLayout2);
        if (z7) {
        }
        this.p1 = false;
        i2 = j5aVar.a;
        if (z9) {
        }
        this.w1 = i2;
        TL_videomessage.TL_videoMessageTrackEventDataShape tL_videoMessageTrackEventDataShape2 = new TL_videomessage.TL_videoMessageTrackEventDataShape();
        tL_videoMessageTrackEventDataShape2.shape = i2 == 1 ? i2 != 2 ? i2 != 3 ? new TL_videomessage.TL_videoMessageShapeCircle() : new TL_videomessage.TL_videoMessageShapeSquircle() : new TL_videomessage.TL_videoMessageShapeHexagon() : new TL_videomessage.TL_videoMessageShapeHeart();
        j(z10, tL_videoMessageTrackEventDataShape2);
        if (j5aVar.d) {
        }
        if (!z9) {
        }
        this.v1 = true;
        this.x1 = j5aVar.c;
        this.z1 = -1.0f;
        this.y1 = -1.0f;
        TL_videomessage.TL_videoMessageTrackEventDataPipCorner tL_videoMessageTrackEventDataPipCorner2 = new TL_videomessage.TL_videoMessageTrackEventDataPipCorner();
        byte b2 = this.x1;
        tL_videoMessageTrackEventDataPipCorner2.left = b2 != 2 || b2 == 3;
        tL_videoMessageTrackEventDataPipCorner2.bottom = b2 != 1 || b2 == 2;
        j(z10, tL_videoMessageTrackEventDataPipCorner2);
    }

    public final void J(Size size, int i, boolean z) {
        Handler handler = this.E;
        if (!this.W0 || handler == null) {
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
        handler.post(new t5a(this, size, i, z, runtimeExceptionArr, countDownLatch, (byte) 1));
        try {
            countDownLatch.await();
            RuntimeException runtimeException = runtimeExceptionArr[0];
            if (runtimeException != null) {
                throw runtimeException;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            hv3.f("Input size update was interrupted", e);
        }
    }

    public final void K() {
        EGLDisplay eGLDisplay = this.J;
        EGLSurface eGLSurface = this.L;
        int[] iArr = this.U;
        if (EGL14.eglQuerySurface(eGLDisplay, eGLSurface, 12375, iArr, 0)) {
            int i = iArr[0];
            if (EGL14.eglQuerySurface(this.J, this.L, 12374, iArr, 0)) {
                int i2 = iArr[0];
                if (i > 0 && i2 > 0 && (i != this.Q || i2 != this.R)) {
                    this.Q = i;
                    this.R = i2;
                    this.s.b("EGL output size changed: " + i + "x" + i2);
                }
                EGLSurface eGLSurface2 = this.M;
                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                    this.S = s(eGLSurface2, 12375);
                    this.T = s(this.M, 12374);
                }
            }
        }
    }

    public final void b() {
        if (this.h1) {
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
    }

    public final void c() {
        ByteBuffer byteBuffer;
        long j = this.i;
        if (j >= 0) {
            this.i = -1L;
            int i = this.b;
            int i2 = this.e;
            boolean z = i2 != 0;
            try {
                try {
                    if (z) {
                        GLES20.glBindBuffer(35051, i2);
                        byteBuffer = (ByteBuffer) GLES30.glMapBufferRange(35051, 0, (i * i) << 2, 1);
                    } else {
                        byteBuffer = this.f;
                        byteBuffer.position(0);
                    }
                    l32 l32Var = this.a;
                    if (byteBuffer != null && l32Var != null) {
                        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
                        createBitmap.copyPixelsFromBuffer(byteBuffer);
                        createBitmap.setHasAlpha(false);
                        this.j++;
                        l32Var.l(j, createBitmap);
                    }
                    if (z && byteBuffer != null) {
                        GLES30.glUnmapBuffer(35051);
                    }
                    if (z) {
                        GLES20.glBindBuffer(35051, 0);
                    }
                } catch (RuntimeException e) {
                    this.s.b("keyframe readback failed: " + e);
                    this.g = true;
                    if (z) {
                        GLES20.glBindBuffer(35051, 0);
                    }
                }
            } catch (Throwable th) {
                if (z) {
                    GLES20.glBindBuffer(35051, 0);
                }
                throw th;
            }
        }
    }

    public final void d(int i, float[] fArr, int i2, int i3, boolean z) {
        int i4;
        float[] fArr2;
        Size size;
        int i5;
        float f;
        float f2;
        if (this.l0 && this.p && this.O != 0) {
            boolean z2 = this.P;
            if ((z2 ? this.M0 : this.P0) != 0) {
                if (this.Y == null) {
                    this.Y = new g6a();
                }
                if (z2) {
                    i4 = this.N;
                    fArr2 = this.V;
                    size = this.l;
                    i5 = this.u;
                } else {
                    i4 = this.O;
                    fArr2 = this.W;
                    size = this.m;
                    i5 = this.v;
                }
                int i6 = i4;
                float[] fArr3 = fArr2;
                Size size2 = size;
                int i7 = i5;
                Size size3 = this.k;
                int i8 = this.t;
                if (size2 == null || size3 == null) {
                    return;
                }
                float max = Math.max(0.0f, Math.min(1.0f, E()));
                float f3 = this.p0;
                if (max <= 0.001f || max >= 0.999f) {
                    if (max < 0.999f) {
                        if (z) {
                            this.Y.c(i6, fArr3, size2, i7, this.X0, this.m0, this.n0, this.o0, f3, true, i2, i3, 0, 0.0f);
                            return;
                        }
                        return;
                    } else {
                        g6a g6aVar = this.Y;
                        int i9 = this.X0;
                        if (z) {
                            g6aVar.c(i, fArr, size3, i8, i9, this.m0, this.n0, this.o0, f3, true, i2, i3, 0, 0.0f);
                            return;
                        } else {
                            g6aVar.c(i6, fArr3, size2, i7, i9, 0.5f, 0.5f, 1.5f, 1.0f, false, i2, i3, 0, 0.0f);
                            return;
                        }
                    }
                }
                if (z) {
                    return;
                }
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glViewport(0, 0, i2, i3);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                int A = A();
                omf.e(max, this.m0, this.n0, this.o0, this.b2, this.c2);
                float f4 = omf.f(max);
                if (f4 > 0.0f) {
                    g6a g6aVar2 = this.Y;
                    int i10 = this.X0;
                    float[] fArr4 = this.b2;
                    f2 = 0.0f;
                    g6aVar2.c(i6, fArr3, size2, i7, i10, fArr4[0], fArr4[1], fArr4[2], f3, true, i2, i3, A, max);
                    f = f3;
                } else {
                    f = f3;
                    f2 = 0.0f;
                }
                g6a g6aVar3 = this.Y;
                int i11 = this.X0;
                float[] fArr5 = this.c2;
                g6aVar3.c(i, fArr, size3, i8, i11, fArr5[0], fArr5[1], fArr5[2], 1.0f, true, i2, i3, A, 1.0f - max);
                if (f4 < 1.0f) {
                    g6a g6aVar4 = this.Y;
                    int i12 = this.X0;
                    float[] fArr6 = this.b2;
                    g6aVar4.c(i6, fArr3, size2, i7, i12, fArr6[0], fArr6[1], fArr6[2], (1.0f - f4) * f, f4 <= f2, i2, i3, A, max);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0113, code lost:
    
        if ((r0 % 60) == 0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(boolean z) {
        long j;
        long j2;
        long j3;
        SurfaceTexture surfaceTexture = z ? this.H : this.F;
        if (!this.W0 || surfaceTexture == null) {
            return;
        }
        try {
            float[] fArr = z ? this.W : this.V;
            int i = z ? this.O : this.N;
            surfaceTexture.updateTexImage();
            surfaceTexture.getTransformMatrix(fArr);
            long timestamp = surfaceTexture.getTimestamp();
            this.L0++;
            if (z) {
                j2 = this.P0 + 1;
                this.P0 = j2;
                j = 1;
                this.n1 = SystemClock.elapsedRealtimeNanos();
            } else {
                j = 1;
                j2 = this.M0 + 1;
                this.M0 = j2;
                this.m1 = SystemClock.elapsedRealtimeNanos();
            }
            if (j2 == j) {
                this.s.b("first GL input frame: input=" + (z ? 1 : 0) + ", cameraTimestampNs=" + timestamp + ", elapsedMs=" + ((System.nanoTime() - this.V0) / 1000000));
            }
            if (z == this.P) {
                if (!this.Y0) {
                    r4a r4aVar = this.Z0;
                    if (!this.b1 && r4aVar != null && !o(i, fArr)) {
                        this.b1 = true;
                        r4aVar.run();
                    }
                    w(i, fArr);
                    return;
                }
                if (this.w && timestamp < this.z) {
                    w(i, fArr);
                    long j4 = this.Q0 + j;
                    this.Q0 = j4;
                    if (j4 == j) {
                        this.s.b("dropping pre-origin camera frame: deltaUs=" + ((timestamp - this.z) / 1000));
                        return;
                    }
                    return;
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long j5 = this.s0;
                if (j5 != 0) {
                    long j6 = elapsedRealtimeNanos - j5;
                    j3 = 50000000;
                    this.U0 = Math.max(this.U0, j6);
                    if (j6 > 50000000) {
                        this.T0++;
                    }
                } else {
                    j3 = 50000000;
                }
                long j7 = this.s0;
                if (j7 != 0 && elapsedRealtimeNanos - j7 <= j3) {
                    int i2 = this.r0;
                    this.r0 = i2 + 1;
                }
                K();
                this.s0 = elapsedRealtimeNanos;
                if (this.d0 != 0) {
                    f(i, timestamp, fArr);
                    return;
                }
                if (this.z0 == 0) {
                    this.w0 = true;
                    long k = k(timestamp);
                    I(k);
                    if (this.q1) {
                        GLES20.glBindFramebuffer(36160, 0);
                        GLES20.glViewport(0, 0, this.Q, this.R);
                        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                        GLES20.glClear(TLObject.FLAG_14);
                        h(this.s1, 0);
                        h(1 - this.s1, 1);
                    } else {
                        b();
                        e6a e6aVar = this.X;
                        boolean z2 = this.h1;
                        e6aVar.p(i, fArr, elapsedRealtimeNanos, z2 ? this.q : this.Q, z2 ? this.q : this.R);
                    }
                    if (k < this.A) {
                        D(k);
                    }
                    w(i, fArr);
                    return;
                }
                w(i, fArr);
                if (this.y0) {
                    if (!this.x0) {
                        long elapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                        if (this.X.o(i, fArr) <= 8) {
                            long j8 = this.h0;
                            if (j8 == 0) {
                                this.h0 = elapsedRealtimeNanos2;
                                j8 = elapsedRealtimeNanos2;
                            }
                            if (elapsedRealtimeNanos2 - j8 < 600000000) {
                                return;
                            }
                        }
                        if (this.h0 != 0) {
                            this.s.b("switch black frames skipped: ms=" + ((elapsedRealtimeNanos2 - this.h0) / 1000000.0f));
                        }
                        this.h0 = 0L;
                    }
                    boolean z3 = this.x0;
                    this.X.g(fArr, i, true);
                    this.x0 = true;
                    if (!z3) {
                        long elapsedRealtimeNanos3 = SystemClock.elapsedRealtimeNanos();
                        float f = (elapsedRealtimeNanos3 - this.B0) / 1000000.0f;
                        int d = l7a.d(this.G0, this.H0, Math.round(f));
                        this.s.b("camera switch first new frame: waitMs=" + f + ", rollingAverageMs=" + d);
                        this.z0 = (byte) 3;
                        this.A0 = elapsedRealtimeNanos3;
                    }
                    byte b = this.z0;
                    if ((b == 3 || b == 4) && !this.N0) {
                        Handler handler = this.E;
                        if (handler != null) {
                            handler.removeCallbacks(this.d1);
                        }
                        i();
                    }
                }
            }
        } catch (RuntimeException e) {
            x(e);
        }
    }

    public final void f(int i, long j, float[] fArr) {
        Size size;
        int i2;
        int i3;
        float[] fArr2;
        H();
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        float min = Math.min(1.0f, (elapsedRealtimeNanos - this.d0) / 4.6E8f);
        if (this.a0 == null) {
            this.a0 = new q7a();
        }
        boolean z = this.i0;
        if (z) {
            size = this.m;
            i2 = this.v;
        } else {
            size = this.l;
            i2 = this.u;
        }
        boolean z2 = size != null && size.equals(this.k) && i2 == this.t;
        if (!z2 && size != null) {
            this.X.D(size, i2);
        }
        e6a e6aVar = this.X;
        if (z) {
            i3 = this.O;
            fArr2 = this.W;
        } else {
            i3 = this.N;
            fArr2 = this.V;
        }
        e6aVar.f(fArr2, i3, false);
        if (!z2 && size != null) {
            this.X.D(this.k, this.t);
        }
        this.X.f(fArr, i, true);
        b();
        e6a e6aVar2 = this.X;
        q7a q7aVar = this.a0;
        boolean z3 = this.h1;
        e6aVar2.w(q7aVar, min, 0.0f, true, 0, z3 ? this.q : this.Q, z3 ? this.q : this.R, true);
        long k = k(j);
        if (k < this.A) {
            D(k);
        }
        if (!this.e2) {
            g();
            q();
        }
        t4a t4aVar = this.a1;
        if (t4aVar != null) {
            this.a1 = null;
            t4aVar.run();
        }
        if (min >= 1.0f) {
            this.d0 = 0L;
            this.a2 = 0;
            this.b0 = 150000000 + elapsedRealtimeNanos;
            this.c0 = elapsedRealtimeNanos + 400000000;
        }
    }

    public final void g() {
        if (this.a0 == null || this.M == EGL14.EGL_NO_SURFACE) {
            return;
        }
        float min = Math.min(1.0f, (SystemClock.elapsedRealtimeNanos() - this.d0) / 4.6E8f);
        EGLDisplay eGLDisplay = this.J;
        EGLSurface eGLSurface = this.M;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.K)) {
            this.X.w(this.a0, min, 0.0f, true, A(), this.S, this.T, false);
            B();
            EGL14.eglSwapBuffers(this.J, this.M);
            this.a2++;
            p();
        }
    }

    public final void h(int i, int i2) {
        Size size;
        int i3;
        float[] fArr;
        if (i == 1) {
            size = this.m;
            i3 = this.v;
            fArr = this.W;
        } else {
            size = this.l;
            i3 = this.u;
            fArr = this.V;
        }
        if (size != null) {
            if ((i == 1 ? this.P0 : this.M0) != 0) {
                boolean B = e6a.B(fArr);
                int height = ((((size.getHeight() + (size.getWidth() * 31)) * 31) + i3) * 31) + (this.X0 << 1) + (B ? 1 : 0);
                FloatBuffer[] floatBufferArr = this.k1;
                if (floatBufferArr[i] == null || this.l1[i] != height) {
                    floatBufferArr[i] = e6a.j(i3, this.X0, size, B);
                    this.l1[i] = height;
                }
                p5a.a(i2, this.q, this.R, this.j1);
                e6a e6aVar = this.X;
                int i4 = i == 1 ? this.O : this.N;
                FloatBuffer floatBuffer = this.k1[i];
                int[] iArr = this.j1;
                int i5 = iArr[0];
                int i6 = this.R - iArr[1];
                int i7 = iArr[2];
                e6aVar.getClass();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glViewport(i5, i6 - i7, i7, i7);
                GLES20.glDisable(3042);
                a6a a6aVar = e6aVar.g;
                GLES20.glUseProgram(a6aVar.a);
                e6aVar.o.position(0);
                GLES20.glVertexAttribPointer(0, 3, 5126, false, 12, (Buffer) e6aVar.o);
                floatBuffer.position(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) floatBuffer);
                GLES20.glUniformMatrix4fv(a6aVar.d, 1, false, fArr, 0);
                e6a.c(i4);
                GLES20.glDrawArrays(5, 0, 4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01a5 A[Catch: RuntimeException -> 0x0258, TryCatch #0 {RuntimeException -> 0x0258, blocks: (B:53:0x0106, B:55:0x011d, B:57:0x0132, B:60:0x0139, B:63:0x018e, B:65:0x0199, B:68:0x01a2, B:69:0x01a7, B:71:0x01c0, B:72:0x01c3, B:76:0x01d0, B:79:0x01ed, B:80:0x01d8, B:82:0x01dc, B:83:0x01ea, B:84:0x0210, B:86:0x0214, B:88:0x0218, B:92:0x0220, B:93:0x0237, B:96:0x024a, B:99:0x023e, B:100:0x0227, B:104:0x01a5, B:105:0x019c, B:108:0x0142, B:111:0x0152, B:113:0x015c, B:115:0x0172), top: B:52:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019c A[Catch: RuntimeException -> 0x0258, TryCatch #0 {RuntimeException -> 0x0258, blocks: (B:53:0x0106, B:55:0x011d, B:57:0x0132, B:60:0x0139, B:63:0x018e, B:65:0x0199, B:68:0x01a2, B:69:0x01a7, B:71:0x01c0, B:72:0x01c3, B:76:0x01d0, B:79:0x01ed, B:80:0x01d8, B:82:0x01dc, B:83:0x01ea, B:84:0x0210, B:86:0x0214, B:88:0x0218, B:92:0x0220, B:93:0x0237, B:96:0x024a, B:99:0x023e, B:100:0x0227, B:104:0x01a5, B:105:0x019c, B:108:0x0142, B:111:0x0152, B:113:0x015c, B:115:0x0172), top: B:52:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0199 A[Catch: RuntimeException -> 0x0258, TryCatch #0 {RuntimeException -> 0x0258, blocks: (B:53:0x0106, B:55:0x011d, B:57:0x0132, B:60:0x0139, B:63:0x018e, B:65:0x0199, B:68:0x01a2, B:69:0x01a7, B:71:0x01c0, B:72:0x01c3, B:76:0x01d0, B:79:0x01ed, B:80:0x01d8, B:82:0x01dc, B:83:0x01ea, B:84:0x0210, B:86:0x0214, B:88:0x0218, B:92:0x0220, B:93:0x0237, B:96:0x024a, B:99:0x023e, B:100:0x0227, B:104:0x01a5, B:105:0x019c, B:108:0x0142, B:111:0x0152, B:113:0x015c, B:115:0x0172), top: B:52:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a2 A[Catch: RuntimeException -> 0x0258, TryCatch #0 {RuntimeException -> 0x0258, blocks: (B:53:0x0106, B:55:0x011d, B:57:0x0132, B:60:0x0139, B:63:0x018e, B:65:0x0199, B:68:0x01a2, B:69:0x01a7, B:71:0x01c0, B:72:0x01c3, B:76:0x01d0, B:79:0x01ed, B:80:0x01d8, B:82:0x01dc, B:83:0x01ea, B:84:0x0210, B:86:0x0214, B:88:0x0218, B:92:0x0220, B:93:0x0237, B:96:0x024a, B:99:0x023e, B:100:0x0227, B:104:0x01a5, B:105:0x019c, B:108:0x0142, B:111:0x0152, B:113:0x015c, B:115:0x0172), top: B:52:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c0 A[Catch: RuntimeException -> 0x0258, TryCatch #0 {RuntimeException -> 0x0258, blocks: (B:53:0x0106, B:55:0x011d, B:57:0x0132, B:60:0x0139, B:63:0x018e, B:65:0x0199, B:68:0x01a2, B:69:0x01a7, B:71:0x01c0, B:72:0x01c3, B:76:0x01d0, B:79:0x01ed, B:80:0x01d8, B:82:0x01dc, B:83:0x01ea, B:84:0x0210, B:86:0x0214, B:88:0x0218, B:92:0x0220, B:93:0x0237, B:96:0x024a, B:99:0x023e, B:100:0x0227, B:104:0x01a5, B:105:0x019c, B:108:0x0142, B:111:0x0152, B:113:0x015c, B:115:0x0172), top: B:52:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d8 A[Catch: RuntimeException -> 0x0258, TryCatch #0 {RuntimeException -> 0x0258, blocks: (B:53:0x0106, B:55:0x011d, B:57:0x0132, B:60:0x0139, B:63:0x018e, B:65:0x0199, B:68:0x01a2, B:69:0x01a7, B:71:0x01c0, B:72:0x01c3, B:76:0x01d0, B:79:0x01ed, B:80:0x01d8, B:82:0x01dc, B:83:0x01ea, B:84:0x0210, B:86:0x0214, B:88:0x0218, B:92:0x0220, B:93:0x0237, B:96:0x024a, B:99:0x023e, B:100:0x0227, B:104:0x01a5, B:105:0x019c, B:108:0x0142, B:111:0x0152, B:113:0x015c, B:115:0x0172), top: B:52:0x0106 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        boolean z;
        float f;
        float f2;
        long l;
        byte b;
        long j;
        long j2;
        long j3;
        e6a e6aVar;
        byte b2;
        if (!this.W0 || this.z0 == 0) {
            return;
        }
        H();
        if (this.N0) {
            try {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                this.F0 = m(elapsedRealtimeNanos);
                float min = Math.min(1.0f, (elapsedRealtimeNanos - this.B0) / 4.6E8f);
                if (this.a0 == null) {
                    this.a0 = new q7a();
                }
                int A = A();
                boolean z2 = this.x0 && min >= 0.5f;
                float f3 = this.F0;
                EGLSurface eGLSurface = this.M;
                if (eGLSurface != EGL14.EGL_NO_SURFACE && EGL14.eglMakeCurrent(this.J, eGLSurface, eGLSurface, this.K)) {
                    this.X.w(this.a0, min, f3, z2, A, this.S, this.T, false);
                    B();
                    EGL14.eglSwapBuffers(this.J, this.M);
                    this.a2++;
                    p();
                }
                b();
                e6a e6aVar2 = this.X;
                q7a q7aVar = this.a0;
                boolean z3 = this.h1;
                e6aVar2.w(q7aVar, min, f3, z2, 0, z3 ? this.q : this.Q, z3 ? this.q : this.R, true);
                this.S0++;
                long l2 = l();
                if (l2 < this.A) {
                    D(l2);
                }
                if (min < 1.0f || !this.x0) {
                    q();
                    return;
                }
                e6a e6aVar3 = this.X;
                if (e6aVar3.C) {
                    if (e6aVar3.e) {
                        e6aVar3.w = e6aVar3.z;
                        e6aVar3.x = e6aVar3.y;
                        e6aVar3.B = true;
                        e6aVar3.A = elapsedRealtimeNanos;
                    }
                    e6aVar3.C = false;
                }
                this.z0 = (byte) 0;
                this.a2 = 0;
                this.b0 = 150000000 + elapsedRealtimeNanos;
                this.c0 = 400000000 + elapsedRealtimeNanos;
                this.s.b("shape turn completed: elapsedMs=" + ((elapsedRealtimeNanos - this.B0) / 1000000.0f));
                return;
            } catch (RuntimeException e) {
                this.z0 = (byte) 0;
                x(e);
                return;
            }
        }
        try {
            long elapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            long j4 = elapsedRealtimeNanos2 - this.A0;
            byte b3 = this.z0;
            if (b3 == 1) {
                this.F0 = m(elapsedRealtimeNanos2);
                z = true;
                if (j4 >= Math.max(33L, this.E0) * 1000000) {
                    this.z0 = this.x0 ? (byte) 3 : (byte) 2;
                    this.A0 = elapsedRealtimeNanos2;
                }
            } else {
                z = true;
                if (b3 == 2) {
                    this.F0 = m(elapsedRealtimeNanos2);
                } else if (b3 == 3 || b3 == 4) {
                    long j5 = this.C0;
                    if (j4 < j5) {
                        float max = Math.max(0.0f, Math.min(1.0f, j4 / j5));
                        f2 = xyb.B(max, 2.0f, 3.0f, max * max);
                        f = 1.0f;
                    } else {
                        this.z0 = (byte) 4;
                        float max2 = Math.max(0.0f, Math.min(1.0f, (j4 - j5) / this.D0));
                        f = 1.0f - ((3.0f - (max2 * 2.0f)) * (max2 * max2));
                        f2 = 1.0f;
                    }
                    b();
                    e6a e6aVar4 = this.X;
                    float f4 = this.F0;
                    boolean z4 = this.h1;
                    e6aVar4.t(f4, f, f2, !z4 ? this.q : this.Q, !z4 ? this.q : this.R);
                    this.S0++;
                    l = l();
                    if (l < this.A) {
                        D(l);
                    }
                    long j6 = this.C0 + this.D0;
                    if (this.z0 == 4 && j4 >= j6) {
                        e6aVar = this.X;
                        if (e6aVar.C) {
                            b2 = 0;
                        } else {
                            if (e6aVar.e) {
                                e6aVar.w = e6aVar.z;
                                e6aVar.x = e6aVar.y;
                                e6aVar.B = z;
                                e6aVar.A = elapsedRealtimeNanos2;
                            }
                            b2 = 0;
                            e6aVar.C = false;
                        }
                        this.z0 = b2;
                        this.s.b("synthetic camera switch completed: elapsedMs=" + ((elapsedRealtimeNanos2 - this.B0) / 1000000.0f) + ", syntheticFrames=" + this.S0);
                    }
                    b = this.z0;
                    if (b != 0 || this.E == null) {
                    }
                    if (this.x0 && (b == 3 || b == 4)) {
                        j2 = j6 - j4;
                        j3 = 70;
                        j = 33;
                    } else {
                        j = 33;
                        long max3 = Math.max(33L, this.E0);
                        Long.signum(max3);
                        j2 = (max3 * 1000000) - j4;
                        j3 = 33;
                    }
                    this.E.postDelayed(this.d1, Math.min(j3, this.z0 == 2 ? j : Math.max(1L, (j2 + 999999) / 1000000)));
                    return;
                }
            }
            f = 1.0f;
            f2 = 0.0f;
            b();
            e6a e6aVar42 = this.X;
            float f42 = this.F0;
            boolean z42 = this.h1;
            e6aVar42.t(f42, f, f2, !z42 ? this.q : this.Q, !z42 ? this.q : this.R);
            this.S0++;
            l = l();
            if (l < this.A) {
            }
            long j62 = this.C0 + this.D0;
            if (this.z0 == 4) {
                e6aVar = this.X;
                if (e6aVar.C) {
                }
                this.z0 = b2;
                this.s.b("synthetic camera switch completed: elapsedMs=" + ((elapsedRealtimeNanos2 - this.B0) / 1000000.0f) + ", syntheticFrames=" + this.S0);
            }
            b = this.z0;
            if (b != 0) {
            }
        } catch (RuntimeException e2) {
            this.z0 = (byte) 0;
            x(e2);
        }
    }

    public final void j(boolean z, TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData) {
        TL_videomessage.TL_videoMessageTrackEvent tL_videoMessageTrackEvent = new TL_videomessage.TL_videoMessageTrackEvent();
        tL_videoMessageTrackEvent.instant = z;
        tL_videoMessageTrackEvent.data = videoMessageTrackEventData;
        this.i1.add(tL_videoMessageTrackEvent);
    }

    public final long k(long j) {
        if (this.z != 0) {
            if (this.w) {
                j = Math.max(0L, j - this.z);
            } else {
                if (this.t0 < 0) {
                    this.t0 = j;
                    this.u0 = l();
                }
                j = Math.max(0L, j - this.t0) + this.u0;
            }
        }
        return Math.max(j, this.v0 + 1);
    }

    public final long l() {
        return Math.max(this.z == 0 ? this.v0 + 33333333 : Math.max(0L, SystemClock.elapsedRealtimeNanos() - this.z), this.v0 + 1);
    }

    public final float m(long j) {
        long max = Math.max(0L, j - this.B0);
        long max2 = Math.max(33L, this.E0) * 1000000;
        float f = ((this.X.a * 4.0f) / 48.0f) * 1.15f;
        if (max > max2) {
            return f * ((float) Math.sqrt((Math.log1p((max - max2) / max2) * 0.3499999940395355d) + 1.0d));
        }
        float max3 = 1.0f - Math.max(0.0f, Math.min(1.0f, max / max2));
        return (1.0f - (((max3 * max3) * max3) * max3)) * f;
    }

    public final void n() {
        final byte b = 0;
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.J = eglGetDisplay;
        if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            w5c.h("Unable to get EGL display");
            return;
        }
        int[] iArr = new int[2];
        final byte b2 = 1;
        if (!EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
            w5c.h("Unable to initialize EGL");
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (!EGL14.eglChooseConfig(this.J, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0) || iArr2[0] == 0) {
            w5c.h("Unable to choose EGL config");
            return;
        }
        EGLContext eglCreateContext = EGL14.eglCreateContext(this.J, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        this.K = eglCreateContext;
        a("Unable to create EGL context", eglCreateContext != EGL14.EGL_NO_CONTEXT);
        int[] iArr3 = {12344};
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.J, eGLConfigArr[0], this.n, iArr3, 0);
        this.L = eglCreateWindowSurface;
        a("Unable to create EGL surface", eglCreateWindowSurface != EGL14.EGL_NO_SURFACE);
        Surface surface = this.o;
        if (surface != null) {
            EGLSurface eglCreateWindowSurface2 = EGL14.eglCreateWindowSurface(this.J, eGLConfigArr[0], surface, iArr3, 0);
            this.M = eglCreateWindowSurface2;
            a("Unable to create preview EGL surface", eglCreateWindowSurface2 != EGL14.EGL_NO_SURFACE);
            this.S = s(this.M, 12375);
            this.T = s(this.M, 12374);
        }
        p();
        this.s.b("GL initialized: egl=" + iArr[0] + "." + iArr[1] + ", vendor=" + GLES20.glGetString(7936) + ", renderer=" + GLES20.glGetString(7937) + ", version=" + GLES20.glGetString(7938) + ", elapsedMs=" + ((System.nanoTime() - this.V0) / 1000000));
        boolean z = this.p;
        int i = z ? 2 : 1;
        int[] iArr4 = new int[i];
        GLES20.glGenTextures(i, iArr4, 0);
        int i2 = iArr4[0];
        this.N = i2;
        GLES20.glBindTexture(36197, i2);
        z(i2, this.t);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.N);
        this.F = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(this.k.getWidth(), this.k.getHeight());
        this.F.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener(this) { // from class: q5a
            public final /* synthetic */ v5a b;

            {
                this.b = this;
            }

            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                byte b3 = b;
                v5a v5aVar = this.b;
                switch (b3) {
                    case 0:
                        v5aVar.e(false);
                        break;
                    default:
                        v5aVar.e(true);
                        break;
                }
            }
        }, this.E);
        this.G = new Surface(this.F);
        if (z) {
            int i3 = iArr4[1];
            this.O = i3;
            GLES20.glBindTexture(36197, i3);
            z(i3, this.t);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            SurfaceTexture surfaceTexture2 = new SurfaceTexture(this.O);
            this.H = surfaceTexture2;
            surfaceTexture2.setDefaultBufferSize(this.k.getWidth(), this.k.getHeight());
            this.H.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener(this) { // from class: q5a
                public final /* synthetic */ v5a b;

                {
                    this.b = this;
                }

                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture22) {
                    byte b3 = b2;
                    v5a v5aVar = this.b;
                    switch (b3) {
                        case 0:
                            v5aVar.e(false);
                            break;
                        default:
                            v5aVar.e(true);
                            break;
                    }
                }
            }, this.E);
            this.I = new Surface(this.H);
        }
        e6a e6aVar = new e6a(this.q, this.t, this.k, this.r);
        this.X = e6aVar;
        int i4 = ((this.X0 % 360) + 360) % 360;
        if (e6aVar.s != i4) {
            e6aVar.s = i4;
            e6aVar.C();
        }
        short s = this.q;
        GLES20.glViewport(0, 0, s, s);
    }

    public final boolean o(int i, float[] fArr) {
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long j = this.f0;
        if (j == 0) {
            this.f0 = elapsedRealtimeNanos;
            j = elapsedRealtimeNanos;
        }
        if (elapsedRealtimeNanos - j > 600000000) {
            return false;
        }
        boolean z = this.X.o(i, fArr) <= 8;
        int i2 = this.g0;
        if (z) {
            this.g0 = i2 + 1;
            return z;
        }
        if (i2 > 0) {
            this.s.b("startup black frames skipped: count=" + this.g0 + ", elapsedMs=" + ((elapsedRealtimeNanos - this.f0) / 1000000.0f));
        }
        return z;
    }

    public final void p() {
        EGLDisplay eGLDisplay = this.J;
        EGLSurface eGLSurface = this.L;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.K)) {
            return;
        }
        ff5.p(Integer.toHexString(EGL14.eglGetError()), "Unable to make EGL context current: 0x");
    }

    public final void q() {
        if (this.e2) {
            return;
        }
        this.e2 = true;
        try {
            Choreographer.getInstance().postFrameCallback(this.f2);
        } catch (RuntimeException unused) {
            this.e2 = false;
            Handler handler = this.E;
            if (handler != null) {
                handler.postDelayed(this.d1, 16L);
            }
        }
    }

    public final boolean r() {
        if (this.l0 && this.p && this.O != 0) {
            long j = this.M1;
            if (j != 0 && SystemClock.uptimeMillis() - j < 460) {
                return true;
            }
            float E = E();
            if (E > 0.001f && E < 0.999f) {
                return true;
            }
        }
        return this.l0 && this.p && this.O != 0 && SystemClock.uptimeMillis() < this.Y1;
    }

    public final int s(EGLSurface eGLSurface, int i) {
        EGLDisplay eGLDisplay = this.J;
        int[] iArr = this.U;
        return !EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i, iArr, 0) ? this.q : Math.max(1, iArr[0]);
    }

    public final void t() {
        EGLSurface eGLSurface;
        EGLContext eGLContext;
        int i = this.d;
        g5a g5aVar = this.s;
        if (i != 0) {
            try {
                c();
                u();
            } catch (RuntimeException unused) {
            }
            g5aVar.b("keyframes captured: " + this.j);
        }
        q7a q7aVar = this.a0;
        if (q7aVar != null) {
            try {
                GLES20.glDeleteProgram(q7aVar.a);
            } catch (RuntimeException unused2) {
            }
            this.a0 = null;
        }
        g6a g6aVar = this.Y;
        if (g6aVar != null) {
            try {
                GLES20.glDeleteProgram(g6aVar.a);
                GLES20.glDeleteProgram(g6aVar.b);
            } catch (RuntimeException unused3) {
            }
            this.Y = null;
        }
        qh6 qh6Var = this.Z;
        if (qh6Var != null) {
            try {
                GLES20.glDeleteProgram(qh6Var.a);
                GLES20.glDeleteTextures(1, (int[]) qh6Var.d, 0);
            } catch (RuntimeException unused4) {
            }
            this.Z = null;
            this.k0 = null;
        }
        long nanoTime = this.V0 == 0 ? 0L : System.nanoTime() - this.V0;
        StringBuilder sb = new StringBuilder("GL summary: inputFrames=");
        sb.append(this.L0);
        sb.append(", inputFps=");
        sb.append(nanoTime <= 0 ? "n/a" : String.valueOf((this.L0 * 1.0E9d) / nanoTime));
        sb.append(", primaryInputFrames=");
        sb.append(this.M0);
        sb.append(", secondaryInputFrames=");
        sb.append(this.P0);
        sb.append(", preOriginFrames=");
        sb.append(this.Q0);
        sb.append(", submittedFrames=");
        sb.append(this.R0);
        sb.append(", submittedFps=");
        sb.append(nanoTime <= 0 ? "n/a" : String.valueOf((this.R0 * 1.0E9d) / nanoTime));
        sb.append(", syntheticFrames=");
        sb.append(this.S0);
        sb.append(", largeFrameGaps=");
        sb.append(this.T0);
        sb.append(", maxFrameGapMs=");
        sb.append(this.U0 / 1000000.0f);
        sb.append(", gpuSamples=0, gpuAverageMs=n/a, gpuMaxMs=0.0, swapAverageMs=");
        int i2 = this.I0;
        sb.append(i2 != 0 ? Float.valueOf((this.J0 / i2) / 1000000.0f) : "n/a");
        sb.append(", swapMaxMs=");
        sb.append(this.K0 / 1000000.0f);
        g5aVar.b(sb.toString());
        Handler handler = this.E;
        if (handler != null) {
            handler.removeCallbacks(this.d1);
        }
        EGLDisplay eGLDisplay = this.J;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY && (eGLSurface = this.L) != EGL14.EGL_NO_SURFACE && (eGLContext = this.K) != EGL14.EGL_NO_CONTEXT) {
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
        }
        SurfaceTexture surfaceTexture = this.F;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
        }
        SurfaceTexture surfaceTexture2 = this.H;
        if (surfaceTexture2 != null) {
            surfaceTexture2.setOnFrameAvailableListener(null);
        }
        Surface surface = this.G;
        if (surface != null) {
            surface.release();
            this.G = null;
        }
        SurfaceTexture surfaceTexture3 = this.F;
        if (surfaceTexture3 != null) {
            surfaceTexture3.release();
            this.F = null;
        }
        Surface surface2 = this.I;
        if (surface2 != null) {
            surface2.release();
            this.I = null;
        }
        SurfaceTexture surfaceTexture4 = this.H;
        if (surfaceTexture4 != null) {
            surfaceTexture4.release();
            this.H = null;
        }
        e6a e6aVar = this.X;
        if (e6aVar != null) {
            e6aVar.g.b();
            e6aVar.h.b();
            c6a c6aVar = e6aVar.i;
            if (c6aVar != null) {
                c6aVar.b();
            }
            b6a b6aVar = e6aVar.j;
            if (b6aVar != null) {
                b6aVar.b();
            }
            e6aVar.k.b();
            e6aVar.l.b();
            e6aVar.m.b();
            lf0 lf0Var = e6aVar.E;
            if (lf0Var != null) {
                lf0Var.b();
            }
            lf0 lf0Var2 = e6aVar.n;
            if (lf0Var2 != null) {
                lf0Var2.b();
            }
            int[] iArr = e6aVar.u;
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            int[] iArr2 = e6aVar.t;
            GLES20.glDeleteFramebuffers(iArr2.length, iArr2, 0);
            this.X = null;
        }
        int i3 = this.N;
        if (i3 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i3}, 0);
            this.N = 0;
        }
        int i4 = this.O;
        if (i4 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i4}, 0);
            this.O = 0;
        }
        EGLDisplay eGLDisplay2 = this.J;
        if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
            EGLSurface eGLSurface3 = this.L;
            if (eGLSurface3 != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.J, eGLSurface3);
            }
            EGLSurface eGLSurface4 = this.M;
            if (eGLSurface4 != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.J, eGLSurface4);
            }
            EGLContext eGLContext2 = this.K;
            if (eGLContext2 != EGL14.EGL_NO_CONTEXT) {
                EGL14.eglDestroyContext(this.J, eGLContext2);
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.J);
        }
        this.J = EGL14.EGL_NO_DISPLAY;
        this.K = EGL14.EGL_NO_CONTEXT;
        EGLSurface eGLSurface5 = EGL14.EGL_NO_SURFACE;
        this.L = eGLSurface5;
        this.M = eGLSurface5;
    }

    public final void u() {
        int[] iArr = new int[1];
        int i = this.e;
        if (i != 0) {
            iArr[0] = i;
            GLES20.glDeleteBuffers(1, iArr, 0);
            this.e = 0;
        }
        int i2 = this.d;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.d = 0;
        }
        int i3 = this.c;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.c = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0157 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(int i, float[] fArr) {
        long j;
        boolean z;
        float[] fArr2;
        long j2;
        long j3;
        float f;
        if (this.M == EGL14.EGL_NO_SURFACE || this.X == null) {
            return;
        }
        if (fArr != this.F1 && this.D1 && r()) {
            this.E1 = i;
            System.arraycopy(fArr, 0, this.F1, 0, 16);
            return;
        }
        float[] fArr3 = this.F1;
        if (fArr != fArr3) {
            this.E1 = i;
            System.arraycopy(fArr, 0, fArr3, 0, 16);
        }
        EGLDisplay eGLDisplay = this.J;
        EGLSurface eGLSurface = this.M;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.K)) {
            ff5.p(Integer.toHexString(EGL14.eglGetError()), "Unable to make preview EGL surface current: 0x");
            return;
        }
        e6a e6aVar = this.X;
        int i2 = this.S;
        int i3 = this.T;
        e6aVar.getClass();
        GLES20.glDisable(3042);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i2, i3);
        e6aVar.b(e6aVar.g, fArr);
        e6a.c(i);
        GLES20.glDrawArrays(5, 0, 4);
        this.d2 = true;
        d(i, fArr, this.S, this.T, false);
        int i4 = this.S;
        int i5 = this.T;
        if (this.l0 && this.p && this.O != 0) {
            float E = E();
            if (E > 0.001f && E < 0.999f) {
                j = 0;
                j2 = j;
                d(i, fArr, this.S, this.T, true);
                this.d2 = false;
                j3 = this.e0;
                if (j3 <= j2 || (j3 < j2 && this.b1)) {
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    if (this.e0 < j2) {
                        this.e0 = elapsedRealtimeNanos;
                        this.s.b("preview reveal started");
                    }
                    f = (elapsedRealtimeNanos - this.e0) / 4.2E8f;
                    if (f >= 1.0f) {
                        this.e0 = j2;
                    } else {
                        float max = Math.max(0.0f, Math.min(1.0f, f));
                        float B = xyb.B(max, 2.0f, 3.0f, max * max);
                        e6a e6aVar2 = this.X;
                        float f2 = 1.0f - B;
                        float max2 = Math.max(0.0f, Math.min(1.0f, f2 * 3.0f));
                        int i6 = this.S;
                        int i7 = this.T;
                        e6aVar2.getClass();
                        GLES20.glDisable(3042);
                        short s = e6aVar2.a;
                        e6aVar2.s(i, fArr, 4, s, s);
                        e6aVar2.D = -1.0f;
                        e6aVar2.r(Math.max(0.5f, f2 * 36.0f));
                        e6aVar2.D = -1.0f;
                        if (e6aVar2.E == null) {
                            lf0 lf0Var = new lf0("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = aTextureCoord.xy;\n}\n", "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float uAlpha;\nvoid main() {\n    gl_FragColor = vec4(texture2D(sTexture, vTextureCoord).rgb * uAlpha, uAlpha);\n}\n");
                            e6aVar2.E = lf0Var;
                            e6aVar2.F = GLES20.glGetUniformLocation(lf0Var.a, "uAlpha");
                        }
                        GLES20.glBindFramebuffer(36160, 0);
                        GLES20.glViewport(0, 0, i6, i7);
                        e6aVar2.d(e6aVar2.E, 0, 0);
                        e6aVar2.e(0, 7);
                        GLES20.glUniform1f(e6aVar2.F, max2);
                        GLES20.glEnable(3042);
                        GLES20.glBlendFunc(772, 771);
                        GLES20.glDrawArrays(5, 0, 4);
                        GLES20.glDisable(3042);
                    }
                }
                B();
                if (EGL14.eglSwapBuffers(this.J, this.M)) {
                    p();
                    return;
                } else {
                    ff5.p(Integer.toHexString(EGL14.eglGetError()), "Unable to swap preview EGL buffers: 0x");
                    return;
                }
            }
        }
        if (this.z0 == 0 || !this.N0) {
            j = 0;
            if (this.d0 == 0 && SystemClock.elapsedRealtimeNanos() >= this.c0) {
                z = false;
                if (this.Z1 || z) {
                    fArr2 = this.j0;
                    if (fArr2 == null && (this.l0 || z)) {
                        fArr2 = i7a.c[0];
                    }
                    if (fArr2 != null) {
                        qh6 qh6Var = this.Z;
                        if (qh6Var == null) {
                            qh6Var = new qh6();
                            this.Z = qh6Var;
                        }
                        if (fArr2 != this.k0) {
                            qh6Var.a(fArr2);
                            this.k0 = fArr2;
                        }
                        qh6 qh6Var2 = this.Z;
                        qh6Var2.getClass();
                        GLES20.glBindFramebuffer(36160, 0);
                        GLES20.glViewport(0, 0, i4, i5);
                        GLES20.glEnable(3042);
                        GLES20.glBlendFunc(0, 771);
                        GLES20.glUseProgram(qh6Var2.a);
                        GLES20.glEnableVertexAttribArray(0);
                        GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) qh6Var2.f);
                        GLES20.glUniform1f(qh6Var2.c, 1.5f / Math.max(1.0f, i4 * 0.5f));
                        GLES20.glActiveTexture(33985);
                        GLES20.glBindTexture(3553, ((int[]) qh6Var2.d)[0]);
                        GLES20.glUniform1i(qh6Var2.b, 1);
                        GLES20.glDrawArrays(5, 0, 4);
                        GLES20.glActiveTexture(33984);
                        GLES20.glDisable(3042);
                    }
                }
                j2 = j;
                d(i, fArr, this.S, this.T, true);
                this.d2 = false;
                j3 = this.e0;
                if (j3 <= j2) {
                }
                long elapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                if (this.e0 < j2) {
                }
                f = (elapsedRealtimeNanos2 - this.e0) / 4.2E8f;
                if (f >= 1.0f) {
                }
                B();
                if (EGL14.eglSwapBuffers(this.J, this.M)) {
                }
            }
        } else {
            j = 0;
        }
        z = true;
        if (this.Z1) {
        }
        fArr2 = this.j0;
        if (fArr2 == null) {
            fArr2 = i7a.c[0];
        }
        if (fArr2 != null) {
        }
        j2 = j;
        d(i, fArr, this.S, this.T, true);
        this.d2 = false;
        j3 = this.e0;
        if (j3 <= j2) {
        }
        long elapsedRealtimeNanos22 = SystemClock.elapsedRealtimeNanos();
        if (this.e0 < j2) {
        }
        f = (elapsedRealtimeNanos22 - this.e0) / 4.2E8f;
        if (f >= 1.0f) {
        }
        B();
        if (EGL14.eglSwapBuffers(this.J, this.M)) {
        }
    }

    public final void w(int i, float[] fArr) {
        if (this.z0 == 0) {
            v(i, fArr);
        }
        t4a t4aVar = this.a1;
        if (t4aVar != null) {
            this.a1 = null;
            t4aVar.run();
        }
    }

    public final void x(RuntimeException runtimeException) {
        this.s.a("GL error", runtimeException);
        u4a u4aVar = this.C;
        if (u4aVar != null) {
            zp8 zp8Var = u4aVar.b;
            ((f7a) zp8Var.b).i.post(new u6a(zp8Var, runtimeException, (byte) 0));
        }
    }

    public final void y(long j) {
        int i;
        int glGetError;
        if (this.a == null || this.g || this.b <= 0 || this.i >= 0) {
            return;
        }
        long j2 = this.h;
        if (j2 == Long.MIN_VALUE || j - j2 >= 250000000) {
            if (this.d == 0) {
                g5a g5aVar = this.s;
                String glGetString = GLES20.glGetString(7938);
                if (glGetString == null || !glGetString.startsWith("OpenGL ES 3")) {
                    g5aVar.b("keyframes unavailable: " + glGetString);
                } else {
                    int i2 = this.b;
                    int[] iArr = new int[1];
                    GLES20.glGenTextures(1, iArr, 0);
                    int i3 = iArr[0];
                    this.c = i3;
                    GLES20.glBindTexture(3553, i3);
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glTexParameteri(3553, 10240, 9729);
                    GLES20.glTexImage2D(3553, 0, 6408, i2, i2, 0, 6408, 5121, null);
                    GLES20.glBindTexture(3553, 0);
                    GLES20.glGenFramebuffers(1, iArr, 0);
                    int i4 = iArr[0];
                    this.d = i4;
                    GLES20.glBindFramebuffer(36160, i4);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.c, 0);
                    int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
                    GLES20.glBindFramebuffer(36160, 0);
                    if (Build.VERSION.SDK_INT >= 24) {
                        GLES20.glGenBuffers(1, iArr, 0);
                        int i5 = iArr[0];
                        this.e = i5;
                        GLES20.glBindBuffer(35051, i5);
                        GLES20.glBufferData(35051, (i2 * i2) << 2, null, 35041);
                        GLES20.glBindBuffer(35051, 0);
                    } else {
                        this.f = ByteBuffer.allocateDirect((i2 * i2) << 2).order(ByteOrder.nativeOrder());
                    }
                    if (glCheckFramebufferStatus != 36053) {
                        g5aVar.b("keyframes unavailable: framebuffer status=0x" + Integer.toHexString(glCheckFramebufferStatus));
                        u();
                    }
                }
                this.g = true;
                return;
            }
            this.h = j;
            int i6 = this.b;
            boolean glIsEnabled = GLES20.glIsEnabled(3089);
            if (glIsEnabled) {
                GLES20.glDisable(3089);
            }
            GLES20.glBindFramebuffer(36008, 0);
            GLES20.glBindFramebuffer(36009, this.d);
            if (this.h1) {
                p5a.a(0, this.q, this.R, this.j1);
                int i7 = this.R;
                int[] iArr2 = this.j1;
                int i8 = i7 - iArr2[1];
                int i9 = iArr2[2];
                int i10 = i8 - i9;
                int i11 = iArr2[0];
                int i12 = i11 + i9;
                int i13 = i9 + i10;
                i = 36008;
                GLES30.glBlitFramebuffer(i11, i10, i12, i13, 0, i6, i6, 0, TLObject.FLAG_14, 9729);
            } else {
                i = 36008;
                GLES30.glBlitFramebuffer(0, 0, this.Q, this.R, 0, i6, i6, 0, TLObject.FLAG_14, 9729);
            }
            GLES20.glBindFramebuffer(i, this.d);
            int i14 = this.e;
            if (i14 != 0) {
                GLES20.glBindBuffer(35051, i14);
                GLES30.glReadPixels(0, 0, i6, i6, 6408, 5121, 0);
                GLES20.glBindBuffer(35051, 0);
            } else {
                this.f.position(0);
                GLES20.glReadPixels(0, 0, i6, i6, 6408, 5121, this.f);
            }
            GLES20.glBindFramebuffer(36160, 0);
            if (glIsEnabled) {
                GLES20.glEnable(3089);
            }
            if (this.j != 0 || (glGetError = GLES20.glGetError()) == 0) {
                this.i = j / 1000;
                return;
            }
            this.s.b("keyframes unavailable: readback error=0x" + Integer.toHexString(glGetError));
            this.g = true;
        }
    }

    public final void z(int i, int i2) {
        GLES20.glBindTexture(36197, i);
        int i3 = i2 == this.q ? 9728 : 9729;
        GLES20.glTexParameteri(36197, 10241, i3);
        GLES20.glTexParameteri(36197, 10240, i3);
    }
}
