// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import android.view.Display;
import android.view.Surface;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class yp9 {
    public CameraCaptureSession A;
    public long A0;
    public CaptureRequest.Builder B;
    public int B0;
    public CaptureRequest.Builder C;
    public long C0;
    public lq9 D;
    public long D0;
    public volatile mr9 E;
    public long E0;
    public mr9 F;
    public long F0;
    public mr9 G;
    public long G0;
    public nr9 H;
    public long H0;
    public or9 I;
    public long I0;
    public Range J;
    public long J0;
    public kp K;
    public long K0;
    public long L;
    public long L0;
    public volatile float M;
    public double M0;
    public long N0;
    public boolean O;
    public long O0;
    public boolean P;
    public long P0;
    public int Q;
    public long Q0;
    public int R;
    public long R0;
    public int S;
    public long S0;
    public int T;
    public long T0;
    public volatile boolean U;
    public long U0;
    public boolean V;
    public long V0;
    public boolean W;
    public long W0;
    public volatile boolean X;
    public long X0;
    public volatile boolean Y;
    public long Y0;
    public volatile boolean Z;
    public long Z0;
    public final Context a;
    public boolean a0;
    public long a1;
    public final CameraManager b;
    public boolean b0;
    public double b1;
    public final ur5 c;
    public boolean c0;
    public long c1;
    public final rr9 d;
    public boolean d0;
    public long d1;
    public final short e;
    public boolean e0;
    public long e1;
    public final int f;
    public byte f0;
    public long f1;
    public final nr9 g;
    public wp9 g0;
    public long g1;
    public final or9 h;
    public wp9 h0;
    public long h1;
    public final boolean i;
    public boolean i0;
    public long i1;
    public final cq9 j;
    public boolean j0;
    public final rk1 j1;
    public final us8 k;
    public boolean k0;
    public final op9 k1;
    public boolean l0;
    public final op9 l1;
    public HandlerThread m;
    public boolean m0;
    public final ws5 m1;
    public Handler n;
    public boolean n0;
    public final sp9 n1;
    public String o;
    public CameraDevice o0;
    public final sp9 o1;
    public CameraCharacteristics p;
    public wp9 p0;
    public final tp9 p1;
    public volatile Size q;
    public mr9 q0;
    public final tp9 q1;
    public volatile int r;
    public final up9 r1;
    public Surface s;
    public Surface t;
    public volatile boolean t0;
    public Surface u;
    public xp9 u0;
    public hq9 v;
    public xp9 v0;
    public bq9 w;
    public int w0;
    public bq9 x;
    public HandlerThread x0;
    public CameraDevice y;
    public long y0;
    public CameraCaptureSession z;
    public long z0;
    public final Rect l = new Rect();
    public float N = 1.0f;
    public final ArrayList r0 = new ArrayList();
    public final ArrayList s0 = new ArrayList();
    public int s1 = 1;

    public yp9(Context context, ur5 ur5Var, rr9 rr9Var, int i, nr9 nr9Var, or9 or9Var, boolean z, cq9 cq9Var, us8 us8Var) {
        byte b = 1;
        rk1 rk1Var = new rk1(this, (byte) 6);
        this.j1 = rk1Var;
        this.k1 = new op9(this, (byte) 7);
        this.l1 = new op9(this, (byte) 8);
        this.m1 = new ws5(this, (byte) 2);
        byte b2 = 0;
        this.n1 = new sp9(this, b2);
        this.o1 = new sp9(this, b);
        this.p1 = new tp9(this, b2);
        this.q1 = new tp9(this, b);
        this.r1 = new up9(this);
        this.a = context.getApplicationContext();
        this.b = (CameraManager) context.getSystemService("camera");
        this.c = ur5Var;
        this.d = rr9Var;
        this.e = rr9Var.a;
        this.f = i;
        this.g = nr9Var;
        this.h = or9Var;
        this.i = z;
        this.j = cq9Var;
        this.k = us8Var;
        ur5Var.addOnLayoutChangeListener(rk1Var);
    }

    public static Range A(Range[] rangeArr, int i) {
        Range range = null;
        if (rangeArr == null) {
            return null;
        }
        int i2 = i > 30 ? i / 2 : 1;
        Range range2 = null;
        for (Range range3 : rangeArr) {
            if (range3.contains((Range) Integer.valueOf(i))) {
                if (((Integer) range3.getUpper()).intValue() == i && ((Integer) range3.getLower()).intValue() >= i2 && (range == null || ((Integer) range3.getLower()).intValue() < ((Integer) range.getLower()).intValue())) {
                    range = range3;
                }
                if (range2 == null || ((Integer) range3.getLower()).intValue() > ((Integer) range2.getLower()).intValue() || (((Integer) range3.getLower()).equals(range2.getLower()) && ((Integer) range3.getUpper()).intValue() < ((Integer) range2.getUpper()).intValue())) {
                    range2 = range3;
                }
            }
        }
        return range != null ? range : range2;
    }

    public static boolean C(CameraCharacteristics cameraCharacteristics) {
        Integer num;
        return (cameraCharacteristics == null || (num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE)) == null || num.intValue() != 1) ? false : true;
    }

    public static float R(CameraCharacteristics cameraCharacteristics) {
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect == null || rect.width() <= 0 || rect.height() <= 0) {
            return 1.3333334f;
        }
        return Math.max(rect.width(), rect.height()) / Math.min(rect.width(), rect.height());
    }

    public static float U(double d, long j, long j2) {
        if (j2 == 0) {
            return 0.0f;
        }
        double d2 = j2;
        double d3 = j / d2;
        return (float) (Math.sqrt(Math.max(0.0d, (d / d2) - (d3 * d3))) / 1000000.0d);
    }

    public static long c(Size size) {
        return size.getWidth() * size.getHeight();
    }

    public static float d(long j, long j2) {
        if (j2 == 0) {
            return 0.0f;
        }
        return (j / j2) / 1000000.0f;
    }

    public static String e(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "UNKNOWN" : "CAMERA_SERVICE" : "CAMERA_DEVICE" : "CAMERA_DISABLED" : "MAX_CAMERAS_IN_USE" : "CAMERA_IN_USE";
    }

    public static kp h(Size[] sizeArr, float f, rr9 rr9Var, nr9 nr9Var) {
        short s;
        kp i;
        nr9 nr9Var2;
        kp i2;
        nr9 nr9Var3 = nr9.c;
        if (nr9Var == nr9Var3) {
            s = rr9Var.a;
        } else {
            s = 720;
            rr9 rr9Var2 = rr9.b;
            nr9 nr9Var4 = nr9.a;
            if (rr9Var == rr9Var2) {
                if (nr9Var == nr9Var4) {
                    s = 960;
                }
            } else if (nr9Var != nr9Var4) {
                s = 540;
            }
        }
        kp i3 = i(sizeArr, f, s, nr9Var);
        if (i3 != null) {
            return i3;
        }
        if (rr9Var == rr9.c && nr9Var == (nr9Var2 = nr9.b) && (i2 = i(sizeArr, f, 480, nr9Var2)) != null) {
            return i2;
        }
        short s2 = rr9Var.a;
        if (nr9Var != nr9Var3 && (i = i(sizeArr, f, s2, nr9Var3)) != null) {
            return i;
        }
        short s3 = rr9Var.a;
        Size size = null;
        for (Size size2 : sizeArr) {
            if (Math.min(size2.getWidth(), size2.getHeight()) <= 1088 && Math.max(size2.getWidth(), size2.getHeight()) <= 1920 && Math.min(size2.getWidth(), size2.getHeight()) >= s3 && (size == null || c(size2) < c(size))) {
                size = size2;
            }
        }
        if (size == null) {
            for (Size size3 : sizeArr) {
                if (Math.min(size3.getWidth(), size3.getHeight()) <= 1088 && Math.max(size3.getWidth(), size3.getHeight()) <= 1920 && (size == null || Math.min(size3.getWidth(), size3.getHeight()) > Math.min(size.getWidth(), size.getHeight()) || (Math.min(size3.getWidth(), size3.getHeight()) == Math.min(size.getWidth(), size.getHeight()) && c(size3) < c(size)))) {
                    size = size3;
                }
            }
            if (size == null) {
                wtb.i("Camera has no output at or below the bandwidth cap");
                return null;
            }
        }
        return new kp((Object) size, (Object) nr9Var3, Math.min(Math.min(size.getWidth(), size.getHeight()), 1088), (byte) 14);
    }

    public static kp i(Size[] sizeArr, float f, int i, nr9 nr9Var) {
        kp kpVar = null;
        float f2 = 0.0f;
        for (Size size : sizeArr) {
            int y = uv6.y(i, 15, 100, i);
            int min = Math.min(1920, i << 1);
            int min2 = Math.min(size.getWidth(), size.getHeight());
            int max = Math.max(size.getWidth(), size.getHeight());
            if (min2 >= i && min2 <= y && max <= min) {
                float min3 = (Math.min(1.0f, f / (Math.max(size.getWidth(), size.getHeight()) / Math.min(size.getWidth(), size.getHeight()))) * i) / Math.min(size.getWidth(), size.getHeight());
                if (kpVar == null || min3 > f2 || (min3 == f2 && c(size) < c((Size) kpVar.c))) {
                    kpVar = new kp((Object) size, (Object) nr9Var, i, (byte) 14);
                    f2 = min3;
                }
            }
        }
        return kpVar;
    }

    public static boolean o(int[] iArr, int i) {
        if (iArr != null) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long x(long j) {
        if (j == 0) {
            return -1L;
        }
        return (SystemClock.elapsedRealtimeNanos() - j) / 1000000;
    }

    public final void B(CameraDevice cameraDevice, String str, IllegalStateException illegalStateException) {
        String str2;
        int i = 1;
        if (cameraDevice == this.y) {
            k();
            this.y = null;
            l(cameraDevice, 1);
            if (illegalStateException == null) {
                illegalStateException = new IllegalStateException("Active camera ".concat(str));
            }
            L(illegalStateException);
            return;
        }
        if (cameraDevice == this.o0) {
            this.o0 = null;
        }
        if (!this.k0) {
            l(cameraDevice, 1);
            return;
        }
        cq9 cq9Var = this.j;
        StringBuilder l = b00.l("camera dual-active fallback: reason=standby device ", str);
        if (illegalStateException == null) {
            str2 = "";
        } else {
            str2 = ", error=" + illegalStateException;
        }
        l.append(str2);
        cq9Var.b(l.toString());
        boolean z = false;
        this.k0 = false;
        this.i0 = false;
        this.j0 = true;
        this.p0 = null;
        m();
        boolean z2 = this.U && this.y != null && this.z == null && !this.V;
        if (this.V && this.q0 != null) {
            z = true;
        }
        if (z2) {
            i = 3;
        } else if (z) {
            i = 4;
        }
        l(cameraDevice, i);
    }

    public final boolean D(String str, String str2) {
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        for (Set<String> set : this.b.getConcurrentCameraIds()) {
            if (set.contains(str) && set.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean E() {
        CameraCharacteristics cameraCharacteristics;
        return this.F == mr9.b && (cameraCharacteristics = this.p) != null && Boolean.TRUE.equals(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE));
    }

    public final void F(CameraDevice cameraDevice) {
        this.r0.remove(cameraDevice);
        this.s0.remove(cameraDevice);
        if (cameraDevice == this.y) {
            this.y = null;
        }
        if (cameraDevice == this.o0) {
            this.o0 = null;
        }
        cq9 cq9Var = this.j;
        StringBuilder sb = new StringBuilder("camera device closed: id=");
        sb.append(cameraDevice.getId());
        sb.append(", owned=");
        sb.append(this.r0.size());
        sb.append(", closing=");
        sb.append(this.s0.size());
        sb.append(", afterClose=");
        int i = this.s1;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "APPLY_REQUEST" : "CONTINUE_SWITCH" : "RETRY_SESSION" : "REOPEN" : "NONE");
        sb.append(", closeElapsedMs=");
        sb.append(x(this.z0));
        cq9Var.b(sb.toString());
        if (this.s0.isEmpty()) {
            int i2 = this.s1;
            this.s1 = 1;
            if (!this.U || this.Y || i2 == 1) {
                return;
            }
            int F = km8.F(i2);
            if (F == 1) {
                this.V = false;
                G();
                return;
            }
            if (F == 2) {
                if (this.y == null || this.z != null) {
                    return;
                }
                this.j.b("retrying capture session after standby camera closed");
                q();
                return;
            }
            if (F == 3) {
                this.j.b("continuing pending switch after DUAL_ACTIVE fallback");
                p();
            } else if (F == 4) {
                a();
            }
        }
    }

    public final void G() {
        if (this.U && this.u0 == null && this.y == null) {
            if (rr.b(this.a, "android.permission.CAMERA") != 0) {
                M(new SecurityException("Camera permission is not granted"));
                return;
            }
            if (rr.b(this.a, "android.permission.RECORD_AUDIO") != 0) {
                M(new SecurityException("Audio recording permission is not granted"));
                return;
            }
            try {
                this.A0 = SystemClock.elapsedRealtimeNanos();
                Q(this.E);
                long x = x(this.A0);
                if (this.y == null && this.w == null) {
                    J();
                }
                SurfaceTexture surfaceTexture = this.c.getSurfaceTexture();
                if (surfaceTexture != null) {
                    ur5 ur5Var = this.c;
                    int max = Math.max(1, Math.min(720, Math.min(ur5Var.getWidth(), ur5Var.getHeight())));
                    surfaceTexture.setDefaultBufferSize(max, max);
                    if (this.s == null) {
                        this.s = new Surface(surfaceTexture);
                    }
                    boolean z = false;
                    if (this.w == null) {
                        t();
                    } else {
                        hq9 hq9Var = this.v;
                        if (hq9Var != null) {
                            hq9Var.n(this.q, this.r, C(this.p));
                            Surface surface = null;
                            if (!this.k0 && this.n0) {
                                this.n0 = false;
                                hq9 hq9Var2 = this.v;
                                Handler handler = hq9Var2.u;
                                if (hq9Var2.r0 && handler != null) {
                                    handler.post(new zs6((Object) hq9Var2, z, (Object) surface, (byte) 19));
                                }
                            }
                            hq9 hq9Var3 = this.v;
                            Surface surface2 = hq9Var3.w;
                            if (surface2 == null) {
                                throw new IllegalStateException("GL processor is not started");
                            }
                            this.t = surface2;
                            if (this.k0 && (!hq9Var3.f || (surface = hq9Var3.y) == null)) {
                                throw new IllegalStateException("Secondary GL camera surface is unavailable");
                            }
                            this.u = surface;
                        }
                    }
                    I();
                    this.D0 = SystemClock.elapsedRealtimeNanos();
                    this.j.b("camera open requested: id=" + this.o + ", recording=" + this.q + ", crop=" + this.r + ", selectionElapsedMs=" + x + ", dualActive=" + this.k0);
                    H(this.o, false);
                }
            } catch (Exception e) {
                M(e);
            }
        }
    }

    public final void H(String str, boolean z) {
        xp9 xp9Var = new xp9(this, z ? this.o1 : this.n1, z);
        if (z) {
            this.v0 = xp9Var;
        } else {
            this.u0 = xp9Var;
        }
        try {
            this.b.openCamera(str, xp9Var, this.n);
        } catch (CameraAccessException | RuntimeException e) {
            xp9Var.c();
            if (z) {
                if (this.v0 == xp9Var) {
                    this.v0 = null;
                }
            } else if (this.u0 == xp9Var) {
                this.u0 = null;
            }
            throw e;
        }
    }

    public final void I() {
        if (this.k0 && !this.j0 && this.v0 == null && this.o0 == null) {
            mr9 mr9Var = this.G;
            mr9 mr9Var2 = mr9.a;
            wp9 wp9Var = (mr9Var == mr9Var2 ? mr9.b : mr9Var2) == mr9Var2 ? this.g0 : this.h0;
            if (wp9Var != null) {
                try {
                    String str = wp9Var.a;
                    this.p0 = wp9Var;
                    this.y0 = SystemClock.elapsedRealtimeNanos();
                    this.j.b("warm camera open requested: id=" + str + ", facing=" + wp9Var.b);
                    H(str, true);
                } catch (Exception e) {
                    v("standby open request failed", e, 1);
                }
            }
        }
    }

    public final void J() {
        if (this.j0) {
            return;
        }
        if (this.i0) {
            this.k0 = true;
            return;
        }
        int i = Build.VERSION.SDK_INT;
        cq9 cq9Var = this.j;
        if (i < 30) {
            this.j0 = true;
            cq9Var.b("camera dual-active capability: supported=false, reason=API<30");
            return;
        }
        wp9 g = g();
        or9 or9Var = g.g;
        String str = g.a;
        mr9 mr9Var = g.b;
        mr9 mr9Var2 = mr9.a;
        if (mr9Var == mr9Var2) {
            mr9Var2 = mr9.b;
        }
        try {
            try {
                Q(mr9Var2);
                wp9 g2 = g();
                or9 or9Var2 = g2.g;
                String str2 = g2.a;
                boolean D = D(str, str2);
                this.i0 = D;
                if (D && or9Var != or9Var2) {
                    this.i0 = false;
                    cq9Var.b("camera dual-active capability rejected: incompatible frame rate, first=" + g.d + "/" + g.e + ", second=" + g2.d + "/" + g2.e + ", firstFps=" + ((int) or9Var.a) + ", secondFps=" + ((int) or9Var2.a));
                }
                boolean z = this.i0;
                if (!z) {
                    this.j0 = true;
                }
                this.k0 = z;
                StringBuilder sb = new StringBuilder("camera dual-active capability: supported=");
                sb.append(this.i0);
                sb.append(", pair=");
                sb.append(str);
                sb.append("+");
                sb.append(str2);
                sb.append(this.i0 ? "" : ", reason=pair not advertised");
                cq9Var.b(sb.toString());
            } catch (Exception e) {
                this.j0 = true;
                cq9Var.b("camera dual-active capability unavailable: " + e);
            }
        } finally {
            b(g);
        }
    }

    public final void K() {
        this.t0 = true;
        this.U = false;
        this.c.setSurfaceTextureListener(null);
        this.c.removeOnLayoutChangeListener(this.j1);
        Handler handler = this.n;
        HandlerThread handlerThread = this.m;
        this.n = null;
        this.m = null;
        if (handler == null || handlerThread == null) {
            return;
        }
        handler.post(new ep9(this, handlerThread, (byte) 5));
    }

    public final void L(IllegalStateException illegalStateException) {
        boolean z;
        bq9 bq9Var = this.w;
        if (bq9Var != null) {
            synchronized (bq9Var) {
                z = bq9Var.E;
            }
            if (z) {
                this.j.a("camera lost while recording", illegalStateException);
                us8 us8Var = this.k;
                ((tr9) us8Var.b).i.post(new jr9(us8Var, illegalStateException, (byte) 1));
                return;
            }
        }
        M(illegalStateException);
    }

    public final void M(Exception exc) {
        this.j.a("camera error", exc);
        us8 us8Var = this.k;
        ((tr9) us8Var.b).i.post(new jr9(us8Var, exc, (byte) 0));
    }

    public final void N() {
        this.V0 = 0L;
        this.W0 = 0L;
        this.X0 = 0L;
        this.Y0 = 0L;
        this.Z0 = 0L;
        this.a1 = 0L;
        this.b1 = 0.0d;
        this.c1 = 0L;
        this.d1 = 0L;
        this.e1 = 0L;
        this.f1 = 0L;
        this.g1 = 0L;
        this.h1 = 0L;
        this.i1 = 0L;
    }

    public final void O() {
        this.G0 = 0L;
        this.H0 = 0L;
        this.I0 = 0L;
        this.J0 = 0L;
        this.K0 = 0L;
        this.L0 = 0L;
        this.M0 = 0.0d;
        this.N0 = 0L;
        this.O0 = 0L;
        this.P0 = 0L;
        this.Q0 = 0L;
        this.R0 = 0L;
        this.S0 = 0L;
        this.T0 = 0L;
        this.U0 = 0L;
    }

    public final zm3 P(String str, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap, Size[] sizeArr, kp kpVar) {
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        cq9 cq9Var = this.j;
        or9 or9Var = this.h;
        or9 or9Var2 = or9.b;
        if (or9Var == or9Var2 || this.e0) {
            Range A = A(rangeArr, 30);
            StringBuilder p = km8.p("fps selection: id=", str, ", requested=");
            p.append((int) or9Var.a);
            p.append(", mode=REGULAR, range=");
            p.append(A);
            p.append(this.e0 ? ", reason=session-wide fallback" : "");
            cq9Var.b(p.toString());
            return new zm3((Object) or9Var2, (Object) A, (Object) kpVar, (byte) 29);
        }
        byte b = or9Var.a;
        Range A2 = A(rangeArr, b);
        if (A2 != null) {
            ArrayList arrayList = new ArrayList(sizeArr.length);
            int length = sizeArr.length;
            int i = 0;
            while (i < length) {
                int i2 = i;
                Size size = sizeArr[i2];
                int i3 = length;
                long outputMinFrameDuration = streamConfigurationMap.getOutputMinFrameDuration(SurfaceTexture.class, size);
                if (outputMinFrameDuration <= 0 || outputMinFrameDuration <= 1000000000 / b) {
                    arrayList.add(size);
                }
                i = i2 + 1;
                length = i3;
            }
            Size[] sizeArr2 = (Size[]) arrayList.toArray(new Size[0]);
            try {
                kp h = h(sizeArr2, R(cameraCharacteristics), this.d, this.g);
                cq9Var.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", mode=REGULAR, range=" + A2 + ", compatibleSizes=" + Arrays.toString(sizeArr2));
                return new zm3((Object) or9.c, (Object) A2, (Object) h, (byte) 29);
            } catch (RuntimeException unused) {
                cq9Var.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: no compatible output pair, compatibleSizes=" + Arrays.toString(sizeArr2));
            }
        } else {
            cq9Var.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: advertisedRanges=" + Arrays.toString(rangeArr));
        }
        Range A3 = A(rangeArr, 30);
        cq9Var.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", fallback=30, range=" + A3);
        return new zm3((Object) or9Var2, (Object) A3, (Object) kpVar, (byte) 29);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(28:44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|(2:(1:91)(1:69)|(7:71|72|73|(4:(1:(1:85)(1:83))|86|87|39)|37|38|39))|92|72|73|(1:75)|(0)|86|87|39) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01e6, code lost:
    
        if ((r31 == r8 && r13.equals(r4.get(r15)) && !r13.equals(((android.hardware.camera2.CameraCharacteristics) r14.c).get(r15))) != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ec, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(mr9 mr9Var) {
        float floatValue;
        String str;
        wp9 g;
        CameraCharacteristics.Key key;
        int i;
        mr9 mr9Var2;
        int i2;
        int i3;
        String[] strArr;
        String str2;
        jm2 jm2Var;
        jm2 jm2Var2;
        String str3;
        jm2 jm2Var3;
        zm3 P;
        jm2 jm2Var4;
        cq9 cq9Var;
        StringBuilder sb;
        Boolean bool;
        CameraCharacteristics.Key key2;
        or9 or9Var;
        mr9 mr9Var3 = mr9.b;
        mr9 mr9Var4 = mr9.a;
        wp9 wp9Var = mr9Var == mr9Var4 ? this.g0 : this.h0;
        String str4 = ", facing=";
        if (wp9Var != null) {
            b(wp9Var);
            this.j.b("camera outputs restored from cache: id=" + wp9Var.a + ", facing=" + mr9Var + ", recording=" + wp9Var.d + ", fps=" + ((int) wp9Var.g.a));
            return;
        }
        if (!this.d0) {
            this.d0 = true;
            if (this.h == or9.c) {
                boolean X = X(mr9Var4);
                boolean X2 = X(mr9Var3);
                this.e0 = (X && X2) ? false : true;
                cq9 cq9Var2 = this.j;
                StringBuilder sb2 = new StringBuilder("60 fps session capability: front=");
                sb2.append(X);
                sb2.append(", back=");
                sb2.append(X2);
                sb2.append(", selected=");
                sb2.append(this.e0 ? 30 : 60);
                cq9Var2.b(sb2.toString());
            }
        }
        int i4 = mr9Var == mr9Var4 ? 0 : 1;
        String[] cameraIdList = this.b.getCameraIdList();
        int length = cameraIdList.length;
        jm2 jm2Var5 = null;
        jm2 jm2Var6 = null;
        int i5 = 0;
        while (i5 < length) {
            String[] strArr2 = cameraIdList;
            String str5 = strArr2[i5];
            int i6 = length;
            CameraCharacteristics cameraCharacteristics = this.b.getCameraCharacteristics(str5);
            jm2 jm2Var7 = jm2Var5;
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num == null || num.intValue() != i4) {
                i = i4;
                mr9Var2 = mr9Var4;
                i2 = i5;
            } else {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                i2 = i5;
                if (streamConfigurationMap == null) {
                    this.j.b("camera candidate rejected: id=" + str5 + ", reason=no stream map");
                    i = i4;
                    mr9Var2 = mr9Var4;
                } else {
                    int i7 = i4;
                    String str6 = str5;
                    Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
                    if (outputSizes == null || outputSizes.length == 0) {
                        mr9Var2 = mr9Var4;
                        strArr = strArr2;
                        i3 = i6;
                        jm2Var = jm2Var7;
                        i = i7;
                        jm2Var2 = jm2Var6;
                        str2 = str4;
                        this.j.b("camera candidate rejected: id=" + str6 + ", reason=no SurfaceTexture outputs");
                        jm2Var6 = jm2Var2;
                        jm2Var5 = jm2Var;
                        i5 = i2 + 1;
                        str4 = str2;
                        mr9Var4 = mr9Var2;
                        i4 = i;
                        cameraIdList = strArr;
                        length = i3;
                    } else {
                        try {
                            try {
                                kp h = h(outputSizes, R(cameraCharacteristics), this.d, this.g);
                                mr9Var2 = mr9Var4;
                                strArr = strArr2;
                                i3 = i6;
                                jm2Var = jm2Var7;
                                i = i7;
                                jm2Var3 = jm2Var6;
                                str6 = str6;
                                try {
                                    P = P(str6, cameraCharacteristics, streamConfigurationMap, outputSizes, h);
                                    try {
                                        jm2Var4 = new jm2(str6, cameraCharacteristics, outputSizes, h, P, (byte) 11);
                                        cq9Var = this.j;
                                        sb = new StringBuilder();
                                        str3 = "camera candidate rejected: id=";
                                        try {
                                            sb.append("camera candidate accepted: id=");
                                            sb.append(str6);
                                            sb.append(str4);
                                            sb.append(mr9Var);
                                            sb.append(", flashAvailable=");
                                            bool = Boolean.TRUE;
                                            key2 = CameraCharacteristics.FLASH_INFO_AVAILABLE;
                                            str2 = str4;
                                        } catch (RuntimeException e) {
                                            e = e;
                                            str2 = str4;
                                        }
                                    } catch (RuntimeException e2) {
                                        e = e2;
                                        str2 = str4;
                                        str6 = str6;
                                        str3 = "camera candidate rejected: id=";
                                        jm2Var6 = jm2Var3;
                                        this.j.b(str3 + str6 + ", reason=" + e);
                                        jm2Var5 = jm2Var;
                                        i5 = i2 + 1;
                                        str4 = str2;
                                        mr9Var4 = mr9Var2;
                                        i4 = i;
                                        cameraIdList = strArr;
                                        length = i3;
                                    }
                                    try {
                                        sb.append(bool.equals(cameraCharacteristics.get(key2)));
                                        sb.append(", fps=");
                                        sb.append((int) ((or9) P.b).a);
                                        sb.append(", recording=");
                                        sb.append((Size) ((kp) P.d).c);
                                        sb.append(", crop=");
                                        sb.append(((kp) P.d).b);
                                        cq9Var.b(sb.toString());
                                    } catch (RuntimeException e3) {
                                        e = e3;
                                        jm2Var6 = jm2Var3;
                                        this.j.b(str3 + str6 + ", reason=" + e);
                                        jm2Var5 = jm2Var;
                                        i5 = i2 + 1;
                                        str4 = str2;
                                        mr9Var4 = mr9Var2;
                                        i4 = i;
                                        cameraIdList = strArr;
                                        length = i3;
                                    }
                                } catch (RuntimeException e4) {
                                    e = e4;
                                    str2 = str4;
                                }
                            } catch (RuntimeException e5) {
                                e = e5;
                                mr9Var2 = mr9Var4;
                                strArr = strArr2;
                                i3 = i6;
                                jm2Var = jm2Var7;
                                i = i7;
                                str6 = str6;
                                str2 = str4;
                                str3 = "camera candidate rejected: id=";
                                this.j.b(str3 + str6 + ", reason=" + e);
                                jm2Var5 = jm2Var;
                                i5 = i2 + 1;
                                str4 = str2;
                                mr9Var4 = mr9Var2;
                                i4 = i;
                                cameraIdList = strArr;
                                length = i3;
                            }
                        } catch (RuntimeException e6) {
                            e = e6;
                            mr9Var2 = mr9Var4;
                            strArr = strArr2;
                            i3 = i6;
                            jm2Var = jm2Var7;
                            i = i7;
                        }
                        if (jm2Var3 != null) {
                            if (!(mr9Var == mr9Var3 && bool.equals(cameraCharacteristics.get(key2)) && !bool.equals(((CameraCharacteristics) jm2Var3.c).get(key2)))) {
                                jm2Var6 = jm2Var3;
                                or9Var = this.h;
                                if (or9Var != or9.b || ((or9) P.b) == or9Var) {
                                    if (jm2Var != null) {
                                    }
                                    jm2Var5 = jm2Var4;
                                    i5 = i2 + 1;
                                    str4 = str2;
                                    mr9Var4 = mr9Var2;
                                    i4 = i;
                                    cameraIdList = strArr;
                                    length = i3;
                                }
                                jm2Var5 = jm2Var;
                                i5 = i2 + 1;
                                str4 = str2;
                                mr9Var4 = mr9Var2;
                                i4 = i;
                                cameraIdList = strArr;
                                length = i3;
                            }
                        }
                        jm2Var6 = jm2Var4;
                        or9Var = this.h;
                        if (or9Var != or9.b) {
                        }
                        if (jm2Var != null) {
                        }
                        jm2Var5 = jm2Var4;
                        i5 = i2 + 1;
                        str4 = str2;
                        mr9Var4 = mr9Var2;
                        i4 = i;
                        cameraIdList = strArr;
                        length = i3;
                    }
                }
            }
            strArr = strArr2;
            i3 = i6;
            jm2Var = jm2Var7;
            jm2Var2 = jm2Var6;
            str2 = str4;
            jm2Var6 = jm2Var2;
            jm2Var5 = jm2Var;
            i5 = i2 + 1;
            str4 = str2;
            mr9Var4 = mr9Var2;
            i4 = i;
            cameraIdList = strArr;
            length = i3;
        }
        mr9 mr9Var5 = mr9Var4;
        String str7 = str4;
        jm2 jm2Var8 = jm2Var6;
        if (jm2Var5 == null) {
            jm2Var5 = jm2Var8;
        }
        if (jm2Var5 == null) {
            wtb.i("Requested camera is not available");
            return;
        }
        String str8 = (String) jm2Var5.b;
        CameraCharacteristics cameraCharacteristics2 = (CameraCharacteristics) jm2Var5.c;
        Size[] sizeArr = (Size[]) jm2Var5.d;
        kp kpVar = (kp) jm2Var5.e;
        zm3 zm3Var = (zm3) jm2Var5.f;
        kp kpVar2 = (kp) zm3Var.d;
        this.o = str8;
        this.G = mr9Var;
        this.p = cameraCharacteristics2;
        this.I = (or9) zm3Var.b;
        this.J = (Range) zm3Var.c;
        this.c0 = false;
        this.K = kpVar;
        N();
        this.q = (Size) kpVar2.c;
        this.r = kpVar2.b;
        this.H = (nr9) kpVar2.d;
        if (Build.VERSION.SDK_INT >= 30) {
            key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
            Range range = (Range) cameraCharacteristics2.get(key);
            if (range != null) {
                floatValue = ((Float) range.getUpper()).floatValue();
            }
            floatValue = 1.0f;
        } else {
            Float f = (Float) cameraCharacteristics2.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
            if (f != null) {
                floatValue = f.floatValue();
            }
            floatValue = 1.0f;
        }
        this.N = Math.max(1.0f, Math.min(4.0f, floatValue));
        Size size = this.q;
        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) cameraCharacteristics2.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        long j = -1;
        if (streamConfigurationMap2 != null) {
            try {
                j = streamConfigurationMap2.getOutputMinFrameDuration(SurfaceTexture.class, size);
            } catch (RuntimeException unused) {
            }
        }
        cq9 cq9Var3 = this.j;
        StringBuilder sb3 = new StringBuilder("camera outputs selected: output=");
        sb3.append((int) this.e);
        sb3.append("x");
        sb3.append((int) this.e);
        sb3.append(", displayRotation=");
        sb3.append(w());
        sb3.append(", cameraMode=");
        sb3.append(this.H);
        if (this.H != this.g) {
            str = " (fallback from " + this.g + ")";
        } else {
            str = "";
        }
        sb3.append(str);
        sb3.append(", crop=");
        sb3.append(this.r);
        sb3.append(", recording=");
        sb3.append(this.q);
        sb3.append(", sensorAspect=");
        sb3.append(R(cameraCharacteristics2));
        sb3.append(", recordingMinFrameDurationNs=");
        sb3.append(j);
        sb3.append(", fps=");
        sb3.append((int) this.I.a);
        sb3.append(", fpsRange=");
        sb3.append(this.J);
        sb3.append(", timestampSource=");
        sb3.append(C(this.p) ? "REALTIME" : "UNKNOWN");
        sb3.append(this.I != this.h ? ck9.l(new StringBuilder(" (fallback from "), this.h.a, ")") : "");
        cq9Var3.b(sb3.toString());
        if (mr9Var == mr9Var5) {
            if (!this.a0) {
                this.a0 = true;
                Integer num2 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                Integer num3 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_ORIENTATION);
                Range[] rangeArr = (Range[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                int[] iArr = (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
                Boolean bool2 = (Boolean) cameraCharacteristics2.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                Rect rect = (Rect) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
                cq9 cq9Var4 = this.j;
                StringBuilder sb4 = new StringBuilder("camera capabilities: id=");
                sb4.append(str8);
                sb4.append(str7);
                sb4.append(mr9Var);
                sb4.append(", hardwareLevel=");
                sb4.append(num2 != null ? "unknown" : num2.intValue() == 2 ? "LEGACY" : num2.intValue() == 0 ? "LIMITED" : num2.intValue() == 1 ? "FULL" : num2.intValue() == 3 ? "LEVEL_3" : (Build.VERSION.SDK_INT < 28 || num2.intValue() != 4) ? String.valueOf(num2) : "EXTERNAL");
                sb4.append(", sensorOrientation=");
                sb4.append(num3);
                sb4.append(", activeArray=");
                sb4.append(rect);
                sb4.append(", flashAvailable=");
                sb4.append(bool2);
                sb4.append(", aeModes=");
                sb4.append(Arrays.toString(iArr));
                sb4.append(", fpsRanges=");
                sb4.append(Arrays.toString(rangeArr));
                sb4.append(", outputSizes=");
                sb4.append(Arrays.toString(sizeArr));
                cq9Var4.b(sb4.toString());
            }
            g = g();
            if (g.b != mr9Var5) {
                this.g0 = g;
                return;
            } else {
                this.h0 = g;
                return;
            }
        }
        if (!this.b0) {
            this.b0 = true;
            Integer num22 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            Integer num32 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_ORIENTATION);
            Range[] rangeArr2 = (Range[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            int[] iArr2 = (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
            Boolean bool22 = (Boolean) cameraCharacteristics2.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
            Rect rect2 = (Rect) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            cq9 cq9Var42 = this.j;
            StringBuilder sb42 = new StringBuilder("camera capabilities: id=");
            sb42.append(str8);
            sb42.append(str7);
            sb42.append(mr9Var);
            sb42.append(", hardwareLevel=");
            sb42.append(num22 != null ? "unknown" : num22.intValue() == 2 ? "LEGACY" : num22.intValue() == 0 ? "LIMITED" : num22.intValue() == 1 ? "FULL" : num22.intValue() == 3 ? "LEVEL_3" : (Build.VERSION.SDK_INT < 28 || num22.intValue() != 4) ? String.valueOf(num22) : "EXTERNAL");
            sb42.append(", sensorOrientation=");
            sb42.append(num32);
            sb42.append(", activeArray=");
            sb42.append(rect2);
            sb42.append(", flashAvailable=");
            sb42.append(bool22);
            sb42.append(", aeModes=");
            sb42.append(Arrays.toString(iArr2));
            sb42.append(", fpsRanges=");
            sb42.append(Arrays.toString(rangeArr2));
            sb42.append(", outputSizes=");
            sb42.append(Arrays.toString(sizeArr));
            cq9Var42.b(sb42.toString());
        }
        g = g();
        if (g.b != mr9Var5) {
        }
    }

    public final void S(boolean z) {
        Handler handler = this.n;
        if (!this.U || handler == null) {
            return;
        }
        handler.post(new q58((byte) 7, (Object) this, z));
    }

    public final boolean T(float f) {
        this.M = Math.max(0.0f, Math.min(1.0f, f));
        Handler handler = this.n;
        if (!this.U || handler == null) {
            return false;
        }
        handler.removeCallbacks(this.l1);
        handler.post(this.l1);
        return true;
    }

    public final void V(lq9 lq9Var, long j, mr9 mr9Var) {
        if (this.t0) {
            this.j.b("camera segment start ignored: controller released");
            return;
        }
        if (this.m == null) {
            HandlerThread handlerThread = new HandlerThread("RoundVideoCamera2");
            this.m = handlerThread;
            handlerThread.start();
            this.n = new Handler(this.m.getLooper());
        }
        this.D = lq9Var;
        this.L = j;
        this.E = mr9Var;
        byte b = 1;
        this.U = true;
        this.Y = false;
        this.c0 = false;
        this.x = null;
        this.Z = true;
        this.C0 = SystemClock.elapsedRealtimeNanos();
        O();
        N();
        this.j.b("camera segment start: facing=" + mr9Var + ", timelineOffsetUs=" + j + ", textureAvailable=" + this.c.isAvailable());
        this.c.setSurfaceTextureListener(this.m1);
        Handler handler = this.n;
        if (this.U && handler != null && this.c.isAvailable()) {
            handler.post(new op9(this, b));
        }
    }

    public final boolean W() {
        Handler handler = this.n;
        byte b = 0;
        if (!this.U || this.Y || handler == null) {
            return false;
        }
        this.Y = true;
        this.Z = false;
        this.j.b("camera segment stop requested");
        handler.post(new op9(this, b));
        return true;
    }

    public final boolean X(mr9 mr9Var) {
        yp9 yp9Var;
        StreamConfigurationMap streamConfigurationMap;
        Size[] outputSizes;
        int i = mr9Var == mr9.a ? 0 : 1;
        CameraManager cameraManager = this.b;
        String[] cameraIdList = cameraManager.getCameraIdList();
        int length = cameraIdList.length;
        int i2 = 0;
        while (i2 < length) {
            String str = cameraIdList[i2];
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num != null && num.intValue() == i && (streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null && (outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class)) != null && outputSizes.length != 0) {
                try {
                    yp9Var = this;
                    try {
                    } catch (RuntimeException unused) {
                        continue;
                    }
                } catch (RuntimeException unused2) {
                }
                if (((or9) yp9Var.P(str, cameraCharacteristics, streamConfigurationMap, outputSizes, h(outputSizes, R(cameraCharacteristics), this.d, this.g)).b) == or9.c) {
                    return true;
                }
                i2++;
                this = yp9Var;
            }
            yp9Var = this;
            i2++;
            this = yp9Var;
        }
        return false;
    }

    public final void Y(mr9 mr9Var) {
        if (!this.U || this.V || mr9Var == this.F) {
            return;
        }
        this.V = true;
        this.W = true;
        this.O = false;
        this.P = false;
        this.M = 0.0f;
        us8 us8Var = this.k;
        ((tr9) us8Var.b).i.post(new ep9(us8Var, mr9Var, (byte) 8));
        this.F0 = SystemClock.elapsedRealtimeNanos();
        this.j.b("camera device switch started: from=" + this.F + ", to=" + mr9Var);
        if (Z(mr9Var)) {
            return;
        }
        if (this.k0) {
            this.q0 = mr9Var;
            this.j.b("camera switch path: waiting for DUAL_ACTIVE standby session");
            return;
        }
        hq9 hq9Var = this.v;
        if (hq9Var != null) {
            mr9 mr9Var2 = this.F;
            Handler handler = hq9Var.u;
            if (hq9Var.r0 && handler != null) {
                handler.post(new rr8((Object) hq9Var, (Object) mr9Var2, (Object) mr9Var, (Object) handler, (byte) 12));
            }
        }
        p();
    }

    public final boolean Z(mr9 mr9Var) {
        CameraDevice cameraDevice;
        CameraDevice cameraDevice2;
        CameraCaptureSession cameraCaptureSession;
        CameraCaptureSession cameraCaptureSession2;
        wp9 wp9Var;
        yp9 yp9Var;
        Exception exc;
        CaptureRequest.Builder u;
        if (!this.k0 || !this.l0 || !this.m0 || (cameraDevice = this.y) == null || (cameraDevice2 = this.o0) == null || (cameraCaptureSession = this.z) == null || (cameraCaptureSession2 = this.A) == null || (wp9Var = this.p0) == null || wp9Var.b != mr9Var || this.v == null) {
            return false;
        }
        this.y = cameraDevice2;
        this.o0 = cameraDevice;
        this.z = cameraCaptureSession2;
        this.A = cameraCaptureSession;
        CaptureRequest.Builder builder = this.B;
        this.B = this.C;
        this.C = builder;
        Surface surface = this.t;
        this.t = this.u;
        this.u = surface;
        this.p0 = this.F == mr9.a ? this.g0 : this.h0;
        b(wp9Var);
        this.F = mr9Var;
        boolean z = true;
        try {
            try {
                u = u(this.y, this.t, wp9Var, true, false);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                e = e;
                yp9Var = this;
            }
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            yp9Var = this;
        }
        try {
            this.B = u;
            this.z.setRepeatingRequest(u.build(), this.r1, this.n);
            wp9 wp9Var2 = this.p0;
            if (wp9Var2 != null) {
                try {
                    CaptureRequest.Builder u2 = u(this.o0, this.u, wp9Var2, false, false);
                    this.C = u2;
                    this.A.setRepeatingRequest(u2.build(), this.r1, this.n);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e3) {
                    exc = e3;
                    yp9Var = this;
                    yp9Var.y("role switch request failed", exc, false);
                    return true;
                }
            }
            boolean z2 = !this.n0;
            this.n0 = z2;
            long j = this.F0;
            hq9 hq9Var = this.v;
            pp9 pp9Var = new pp9(this, mr9Var, j, (byte) 0);
            Handler handler = hq9Var.u;
            if (hq9Var.r0 && handler != null) {
                handler.post(new zs6((Object) hq9Var, z2, (Object) pp9Var, (byte) 19));
            }
            this.l0 = true;
            this.m0 = true;
            this.W = false;
            this.V = false;
            this.X = false;
            N();
            this.j.b("camera switch path: DUAL_ACTIVE, activeId=" + this.y.getId() + ", standbyId=" + this.o0.getId() + ", input=" + (this.n0 ? 1 : 0) + ", elapsedMs=" + x(this.F0));
            this.c.post(new op9(this, (byte) 4));
            us8 us8Var = this.k;
            ((tr9) us8Var.b).i.post(new zs6((Object) us8Var, (Object) new vp9(this.F, this.H, this.I, this.q, this.N, E()), z, (byte) 20));
            return true;
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e4) {
            e = e4;
            yp9Var = this;
            exc = e;
            yp9Var.y("role switch request failed", exc, false);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        CameraDevice cameraDevice;
        CameraCaptureSession cameraCaptureSession = this.z;
        if (!this.U || cameraCaptureSession == null || (cameraDevice = this.y) == null) {
            return;
        }
        try {
            if (cameraDevice != null) {
                try {
                    if (this.t != null) {
                        CaptureRequest.Builder u = u(cameraDevice, this.t, g(), true, false);
                        this.B = u;
                        CameraCaptureSession cameraCaptureSession2 = this.z;
                        if (cameraCaptureSession2 != null) {
                            cameraCaptureSession2.setRepeatingRequest(u.build(), this.r1, this.n);
                            return;
                        }
                        return;
                    }
                } catch (CameraAccessException e) {
                    e = e;
                    Exception exc = e;
                    if (!this.k0) {
                        y("active repeating request failed", exc, false);
                        return;
                    } else if (this.I == or9.c) {
                        z("60 fps updated request rejected", exc);
                        return;
                    } else {
                        M(exc);
                        return;
                    }
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    Exception exc2 = e;
                    if (!this.k0) {
                    }
                } catch (IllegalStateException e3) {
                    e = e3;
                    IllegalStateException illegalStateException = e;
                    if (this.k0) {
                        y("active repeating request rejected", illegalStateException, false);
                        return;
                    }
                    if (!this.U || this.Y || cameraCaptureSession != this.z) {
                        this.j.b("stale repeating request rejection ignored: " + illegalStateException.getMessage());
                        return;
                    }
                    this.j.b("repeating request rejected by closed camera; reopening device: " + illegalStateException.getMessage());
                    k();
                    CameraDevice cameraDevice2 = this.y;
                    this.y = null;
                    if (cameraDevice2 == null) {
                        G();
                        return;
                    } else {
                        this.z0 = SystemClock.elapsedRealtimeNanos();
                        l(cameraDevice2, 2);
                        return;
                    }
                }
            }
            throw new IllegalStateException("Camera request surfaces are unavailable");
        } catch (CameraAccessException e4) {
            e = e4;
        } catch (IllegalArgumentException e5) {
            e = e5;
        } catch (IllegalStateException e6) {
            e = e6;
        }
    }

    public final void a0() {
        if (this.Z) {
            this.c.setTransform(new Matrix());
            if (w() != this.B0) {
                op9 op9Var = new op9(this, (byte) 3);
                Handler handler = this.n;
                if (handler != null) {
                    handler.post(op9Var);
                }
            }
        }
    }

    public final void b(wp9 wp9Var) {
        this.o = wp9Var.a;
        this.G = wp9Var.b;
        this.p = wp9Var.c;
        this.q = wp9Var.d;
        this.r = wp9Var.e;
        this.H = wp9Var.f;
        this.I = wp9Var.g;
        this.J = wp9Var.h;
        this.K = wp9Var.i;
        this.N = wp9Var.j;
        this.c0 = false;
        N();
    }

    public final void f() {
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.k1);
        }
        this.x = null;
    }

    public final wp9 g() {
        return new wp9(this.o, this.G, this.p, this.q, this.r, this.H, this.I, this.J, this.K, this.N);
    }

    public final void j() {
        f();
        this.V = false;
        this.s1 = 1;
        this.u0 = null;
        this.v0 = null;
        this.Z = false;
        this.W = false;
        this.X = false;
        this.B = null;
        this.P = false;
        this.q0 = null;
        k();
        m();
        this.y = null;
        this.o0 = null;
        this.p0 = null;
        if (!this.r0.isEmpty()) {
            this.z0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("closing camera devices: count=" + this.r0.size());
            ArrayList arrayList = new ArrayList(this.r0);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l((CameraDevice) obj, 1);
            }
        }
        hq9 hq9Var = this.v;
        if (hq9Var != null) {
            hq9Var.l();
            this.v = null;
        }
        Surface surface = this.s;
        if (surface != null) {
            surface.release();
            this.s = null;
        }
        this.t = null;
        this.u = null;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.n0 = false;
    }

    public final void k() {
        CameraCaptureSession cameraCaptureSession = this.z;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.z = null;
        }
        this.B = null;
    }

    public final void l(CameraDevice cameraDevice, int i) {
        ArrayList arrayList = this.s0;
        if (!arrayList.contains(cameraDevice)) {
            arrayList.add(cameraDevice);
        }
        if (i != 1) {
            this.s1 = i;
        }
        cameraDevice.close();
    }

    public final void m() {
        CameraCaptureSession cameraCaptureSession = this.A;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.A = null;
        }
        this.C = null;
        this.m0 = false;
    }

    public final void n() {
        mr9 mr9Var = this.q0;
        if (mr9Var != null && this.k0 && this.l0 && this.m0) {
            this.q0 = null;
            if (Z(mr9Var)) {
                return;
            }
            this.V = false;
            Y(mr9Var);
        }
    }

    public final void p() {
        this.q0 = null;
        this.j.b("camera switch path: sequential".concat(this.i0 ? ", reason=standby session not ready" : ", reason=concurrent pair unavailable"));
        k();
        CameraDevice cameraDevice = this.y;
        if (cameraDevice != null) {
            this.y = null;
            this.z0 = SystemClock.elapsedRealtimeNanos();
            l(cameraDevice, 2);
        } else {
            if (this.u0 != null) {
                return;
            }
            this.V = false;
            G();
        }
    }

    public final void q() {
        CameraDevice cameraDevice = this.y;
        if (cameraDevice == null || this.s == null || this.t == null) {
            return;
        }
        try {
            this.E0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("capture session requested: recording=" + this.q + ", fpsRange=" + this.J);
            cameraDevice.createCaptureSession(Arrays.asList(this.t), this.q1, this.n);
        } catch (CameraAccessException | IllegalArgumentException e) {
            if (this.I == or9.c) {
                z("60 fps session creation rejected", e);
            } else {
                M(e);
            }
        }
    }

    public final void r() {
        CameraDevice cameraDevice = this.y;
        CameraDevice cameraDevice2 = this.o0;
        if (!this.k0 || cameraDevice == null || cameraDevice2 == null || this.t == null || this.u == null || this.z != null || this.A != null) {
            return;
        }
        this.l0 = false;
        this.m0 = false;
        try {
            this.E0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("dual capture sessions requested: activeId=" + cameraDevice.getId() + ", standbyId=" + cameraDevice2.getId() + ", input=" + this.q + ", fpsRange=" + this.J);
            cameraDevice.createCaptureSession(Arrays.asList(this.t), this.q1, this.n);
            cameraDevice2.createCaptureSession(Arrays.asList(this.u), this.p1, this.n);
        } catch (CameraAccessException | IllegalArgumentException e) {
            y("session request failed", e, false);
        }
    }

    public final void s() {
        Surface surface;
        Surface surface2;
        lq9 lq9Var = this.D;
        long j = this.L;
        short s = this.e;
        int i = this.f;
        byte b = this.f0;
        if (b <= 0) {
            b = this.I.a;
        }
        cq9 cq9Var = this.j;
        us8 us8Var = this.k;
        Objects.requireNonNull(us8Var);
        qp9 qp9Var = new qp9(us8Var, (byte) 0);
        us8 us8Var2 = this.k;
        Objects.requireNonNull(us8Var2);
        bq9 bq9Var = new bq9(lq9Var, j, s, i, b, cq9Var, qp9Var, new qp9(us8Var2, (byte) 1));
        this.w = bq9Var;
        synchronized (bq9Var) {
            if (bq9Var.D) {
                surface = bq9Var.q;
            } else {
                bq9Var.q();
                long nanoTime = System.nanoTime();
                try {
                    bq9Var.b();
                    bq9Var.a();
                    bq9Var.n.start();
                    bq9Var.D = true;
                    bq9Var.f.b("codecs prepared: video=" + bq9Var.n.getName() + ", audio=" + bq9Var.o.getName() + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
                    surface = bq9Var.q;
                } catch (IOException | RuntimeException e) {
                    bq9Var.n();
                    throw e;
                }
            }
        }
        Surface surface3 = surface;
        Size size = this.q;
        Surface surface4 = this.s;
        boolean z = this.k0;
        short s2 = this.e;
        int i2 = this.r;
        boolean C = C(this.p);
        boolean z2 = this.i;
        cq9 cq9Var2 = this.j;
        bq9 bq9Var2 = this.w;
        us8 us8Var3 = this.k;
        Objects.requireNonNull(us8Var3);
        hq9 hq9Var = new hq9(size, surface3, surface4, z, s2, i2, C, z2, cq9Var2, bq9Var2, new qp9(us8Var3, (byte) 2));
        this.v = hq9Var;
        hq9Var.u0 = new op9(this, (byte) 5);
        int w = w();
        this.B0 = w;
        hq9 hq9Var2 = this.v;
        hq9Var2.s0 = w;
        Handler handler = hq9Var2.u;
        if (hq9Var2.r0 && handler != null) {
            handler.post(new vf7((Object) hq9Var2, w, (byte) 16));
        }
        hq9 hq9Var3 = this.v;
        if (!hq9Var3.r0) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            HandlerThread handlerThread = new HandlerThread("RoundVideoGlProcessor");
            hq9Var3.t = handlerThread;
            handlerThread.start();
            hq9Var3.q0 = System.nanoTime();
            cq9 cq9Var3 = hq9Var3.i;
            StringBuilder sb = new StringBuilder("GL processor start requested: input=");
            sb.append(hq9Var3.a);
            sb.append(", crop=");
            sb.append(hq9Var3.j);
            sb.append(", output=");
            sb.append((int) hq9Var3.g);
            sb.append("x");
            sb.append((int) hq9Var3.g);
            sb.append(", filter=");
            sb.append(hq9Var3.j == hq9Var3.g ? "NEAREST" : "LINEAR");
            sb.append(", composition=");
            sb.append(hq9Var3.h);
            sb.append(", dualInput=");
            sb.append(hq9Var3.f);
            sb.append(", glPreview=");
            sb.append(hq9Var3.e != null);
            cq9Var3.b(sb.toString());
            Handler handler2 = new Handler(hq9Var3.t.getLooper());
            hq9Var3.u = handler2;
            handler2.post(new ep9(hq9Var3, countDownLatch, (byte) 6));
            try {
                countDownLatch.await();
                if (hq9Var3.x0 != null) {
                    RuntimeException runtimeException = hq9Var3.x0;
                    hq9Var3.x0 = null;
                    hq9Var3.l();
                    throw runtimeException;
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                hq9Var3.l();
                bv3.f("GL initialization was interrupted", e2);
                return;
            }
        }
        this.t = hq9Var3.w;
        if (!this.k0) {
            this.u = null;
            return;
        }
        mr9 mr9Var = this.G;
        mr9 mr9Var2 = mr9.a;
        wp9 wp9Var = (mr9Var == mr9Var2 ? mr9.b : mr9Var2) == mr9Var2 ? this.g0 : this.h0;
        if (wp9Var == null) {
            wtb.i("Secondary camera selection is unavailable");
            return;
        }
        hq9 hq9Var4 = this.v;
        Size size2 = wp9Var.d;
        int i3 = wp9Var.e;
        boolean C2 = C(wp9Var.c);
        Handler handler3 = hq9Var4.u;
        if (hq9Var4.r0 && hq9Var4.f && handler3 != null) {
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
            handler3.post(new fq9(hq9Var4, size2, i3, C2, runtimeExceptionArr, countDownLatch2, (byte) 0));
            try {
                countDownLatch2.await();
                RuntimeException runtimeException2 = runtimeExceptionArr[0];
                if (runtimeException2 != null) {
                    throw runtimeException2;
                }
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                bv3.f("Secondary input update was interrupted", e3);
                return;
            }
        }
        hq9 hq9Var5 = this.v;
        if (!hq9Var5.f || (surface2 = hq9Var5.y) == null) {
            wtb.i("Secondary GL camera surface is unavailable");
        } else {
            this.u = surface2;
        }
    }

    public final void t() {
        try {
            s();
        } catch (IOException | RuntimeException e) {
            if (!this.k0) {
                throw e;
            }
            this.j.b("camera dual-active fallback: reason=GL pipeline initialization failed, error=" + e);
            hq9 hq9Var = this.v;
            if (hq9Var != null) {
                hq9Var.l();
                this.v = null;
            }
            bq9 bq9Var = this.w;
            if (bq9Var != null) {
                bq9Var.u();
                this.w = null;
            }
            this.t = null;
            this.u = null;
            this.k0 = false;
            this.i0 = false;
            this.j0 = true;
            s();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CaptureRequest.Builder u(CameraDevice cameraDevice, Surface surface, wp9 wp9Var, boolean z, boolean z2) {
        CameraCharacteristics cameraCharacteristics;
        CameraCharacteristics.Key key;
        Range range;
        CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(3);
        createCaptureRequest.addTarget(surface);
        createCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
        createCaptureRequest.set(CaptureRequest.CONTROL_CAPTURE_INTENT, 3);
        CameraCharacteristics cameraCharacteristics2 = wp9Var.c;
        if (o(cameraCharacteristics2 == null ? null : (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES), 3)) {
            createCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 3);
        }
        Range range2 = wp9Var.h;
        if (range2 != null) {
            createCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range2);
            if (z2) {
                this.j.b("capture FPS range selected: " + wp9Var.h + ", cameraId=" + wp9Var.a + ", active=" + z);
            }
        }
        if (z) {
            float A = this.k0 ? 1.0f : me4.A(this.N, 1.0f, this.M, 1.0f);
            if (Build.VERSION.SDK_INT >= 30) {
                CameraCharacteristics cameraCharacteristics3 = this.p;
                if (cameraCharacteristics3 == null) {
                    range = null;
                } else {
                    key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
                    range = (Range) cameraCharacteristics3.get(key);
                }
                if (range != null) {
                    createCaptureRequest.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(Math.max(((Float) range.getLower()).floatValue(), Math.min(((Float) range.getUpper()).floatValue(), A))));
                    boolean z3 = !this.O && E();
                    cameraCharacteristics = this.p;
                    if (o(cameraCharacteristics != null ? (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES) : null, 1)) {
                        createCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
                    }
                    CaptureRequest.Key key2 = CaptureRequest.FLASH_MODE;
                    createCaptureRequest.set(key2, Integer.valueOf(z3 ? 2 : 0));
                    if (this.P) {
                        this.j.b("torch request configured: requested=" + this.O + ", applied=" + z3 + ", aeMode=" + createCaptureRequest.get(CaptureRequest.CONTROL_AE_MODE) + ", flashMode=" + createCaptureRequest.get(key2) + ", cameraId=" + this.o);
                    }
                }
            }
            CameraCharacteristics cameraCharacteristics4 = this.p;
            Rect rect = cameraCharacteristics4 == null ? null : (Rect) cameraCharacteristics4.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            if (rect != null) {
                int max = Math.max(1, Math.round(rect.width() / A));
                int max2 = Math.max(1, Math.round(rect.height() / A));
                int centerX = rect.centerX() - (max / 2);
                int centerY = rect.centerY() - (max2 / 2);
                this.l.set(centerX, centerY, max + centerX, max2 + centerY);
                createCaptureRequest.set(CaptureRequest.SCALER_CROP_REGION, this.l);
            }
            if (this.O) {
            }
            cameraCharacteristics = this.p;
            if (o(cameraCharacteristics != null ? (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES) : null, 1)) {
            }
            CaptureRequest.Key key22 = CaptureRequest.FLASH_MODE;
            createCaptureRequest.set(key22, Integer.valueOf(z3 ? 2 : 0));
            if (this.P) {
            }
        } else {
            if (o((int[]) wp9Var.c.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES), 1)) {
                createCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
            }
            createCaptureRequest.set(CaptureRequest.FLASH_MODE, 0);
        }
        int i = this.S + 1;
        this.S = i;
        createCaptureRequest.setTag(Integer.valueOf(i));
        if (this.P) {
            this.T = this.S;
        }
        return createCaptureRequest;
    }

    public final void v(String str, Exception exc, int i) {
        String str2;
        this.j0 = true;
        this.i0 = false;
        this.k0 = false;
        StringBuilder l = b00.l("camera dual-active disabled: reason=", str);
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        l.append(str2);
        this.j.b(l.toString());
        m();
        CameraDevice cameraDevice = this.o0;
        this.o0 = null;
        this.p0 = null;
        this.v0 = null;
        if (cameraDevice != null && cameraDevice != this.y) {
            l(cameraDevice, i);
        } else if (i == 5) {
            a();
        }
    }

    public final int w() {
        Display display = this.c.getDisplay();
        if (display == null) {
            return 0;
        }
        int rotation = display.getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return ep7.J2;
        }
        if (rotation != 3) {
            return 0;
        }
        return ep7.s4;
    }

    public final void y(String str, Exception exc, boolean z) {
        String str2;
        if (this.k0) {
            cq9 cq9Var = this.j;
            StringBuilder sb = new StringBuilder("camera dual-active fallback: reason=");
            sb.append(str);
            sb.append(", keepActive=");
            sb.append(z);
            String str3 = "";
            if (exc == null) {
                str2 = "";
            } else {
                str2 = ", error=" + exc;
            }
            sb.append(str2);
            cq9Var.b(sb.toString());
            int i = 0;
            this.k0 = false;
            this.i0 = false;
            this.j0 = true;
            this.l0 = false;
            this.m0 = false;
            if (z && this.z != null) {
                m();
                CameraDevice cameraDevice = this.o0;
                this.o0 = null;
                this.p0 = null;
                if (this.V && this.q0 != null) {
                    i = 1;
                }
                if (cameraDevice != null) {
                    l(cameraDevice, i != 0 ? 4 : 1);
                    return;
                } else {
                    if (i != 0) {
                        p();
                        return;
                    }
                    return;
                }
            }
            String concat = "DUAL_ACTIVE ".concat(str);
            this.j0 = true;
            this.i0 = false;
            this.k0 = false;
            this.q0 = null;
            k();
            m();
            this.y = null;
            this.o0 = null;
            this.p0 = null;
            this.u0 = null;
            this.v0 = null;
            cq9 cq9Var2 = this.j;
            StringBuilder p = km8.p("camera recovery: reason=", concat, ", target=");
            p.append(this.E);
            p.append(", devices=");
            p.append(this.r0.size());
            p.append(", switchElapsedMs=");
            p.append(x(this.F0));
            if (exc != null) {
                str3 = ", error=" + exc;
            }
            p.append(str3);
            cq9Var2.b(p.toString());
            if (this.r0.isEmpty()) {
                this.V = false;
                if (!this.U || this.Y) {
                    return;
                }
                G();
                return;
            }
            this.z0 = SystemClock.elapsedRealtimeNanos();
            ArrayList arrayList = new ArrayList(this.r0);
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l((CameraDevice) obj, 2);
            }
        }
    }

    public final void z(String str, Exception exc) {
        String str2;
        boolean z;
        bq9 bq9Var = this.w;
        if (bq9Var != null) {
            synchronized (bq9Var) {
                z = bq9Var.E;
            }
            if (z) {
                M(new IllegalStateException("Unable to apply 30 fps fallback after recording started: ".concat(str), exc));
                return;
            }
        }
        if (this.c0) {
            if (exc == null) {
                exc = new IllegalStateException("30 fps fallback session failed");
            }
            M(exc);
            return;
        }
        this.c0 = true;
        this.e0 = true;
        k();
        kp kpVar = this.K;
        if (kpVar == null) {
            M(new IllegalStateException("Regular camera fallback is unavailable", exc));
            return;
        }
        this.I = or9.b;
        CameraCharacteristics cameraCharacteristics = this.p;
        this.J = A(cameraCharacteristics == null ? null : (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES), 30);
        this.q = (Size) kpVar.c;
        this.r = kpVar.b;
        this.H = (nr9) kpVar.d;
        this.g0 = null;
        this.h0 = null;
        v("frame-rate fallback changed stream configuration", exc, 1);
        hq9 hq9Var = this.v;
        if (hq9Var != null) {
            hq9Var.l();
            this.v = null;
        }
        bq9 bq9Var2 = this.w;
        if (bq9Var2 != null) {
            bq9Var2.u();
            this.w = null;
        }
        this.t = null;
        try {
            s();
            N();
            cq9 cq9Var = this.j;
            StringBuilder l = b00.l("60 fps fallback: reason=", str);
            if (exc == null) {
                str2 = "";
            } else {
                str2 = ", error=" + exc;
            }
            l.append(str2);
            l.append(", recording=");
            l.append(this.q);
            l.append(", crop=");
            l.append(this.r);
            l.append(", fpsRange=");
            l.append(this.J);
            cq9Var.b(l.toString());
            Handler handler = this.n;
            if (!this.U || handler == null) {
                return;
            }
            handler.post(new op9(this, (byte) 2));
        } catch (Exception e) {
            M(e);
        }
    }
}
