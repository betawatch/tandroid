// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vb4 extends vs2 {
    public static final int[] Q = {2, 3, 6, 7, 8, 9, 11, 14};
    public static final int[] R = {1920, 1088};
    public static final short S;
    public int H;
    public boolean I;
    public jw4 J;
    public jw4 K;
    public boolean L;
    public ScheduledFuture M;
    public CountDownLatch N;
    public volatile boolean O;
    public volatile RuntimeException P;
    public final f55 d;
    public mf3 e;
    public final int f;
    public final Surface h;
    public final SurfaceTexture n;
    public final float[] r;
    public final ConcurrentLinkedQueue s;
    public final ScheduledExecutorService w;
    public final boolean x;
    public int y;

    /* JADX WARN: Type inference failed for: r0v7, types: [int, short] */
    static {
        S = (int) (t7f.S() ? 20000L : 500L);
    }

    public vb4(f55 f55Var, final qaf qafVar, boolean z, boolean z2) {
        super(qafVar);
        this.d = f55Var;
        this.L = z;
        this.x = z2;
        try {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            ncg.d();
            int i = iArr[0];
            ncg.b(36197, i, 9729);
            this.f = i;
            SurfaceTexture surfaceTexture = new SurfaceTexture(i);
            this.n = surfaceTexture;
            this.r = new float[16];
            this.s = new ConcurrentLinkedQueue();
            this.w = Executors.newSingleThreadScheduledExecutor(new nt2("ExtTexMgr:Timer", (byte) 2));
            surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: ub4
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    qafVar.f(new tb4(vb4.this, (byte) 3), false);
                }
            });
            this.h = new Surface(surfaceTexture);
        } catch (o55 e) {
            throw new laf(e);
        }
    }

    public static float u(float f, int i) {
        int i2 = i;
        for (int i3 = 2; i3 <= 256; i3 <<= 1) {
            int i4 = (((i + i3) - 1) / i3) * i3;
            if (x(f, i4, i) < x(f, i2, i)) {
                i2 = i4;
            }
        }
        for (int i5 = 0; i5 < 2; i5++) {
            int i6 = R[i5];
            if (i6 >= i && x(f, i6, i) < x(f, i2, i)) {
                i2 = i6;
            }
        }
        return x(f, i2, i) > 1.0E-9f ? f : i / i2;
    }

    public static float x(float f, int i, int i2) {
        float f2 = 1.0f;
        for (int i3 = 0; i3 <= 2; i3++) {
            float f3 = ((i2 - i3) / i) - f;
            if (Math.abs(f3) < f2) {
                f2 = Math.abs(f3);
            }
        }
        return f2;
    }

    @Override // j55
    public final void C() {
        ((qaf) this.a).f(new vf1(this, this.e, (byte) 2), true);
    }

    @Override // vs2, j55
    public final void I(m55 m55Var) {
        ((qaf) this.a).f(new tb4(this, (byte) 4), true);
    }

    @Override // vs2
    public final void d() {
        this.O = true;
    }

    @Override // vs2
    public final void e() {
        this.y = 0;
        this.J = null;
        this.s.clear();
        this.K = null;
        super.e();
    }

    @Override // vs2
    public final Surface f() {
        return this.h;
    }

    @Override // vs2
    public final int g() {
        return this.s.size();
    }

    @Override // vs2
    public final void k(jw4 jw4Var) {
        this.K = jw4Var;
        if (!this.L) {
            this.s.add(jw4Var);
        }
        ((qaf) this.a).f(new tb4(this, (byte) 0), true);
    }

    @Override // vs2
    public final void l() {
        this.n.release();
        this.h.release();
        this.w.shutdownNow();
    }

    @Override // vs2
    public final void m() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.N = countDownLatch;
        ((qaf) this.a).f(new tb4(this, (byte) 2), true);
        try {
            if (!countDownLatch.await(S, TimeUnit.MILLISECONDS)) {
                cdg.g("ExtTexMgr", "Timeout reached while waiting for latch to be unblocked.");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            cdg.g("ExtTexMgr", "Interrupted when waiting for MediaCodec frames to arrive.");
        }
        this.N = null;
        if (this.P != null) {
            throw this.P;
        }
    }

    @Override // vs2
    public final void n(jw4 jw4Var, boolean z) {
        this.L = z;
        if (z) {
            this.K = jw4Var;
            dt4 dt4Var = jw4Var.a;
            this.n.setDefaultBufferSize(dt4Var.A, dt4Var.B);
        }
    }

    @Override // vs2
    public final void q(mf3 mf3Var) {
        this.y = 0;
        this.e = mf3Var;
    }

    @Override // vs2
    public final void s() {
        ((qaf) this.a).f(new tb4(this, (byte) 1), true);
    }

    public final void v() {
        if (this.y == 0 || this.H == 0 || this.J != null) {
            return;
        }
        this.n.updateTexImage();
        this.H--;
        jw4 jw4Var = (jw4) this.s.element();
        this.J = jw4Var;
        this.y--;
        this.n.getTransformMatrix(this.r);
        long timestamp = (this.n.getTimestamp() / 1000) + jw4Var.b;
        if (this.x) {
            float[] fArr = this.r;
            dt4 dt4Var = jw4Var.a;
            int i = dt4Var.A;
            int i2 = dt4Var.B;
            int i3 = fArr.length != 16 ? 1 : 0;
            int[] iArr = Q;
            for (int i4 = 0; i4 < 8; i4++) {
                i3 |= Math.abs(fArr[iArr[i4]]) > 1.0E-9f ? 1 : 0;
            }
            int i5 = i3 | (Math.abs(fArr[10] - 1.0f) > 1.0E-9f ? 1 : 0) | (Math.abs(fArr[15] - 1.0f) > 1.0E-9f ? 1 : 0);
            char c = '\r';
            char c2 = '\f';
            char c3 = 4;
            if (Math.abs(fArr[0]) > 1.0E-9f && Math.abs(fArr[5]) > 1.0E-9f) {
                r2 = (Math.abs(fArr[4]) <= 1.0E-9f ? 0 : 1) | i5 | (Math.abs(fArr[1]) > 1.0E-9f ? 1 : 0);
                c2 = '\r';
                c = '\f';
                c3 = 5;
            } else if (Math.abs(fArr[1]) <= 1.0E-9f || Math.abs(fArr[4]) <= 1.0E-9f) {
                r11 = -1;
                c = 65535;
                c2 = 65535;
                c3 = 65535;
            } else {
                r11 = 1;
                r2 = i5 | (Math.abs(fArr[0]) > 1.0E-9f ? 1 : 0) | (Math.abs(fArr[5]) > 1.0E-9f ? 1 : 0);
            }
            if (r2 != 0) {
                LinkedHashMap linkedHashMap = mb3.a;
                synchronized (mb3.class) {
                }
            } else {
                float f = fArr[r11];
                float f2 = fArr[c];
                if (Math.abs(f) + 1.0E-9f < 1.0f) {
                    float copySign = Math.copySign(u(Math.abs(f), i), f);
                    mb3.b();
                    fArr[r11] = copySign;
                    fArr[c] = ((f - copySign) * 0.5f) + f2;
                }
                float f3 = fArr[c3];
                float f4 = fArr[c2];
                if (Math.abs(f3) + 1.0E-9f < 1.0f) {
                    float copySign2 = Math.copySign(u(Math.abs(f3), i2), f3);
                    mb3.b();
                    fArr[c3] = copySign2;
                    fArr[c2] = ((f3 - copySign2) * 0.5f) + f4;
                }
            }
        }
        mf3 mf3Var = this.e;
        mf3Var.getClass();
        mf3Var.h.h("uTexTransformationMatrix", this.r);
        mf3 mf3Var2 = this.e;
        mf3Var2.getClass();
        f55 f55Var = this.d;
        int i6 = this.f;
        dt4 dt4Var2 = jw4Var.a;
        mf3Var2.c(f55Var, new m55(i6, -1, dt4Var2.A, dt4Var2.B), timestamp);
        ((jw4) this.s.remove()).getClass();
        mb3.c();
    }

    public final void w() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        while (true) {
            int i = this.H;
            concurrentLinkedQueue = this.s;
            if (i <= 0) {
                break;
            }
            this.H = i - 1;
            this.n.updateTexImage();
            concurrentLinkedQueue.remove();
        }
        if (this.N == null || !concurrentLinkedQueue.isEmpty()) {
            return;
        }
        this.N.countDown();
    }
}
