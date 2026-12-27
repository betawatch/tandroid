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
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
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
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class x3a {
    public static volatile Boolean E1;
    public CameraCaptureSession A;
    public int A0;
    public final s3a A1;
    public CaptureRequest.Builder B;
    public HandlerThread B0;
    public final t3a B1;
    public CaptureRequest.Builder C;
    public long C0;
    public boolean C1;
    public r4a D;
    public long D0;
    public volatile r5a E;
    public long E0;
    public r5a F;
    public int F0;
    public r5a G;
    public long G0;
    public s5a H;
    public long H0;
    public t5a I;
    public long I0;
    public Range J;
    public long J0;
    public jr K;
    public long K0;
    public long L;
    public long L0;
    public volatile float M;
    public long M0;
    public long N0;
    public boolean O;
    public long O0;
    public boolean P;
    public long P0;
    public boolean Q;
    public double Q0;
    public int R;
    public long R0;
    public int S;
    public long S0;
    public int T;
    public long T0;
    public int U;
    public long U0;
    public volatile boolean V;
    public long V0;
    public boolean W;
    public long W0;
    public boolean X;
    public long X0;
    public volatile boolean Y;
    public long Y0;
    public volatile boolean Z;
    public long Z0;
    public final Context a;
    public volatile boolean a0;
    public long a1;
    public final CameraManager b;
    public boolean b0;
    public long b1;
    public final e36 c;
    public boolean c0;
    public long c1;
    public final w5a d;
    public boolean d0;
    public long d1;
    public final short e;
    public volatile boolean e0;
    public long e1;
    public final int f;
    public boolean f0;
    public double f1;
    public final s5a g;
    public boolean g0;
    public long g1;
    public final t5a h;
    public boolean h0;
    public long h1;
    public final boolean i;
    public byte i0;
    public long i1;
    public final a4a j;
    public v3a j0;
    public long j1;
    public final qr8 k;
    public v3a k0;
    public long k1;
    public boolean l0;
    public long l1;
    public HandlerThread m;
    public volatile boolean m0;
    public long m1;
    public Handler n;
    public volatile boolean n0;
    public final on1 n1;
    public String o;
    public volatile boolean o0;
    public final l3a o1;
    public CameraCharacteristics p;
    public boolean p0;
    public final l3a p1;
    public volatile Size q;
    public boolean q0;
    public c4a q1;
    public volatile int r;
    public boolean r0;
    public c50 r1;
    public Surface s;
    public CameraDevice s0;
    public volatile int s1;
    public Surface t;
    public v3a t0;
    public volatile float[] t1;
    public Surface u;
    public r5a u0;
    public volatile boolean u1;
    public n4a v;
    public final l3a v1;
    public z3a w;
    public final j46 w1;
    public z3a x;
    public volatile boolean x0;
    public final r3a x1;
    public CameraDevice y;
    public w3a y0;
    public final r3a y1;
    public CameraCaptureSession z;
    public w3a z0;
    public final s3a z1;
    public final Rect l = new Rect();
    public float N = 1.0f;
    public final ArrayList v0 = new ArrayList();
    public final ArrayList w0 = new ArrayList();
    public int D1 = 1;

    public x3a(Context context, e36 e36Var, w5a w5aVar, int i, s5a s5aVar, t5a t5aVar, boolean z, a4a a4aVar, qr8 qr8Var) {
        byte b = 1;
        byte b2 = 9;
        on1 on1Var = new on1(this, b2);
        this.n1 = on1Var;
        this.o1 = new l3a(this, (byte) 7);
        this.p1 = new l3a(this, (byte) 8);
        this.v1 = new l3a(this, b2);
        this.w1 = new j46(this, (byte) 2);
        byte b3 = 0;
        this.x1 = new r3a(this, b3);
        this.y1 = new r3a(this, b);
        this.z1 = new s3a(this, b3);
        this.A1 = new s3a(this, b);
        this.B1 = new t3a(this);
        this.a = context.getApplicationContext();
        this.b = (CameraManager) context.getSystemService("camera");
        this.c = e36Var;
        this.d = w5aVar;
        this.e = w5aVar.a;
        this.f = i;
        this.g = s5aVar;
        this.h = t5aVar;
        this.i = z;
        this.j = a4aVar;
        this.k = qr8Var;
        e36Var.addOnLayoutChangeListener(on1Var);
    }

    public static Range B(Range[] rangeArr, int i) {
        Range range = null;
        if (rangeArr == null) {
            return null;
        }
        boolean equalsIgnoreCase = "samsung".equalsIgnoreCase(Build.MANUFACTURER);
        int i2 = i / 2;
        Range range2 = null;
        Range range3 = null;
        for (Range range4 : rangeArr) {
            if (range4.contains((Range) Integer.valueOf(i))) {
                if (((Integer) range4.getUpper()).intValue() == i && ((Integer) range4.getLower()).intValue() >= i2 && ((Integer) range4.getLower()).intValue() < i && (range3 == null || ((Integer) range4.getLower()).intValue() < ((Integer) range3.getLower()).intValue())) {
                    range3 = range4;
                }
                if (i <= 30 && ((Integer) range4.getUpper()).intValue() == i && ((Integer) range4.getLower()).intValue() < i2 && (range2 == null || ((Integer) range4.getLower()).intValue() > ((Integer) range2.getLower()).intValue())) {
                    range2 = range4;
                }
                if (range == null || ((Integer) range4.getLower()).intValue() > ((Integer) range.getLower()).intValue() || (((Integer) range4.getLower()).equals(range.getLower()) && ((Integer) range4.getUpper()).intValue() < ((Integer) range.getUpper()).intValue())) {
                    range = range4;
                }
            }
        }
        return (!equalsIgnoreCase || range == null) ? range3 != null ? range3 : range2 != null ? range2 : range : range;
    }

    public static boolean D(CameraCharacteristics cameraCharacteristics) {
        return Boolean.TRUE.equals(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE));
    }

    public static boolean E(CameraCharacteristics cameraCharacteristics) {
        Integer num;
        return (cameraCharacteristics == null || (num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE)) == null || num.intValue() != 1) ? false : true;
    }

    public static boolean G(Context context) {
        Boolean bool = E1;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = true;
        if (Build.VERSION.SDK_INT >= 30 && !H()) {
            z = false;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent")) {
                try {
                    z = ((CameraManager) context.getSystemService("camera")).getConcurrentCameraIds().isEmpty();
                } catch (Exception unused) {
                }
            }
        }
        E1 = Boolean.valueOf(z);
        return z;
    }

    public static boolean H() {
        String str;
        if (!"samsung".equalsIgnoreCase(Build.MANUFACTURER)) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            str = Build.SOC_MANUFACTURER;
            return "Samsung".equalsIgnoreCase(str);
        }
        String str2 = Build.HARDWARE;
        String lowerCase = str2 == null ? "" : str2.toLowerCase(Locale.US);
        return lowerCase.contains("exynos") || lowerCase.startsWith("s5e") || lowerCase.startsWith("universal");
    }

    public static float W(CameraCharacteristics cameraCharacteristics) {
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect == null || rect.width() <= 0 || rect.height() <= 0) {
            return 1.3333334f;
        }
        return Math.max(rect.width(), rect.height()) / Math.min(rect.width(), rect.height());
    }

    public static float Y(double d, long j, long j2) {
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

    public static jr h(Size[] sizeArr, float f, w5a w5aVar, s5a s5aVar) {
        short s;
        jr i;
        s5a s5aVar2;
        jr i2;
        s5a s5aVar3 = s5a.c;
        if (s5aVar == s5aVar3) {
            s = w5aVar.a;
        } else {
            s = 720;
            w5a w5aVar2 = w5a.b;
            s5a s5aVar4 = s5a.a;
            if (w5aVar == w5aVar2) {
                if (s5aVar == s5aVar4) {
                    s = 960;
                }
            } else if (s5aVar != s5aVar4) {
                s = 540;
            }
        }
        jr i3 = i(sizeArr, f, s, s5aVar);
        if (i3 != null) {
            return i3;
        }
        if (w5aVar == w5a.c && s5aVar == (s5aVar2 = s5a.b) && (i2 = i(sizeArr, f, 480, s5aVar2)) != null) {
            return i2;
        }
        short s2 = w5aVar.a;
        if (s5aVar != s5aVar3 && (i = i(sizeArr, f, s2, s5aVar3)) != null) {
            return i;
        }
        short s3 = w5aVar.a;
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
                ujd.b("Camera has no output at or below the bandwidth cap");
                return null;
            }
        }
        return new jr((Object) size, (Object) s5aVar3, Math.min(Math.min(size.getWidth(), size.getHeight()), 1088), (byte) 14);
    }

    public static jr i(Size[] sizeArr, float f, int i, s5a s5aVar) {
        jr jrVar = null;
        float f2 = 0.0f;
        for (Size size : sizeArr) {
            int g = dd9.g(i, 15, 100, i);
            int min = Math.min(1920, i << 1);
            int min2 = Math.min(size.getWidth(), size.getHeight());
            int max = Math.max(size.getWidth(), size.getHeight());
            if (min2 >= i && min2 <= g && max <= min) {
                float min3 = (Math.min(1.0f, f / (Math.max(size.getWidth(), size.getHeight()) / Math.min(size.getWidth(), size.getHeight()))) * i) / Math.min(size.getWidth(), size.getHeight());
                if (jrVar == null || min3 > f2 || (min3 == f2 && c(size) < c((Size) jrVar.c))) {
                    jrVar = new jr((Object) size, (Object) s5aVar, i, (byte) 14);
                    f2 = min3;
                }
            }
        }
        return jrVar;
    }

    public static boolean p(int[] iArr, int i) {
        if (iArr != null) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long y(long j) {
        if (j == 0) {
            return -1L;
        }
        return (SystemClock.elapsedRealtimeNanos() - j) / 1000000;
    }

    public final void A(String str, Exception exc) {
        String str2;
        boolean z;
        z3a z3aVar = this.w;
        if (z3aVar != null) {
            synchronized (z3aVar) {
                z = z3aVar.F;
            }
            if (z) {
                R(new IllegalStateException("Unable to apply 30 fps fallback after recording started: ".concat(str), exc));
                return;
            }
        }
        if (this.d0) {
            if (exc == null) {
                exc = new IllegalStateException("30 fps fallback session failed");
            }
            R(exc);
            return;
        }
        this.d0 = true;
        this.h0 = true;
        k();
        jr jrVar = this.K;
        if (jrVar == null) {
            R(new IllegalStateException("Regular camera fallback is unavailable", exc));
            return;
        }
        this.I = t5a.b;
        CameraCharacteristics cameraCharacteristics = this.p;
        this.J = B(cameraCharacteristics == null ? null : (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES), 30);
        this.q = (Size) jrVar.c;
        this.r = jrVar.b;
        this.H = (s5a) jrVar.d;
        this.j0 = null;
        this.k0 = null;
        w("frame-rate fallback changed stream configuration", exc, 1);
        n4a n4aVar = this.v;
        if (n4aVar != null) {
            n4aVar.F();
            this.v = null;
        }
        z3a z3aVar2 = this.w;
        if (z3aVar2 != null) {
            z3aVar2.w();
            this.w = null;
        }
        this.t = null;
        try {
            t();
            S();
            a4a a4aVar = this.j;
            StringBuilder l = w50.l("60 fps fallback: reason=", str);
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
            a4aVar.b(l.toString());
            Handler handler = this.n;
            if (!this.V || handler == null) {
                return;
            }
            handler.post(new l3a(this, (byte) 2));
        } catch (Exception e) {
            R(e);
        }
    }

    public final void C(CameraDevice cameraDevice, String str, IllegalStateException illegalStateException) {
        String str2;
        int i = 1;
        if (cameraDevice == this.y) {
            k();
            this.y = null;
            l(cameraDevice, 1);
            if (illegalStateException == null) {
                illegalStateException = new IllegalStateException("Active camera ".concat(str));
            }
            Q(illegalStateException);
            return;
        }
        if (cameraDevice == this.s0) {
            this.s0 = null;
        }
        if (!this.n0) {
            l(cameraDevice, 1);
            return;
        }
        a4a a4aVar = this.j;
        StringBuilder l = w50.l("camera dual-active fallback: reason=standby device ", str);
        if (illegalStateException == null) {
            str2 = "";
        } else {
            str2 = ", error=" + illegalStateException;
        }
        l.append(str2);
        a4aVar.b(l.toString());
        boolean z = false;
        this.n0 = false;
        this.l0 = false;
        this.m0 = true;
        this.t0 = null;
        n();
        boolean z2 = this.V && this.y != null && this.z == null && !this.W;
        if (this.W && this.u0 != null) {
            z = true;
        }
        if (z2) {
            i = 3;
        } else if (z) {
            i = 4;
        }
        l(cameraDevice, i);
    }

    public final boolean F(String str, String str2) {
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

    public final boolean I() {
        CameraCharacteristics cameraCharacteristics;
        return this.F == r5a.b && (cameraCharacteristics = this.p) != null && D(cameraCharacteristics);
    }

    public final void J(CameraDevice cameraDevice) {
        this.v0.remove(cameraDevice);
        this.w0.remove(cameraDevice);
        if (cameraDevice == this.y) {
            this.y = null;
        }
        if (cameraDevice == this.s0) {
            this.s0 = null;
        }
        a4a a4aVar = this.j;
        StringBuilder sb = new StringBuilder("camera device closed: id=");
        sb.append(cameraDevice.getId());
        sb.append(", owned=");
        sb.append(this.v0.size());
        sb.append(", closing=");
        sb.append(this.w0.size());
        sb.append(", afterClose=");
        int i = this.D1;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "APPLY_REQUEST" : "CONTINUE_SWITCH" : "RETRY_SESSION" : "REOPEN" : "NONE");
        sb.append(", closeElapsedMs=");
        sb.append(y(this.D0));
        a4aVar.b(sb.toString());
        if (this.w0.isEmpty()) {
            int i2 = this.D1;
            this.D1 = 1;
            if (!this.V || this.Z || i2 == 1) {
                return;
            }
            int F = g09.F(i2);
            if (F == 1) {
                this.W = false;
                K();
                return;
            }
            if (F == 2) {
                if (this.y == null || this.z != null) {
                    return;
                }
                this.j.b("retrying capture session after standby camera closed");
                r();
                return;
            }
            if (F == 3) {
                this.j.b("continuing pending switch after DUAL_ACTIVE fallback");
                q();
            } else if (F == 4) {
                a();
            }
        }
    }

    public final void K() {
        if (this.V && this.y0 == null && this.y == null) {
            if (te.b(this.a, "android.permission.CAMERA") != 0) {
                R(new SecurityException("Camera permission is not granted"));
                return;
            }
            if (te.b(this.a, "android.permission.RECORD_AUDIO") != 0) {
                R(new SecurityException("Audio recording permission is not granted"));
                return;
            }
            try {
                this.E0 = SystemClock.elapsedRealtimeNanos();
                V(this.E);
                long y = y(this.E0);
                if (this.y == null && this.w == null) {
                    N();
                }
                SurfaceTexture surfaceTexture = this.c.getSurfaceTexture();
                if (surfaceTexture != null) {
                    e36 e36Var = this.c;
                    int max = Math.max(1, Math.min(1080, Math.min(e36Var.getWidth(), e36Var.getHeight())));
                    surfaceTexture.setDefaultBufferSize(max, max);
                    if (this.s == null) {
                        this.s = new Surface(surfaceTexture);
                    }
                    boolean z = false;
                    if (this.w == null) {
                        u();
                    } else {
                        n4a n4aVar = this.v;
                        if (n4aVar != null) {
                            n4aVar.M(this.q, this.r, E(this.p));
                            Surface surface = null;
                            if (!this.n0 && this.r0) {
                                this.r0 = false;
                                n4a n4aVar2 = this.v;
                                Handler handler = n4aVar2.E;
                                if (n4aVar2.W0 && handler != null) {
                                    handler.post(new k47((Object) n4aVar2, z, (Object) surface, (byte) 21));
                                }
                            }
                            Surface surface2 = this.v.G;
                            if (surface2 == null) {
                                throw new IllegalStateException("GL processor is not started");
                            }
                            this.t = surface2;
                            if (this.n0) {
                                n4a n4aVar3 = this.v;
                                if (!n4aVar3.p || (surface = n4aVar3.I) == null) {
                                    throw new IllegalStateException("Secondary GL camera surface is unavailable");
                                }
                            }
                            this.u = surface;
                        }
                    }
                    M();
                    this.H0 = SystemClock.elapsedRealtimeNanos();
                    this.j.b("camera open requested: id=" + this.o + ", recording=" + this.q + ", crop=" + this.r + ", selectionElapsedMs=" + y + ", dualActive=" + this.n0);
                    L(this.o, false);
                }
            } catch (Exception e) {
                R(e);
            }
        }
    }

    public final void L(String str, boolean z) {
        w3a w3aVar = new w3a(this, z ? this.y1 : this.x1, z);
        if (z) {
            this.z0 = w3aVar;
        } else {
            this.y0 = w3aVar;
        }
        try {
            this.b.openCamera(str, w3aVar, this.n);
        } catch (CameraAccessException | RuntimeException e) {
            w3aVar.c();
            if (z) {
                if (this.z0 == w3aVar) {
                    this.z0 = null;
                }
            } else if (this.y0 == w3aVar) {
                this.y0 = null;
            }
            throw e;
        }
    }

    public final void M() {
        if (this.n0 && !this.m0 && this.z0 == null && this.s0 == null) {
            r5a r5aVar = this.G;
            r5a r5aVar2 = r5a.a;
            v3a v3aVar = (r5aVar == r5aVar2 ? r5a.b : r5aVar2) == r5aVar2 ? this.j0 : this.k0;
            if (v3aVar != null) {
                try {
                    this.t0 = v3aVar;
                    this.C0 = SystemClock.elapsedRealtimeNanos();
                    this.j.b("warm camera open requested: id=" + v3aVar.a + ", facing=" + v3aVar.b);
                    L(v3aVar.a, true);
                } catch (Exception e) {
                    w("standby open request failed", e, 1);
                }
            }
        }
    }

    public final void N() {
        t5a t5aVar;
        if (this.m0) {
            return;
        }
        if (this.l0) {
            this.n0 = true;
            return;
        }
        if (Build.VERSION.SDK_INT < 30) {
            this.m0 = true;
            this.j.b("camera dual-active capability: supported=false, reason=API<30");
            return;
        }
        if (H()) {
            this.m0 = true;
            this.j.b("camera dual-active capability: supported=false, reason=Samsung Exynos");
            return;
        }
        v3a g = g();
        r5a r5aVar = g.b;
        r5a r5aVar2 = r5a.a;
        if (r5aVar == r5aVar2) {
            r5aVar2 = r5a.b;
        }
        try {
            try {
                V(r5aVar2);
                v3a g2 = g();
                boolean F = F(g.a, g2.a);
                this.l0 = F;
                if (!F && this.a.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent")) {
                    this.j.b("camera dual-active pair not advertised, trying: concurrentSets=" + this.b.getConcurrentCameraIds());
                    this.l0 = true;
                }
                if (this.l0 && ((t5aVar = g.g) != g2.g || t5aVar == t5a.c)) {
                    this.l0 = false;
                    this.j.b("camera dual-active capability rejected: incompatible frame rate, first=" + g.d + "/" + g.e + ", second=" + g2.d + "/" + g2.e + ", firstFps=" + ((int) g.g.a) + ", secondFps=" + ((int) g2.g.a));
                }
                if (!this.l0) {
                    this.m0 = true;
                }
                this.n0 = this.l0;
                a4a a4aVar = this.j;
                StringBuilder sb = new StringBuilder("camera dual-active capability: supported=");
                sb.append(this.l0);
                sb.append(", pair=");
                sb.append(g.a);
                sb.append("+");
                sb.append(g2.a);
                sb.append(this.l0 ? "" : ", reason=pair not advertised");
                a4aVar.b(sb.toString());
            } catch (Exception e) {
                this.m0 = true;
                this.j.b("camera dual-active capability unavailable: " + e);
            }
        } finally {
            b(g);
        }
    }

    public final void O() {
        this.x0 = true;
        this.V = false;
        this.c.setSurfaceTextureListener(null);
        this.c.removeOnLayoutChangeListener(this.n1);
        Handler handler = this.n;
        HandlerThread handlerThread = this.m;
        this.n = null;
        this.m = null;
        if (handler == null || handlerThread == null) {
            return;
        }
        handler.post(new wz9(this, handlerThread, (byte) 7));
    }

    public final ArrayList P() {
        f();
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.p1);
        }
        this.W = false;
        this.D1 = 1;
        this.y0 = null;
        this.z0 = null;
        this.a0 = false;
        this.X = false;
        this.Y = false;
        this.B = null;
        this.Q = false;
        this.u0 = null;
        k();
        n();
        this.y = null;
        this.s0 = null;
        this.t0 = null;
        ArrayList arrayList = new ArrayList(this.v0);
        n4a n4aVar = this.v;
        if (n4aVar != null) {
            n4aVar.F();
            this.v = null;
        }
        Surface surface = this.s;
        if (surface != null) {
            surface.release();
            this.s = null;
        }
        this.t = null;
        this.u = null;
        this.n0 = false;
        this.p0 = false;
        this.q0 = false;
        this.r0 = false;
        return arrayList;
    }

    public final void Q(IllegalStateException illegalStateException) {
        boolean z;
        z3a z3aVar = this.w;
        if (z3aVar != null) {
            synchronized (z3aVar) {
                z = z3aVar.F;
            }
            if (z) {
                this.j.a("camera lost while recording", illegalStateException);
                qr8 qr8Var = this.k;
                ((y5a) qr8Var.b).i.post(new n5a(qr8Var, illegalStateException, (byte) 1));
                return;
            }
        }
        R(illegalStateException);
    }

    public final void R(Exception exc) {
        this.j.a("camera error", exc);
        qr8 qr8Var = this.k;
        ((y5a) qr8Var.b).i.post(new n5a(qr8Var, exc, (byte) 0));
    }

    public final void S() {
        this.Z0 = 0L;
        this.a1 = 0L;
        this.b1 = 0L;
        this.c1 = 0L;
        this.d1 = 0L;
        this.e1 = 0L;
        this.f1 = 0.0d;
        this.g1 = 0L;
        this.h1 = 0L;
        this.i1 = 0L;
        this.j1 = 0L;
        this.k1 = 0L;
        this.l1 = 0L;
        this.m1 = 0L;
    }

    public final void T() {
        this.C1 = false;
        this.K0 = 0L;
        this.L0 = 0L;
        this.M0 = 0L;
        this.N0 = 0L;
        this.O0 = 0L;
        this.P0 = 0L;
        this.Q0 = 0.0d;
        this.R0 = 0L;
        this.S0 = 0L;
        this.T0 = 0L;
        this.U0 = 0L;
        this.V0 = 0L;
        this.W0 = 0L;
        this.X0 = 0L;
        this.Y0 = 0L;
    }

    public final sg8 U(String str, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap, Size[] sizeArr, jr jrVar) {
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        a4a a4aVar = this.j;
        t5a t5aVar = this.h;
        t5a t5aVar2 = t5a.b;
        if (t5aVar == t5aVar2 || this.h0) {
            Range B = B(rangeArr, 30);
            StringBuilder p = g09.p("fps selection: id=", str, ", requested=");
            p.append((int) t5aVar.a);
            p.append(", mode=REGULAR, range=");
            p.append(B);
            p.append(this.h0 ? ", reason=session-wide fallback" : "");
            a4aVar.b(p.toString());
            return new sg8(t5aVar2, B, jrVar, false, (byte) 7);
        }
        byte b = t5aVar.a;
        Range B2 = B(rangeArr, b);
        if (B2 != null) {
            ArrayList arrayList = new ArrayList(sizeArr.length);
            int length = sizeArr.length;
            int i = 0;
            while (i < length) {
                Size size = sizeArr[i];
                int i2 = i;
                long outputMinFrameDuration = streamConfigurationMap.getOutputMinFrameDuration(SurfaceTexture.class, size);
                if (outputMinFrameDuration <= 0 || outputMinFrameDuration <= 1000000000 / b) {
                    arrayList.add(size);
                }
                i = i2 + 1;
            }
            Size[] sizeArr2 = (Size[]) arrayList.toArray(new Size[0]);
            try {
                jr h = h(sizeArr2, W(cameraCharacteristics), this.d, this.g);
                a4aVar.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", mode=REGULAR, range=" + B2 + ", compatibleSizes=" + Arrays.toString(sizeArr2));
                return new sg8(t5a.c, B2, h, false, (byte) 7);
            } catch (RuntimeException unused) {
                a4aVar.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: no compatible output pair, compatibleSizes=" + Arrays.toString(sizeArr2));
            }
        } else {
            a4aVar.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: advertisedRanges=" + Arrays.toString(rangeArr));
        }
        Range B3 = B(rangeArr, 30);
        a4aVar.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", fallback=30, range=" + B3);
        return new sg8(t5aVar2, B3, jrVar, false, (byte) 7);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:44|45|46|(10:47|48|49|50|51|52|53|54|55|56)|(2:(1:85)(1:63)|(7:65|66|67|(4:(1:(1:79)(1:77))|80|81|39)|37|38|39))|86|66|67|(1:69)|(0)|80|81|39) */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01ca, code lost:
    
        if ((r31 == r8 && D(r4) && !D((android.hardware.camera2.CameraCharacteristics) r14.c)) != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01d0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V(r5a r5aVar) {
        float floatValue;
        String str;
        v3a g;
        CameraCharacteristics.Key key;
        int i;
        r5a r5aVar2;
        int i2;
        int i3;
        String[] strArr;
        iq2 iq2Var;
        iq2 iq2Var2;
        iq2 iq2Var3;
        sg8 U;
        iq2 iq2Var4;
        t5a t5aVar;
        r5a r5aVar3 = r5a.b;
        r5a r5aVar4 = r5a.a;
        v3a v3aVar = r5aVar == r5aVar4 ? this.j0 : this.k0;
        if (v3aVar != null) {
            b(v3aVar);
            this.j.b("camera outputs restored from cache: id=" + v3aVar.a + ", facing=" + r5aVar + ", recording=" + v3aVar.d + ", fps=" + ((int) v3aVar.g.a));
            return;
        }
        if (!this.g0) {
            this.g0 = true;
            if (this.h == t5a.c) {
                boolean c0 = c0(r5aVar4);
                boolean c02 = c0(r5aVar3);
                this.h0 = (c0 && c02) ? false : true;
                a4a a4aVar = this.j;
                StringBuilder sb = new StringBuilder("60 fps session capability: front=");
                sb.append(c0);
                sb.append(", back=");
                sb.append(c02);
                sb.append(", selected=");
                sb.append(this.h0 ? 30 : 60);
                a4aVar.b(sb.toString());
            }
        }
        int i4 = r5aVar == r5aVar4 ? 0 : 1;
        String[] cameraIdList = this.b.getCameraIdList();
        int length = cameraIdList.length;
        iq2 iq2Var5 = null;
        iq2 iq2Var6 = null;
        int i5 = 0;
        while (i5 < length) {
            String[] strArr2 = cameraIdList;
            String str2 = strArr2[i5];
            int i6 = length;
            CameraCharacteristics cameraCharacteristics = this.b.getCameraCharacteristics(str2);
            iq2 iq2Var7 = iq2Var5;
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num == null || num.intValue() != i4) {
                i = i4;
                r5aVar2 = r5aVar4;
                i2 = i5;
            } else {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                i2 = i5;
                if (streamConfigurationMap == null) {
                    this.j.b("camera candidate rejected: id=" + str2 + ", reason=no stream map");
                    i = i4;
                    r5aVar2 = r5aVar4;
                } else {
                    int i7 = i4;
                    String str3 = str2;
                    Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
                    if (outputSizes == null || outputSizes.length == 0) {
                        r5aVar2 = r5aVar4;
                        strArr = strArr2;
                        i3 = i6;
                        iq2Var = iq2Var7;
                        i = i7;
                        iq2Var2 = iq2Var6;
                        this.j.b("camera candidate rejected: id=" + str3 + ", reason=no SurfaceTexture outputs");
                        iq2Var6 = iq2Var2;
                        iq2Var5 = iq2Var;
                        i5 = i2 + 1;
                        r5aVar4 = r5aVar2;
                        i4 = i;
                        cameraIdList = strArr;
                        length = i3;
                    } else {
                        try {
                            try {
                                jr h = h(outputSizes, W(cameraCharacteristics), this.d, this.g);
                                r5aVar2 = r5aVar4;
                                strArr = strArr2;
                                i3 = i6;
                                iq2Var = iq2Var7;
                                i = i7;
                                iq2Var3 = iq2Var6;
                                str3 = str3;
                                try {
                                    U = U(str3, cameraCharacteristics, streamConfigurationMap, outputSizes, h);
                                } catch (RuntimeException e) {
                                    e = e;
                                }
                                try {
                                    iq2Var4 = new iq2(str3, cameraCharacteristics, outputSizes, h, U, (byte) 13);
                                    this.j.b("camera candidate accepted: id=" + str3 + ", facing=" + r5aVar + ", flashAvailable=" + D(cameraCharacteristics) + ", fps=" + ((int) ((t5a) U.b).a) + ", recording=" + ((Size) ((jr) U.d).c) + ", crop=" + ((jr) U.d).b);
                                } catch (RuntimeException e2) {
                                    e = e2;
                                    str3 = str3;
                                    iq2Var6 = iq2Var3;
                                    this.j.b("camera candidate rejected: id=" + str3 + ", reason=" + e);
                                    iq2Var5 = iq2Var;
                                    i5 = i2 + 1;
                                    r5aVar4 = r5aVar2;
                                    i4 = i;
                                    cameraIdList = strArr;
                                    length = i3;
                                }
                            } catch (RuntimeException e3) {
                                e = e3;
                                r5aVar2 = r5aVar4;
                                strArr = strArr2;
                                i3 = i6;
                                iq2Var = iq2Var7;
                                i = i7;
                                str3 = str3;
                            }
                        } catch (RuntimeException e4) {
                            e = e4;
                            r5aVar2 = r5aVar4;
                            strArr = strArr2;
                            i3 = i6;
                            iq2Var = iq2Var7;
                            i = i7;
                        }
                        if (iq2Var3 != null) {
                            if (!(r5aVar == r5aVar3 && D(cameraCharacteristics) && !D((CameraCharacteristics) iq2Var3.c))) {
                                iq2Var6 = iq2Var3;
                                t5aVar = this.h;
                                if (t5aVar != t5a.b || ((t5a) U.b) == t5aVar) {
                                    if (iq2Var != null) {
                                    }
                                    iq2Var5 = iq2Var4;
                                    i5 = i2 + 1;
                                    r5aVar4 = r5aVar2;
                                    i4 = i;
                                    cameraIdList = strArr;
                                    length = i3;
                                }
                                iq2Var5 = iq2Var;
                                i5 = i2 + 1;
                                r5aVar4 = r5aVar2;
                                i4 = i;
                                cameraIdList = strArr;
                                length = i3;
                            }
                        }
                        iq2Var6 = iq2Var4;
                        t5aVar = this.h;
                        if (t5aVar != t5a.b) {
                        }
                        if (iq2Var != null) {
                        }
                        iq2Var5 = iq2Var4;
                        i5 = i2 + 1;
                        r5aVar4 = r5aVar2;
                        i4 = i;
                        cameraIdList = strArr;
                        length = i3;
                    }
                }
            }
            strArr = strArr2;
            i3 = i6;
            iq2Var = iq2Var7;
            iq2Var2 = iq2Var6;
            iq2Var6 = iq2Var2;
            iq2Var5 = iq2Var;
            i5 = i2 + 1;
            r5aVar4 = r5aVar2;
            i4 = i;
            cameraIdList = strArr;
            length = i3;
        }
        iq2 iq2Var8 = iq2Var5;
        r5a r5aVar5 = r5aVar4;
        iq2 iq2Var9 = iq2Var8 == null ? iq2Var6 : iq2Var8;
        if (iq2Var9 == null) {
            ujd.b("Requested camera is not available");
            return;
        }
        String str4 = (String) iq2Var9.b;
        CameraCharacteristics cameraCharacteristics2 = (CameraCharacteristics) iq2Var9.c;
        Size[] sizeArr = (Size[]) iq2Var9.d;
        jr jrVar = (jr) iq2Var9.e;
        sg8 sg8Var = (sg8) iq2Var9.f;
        jr jrVar2 = (jr) sg8Var.d;
        this.o = str4;
        this.G = r5aVar;
        this.p = cameraCharacteristics2;
        this.I = (t5a) sg8Var.b;
        this.J = (Range) sg8Var.c;
        this.d0 = false;
        this.K = jrVar;
        S();
        this.q = (Size) jrVar2.c;
        this.r = jrVar2.b;
        this.H = (s5a) jrVar2.d;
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
        a4a a4aVar2 = this.j;
        StringBuilder sb2 = new StringBuilder("camera outputs selected: output=");
        sb2.append((int) this.e);
        sb2.append("x");
        sb2.append((int) this.e);
        sb2.append(", displayRotation=");
        sb2.append(x());
        sb2.append(", cameraMode=");
        sb2.append(this.H);
        if (this.H != this.g) {
            str = " (fallback from " + this.g + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", crop=");
        sb2.append(this.r);
        sb2.append(", recording=");
        sb2.append(this.q);
        sb2.append(", sensorAspect=");
        sb2.append(W(cameraCharacteristics2));
        sb2.append(", recordingMinFrameDurationNs=");
        sb2.append(j);
        sb2.append(", fps=");
        sb2.append((int) this.I.a);
        sb2.append(", fpsRange=");
        sb2.append(this.J);
        sb2.append(", timestampSource=");
        sb2.append(E(this.p) ? "REALTIME" : "UNKNOWN");
        sb2.append(this.I != this.h ? uwb.j(new StringBuilder(" (fallback from "), this.h.a, ")") : "");
        a4aVar2.b(sb2.toString());
        if (r5aVar == r5aVar5) {
            if (!this.b0) {
                this.b0 = true;
                Integer num2 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                Integer num3 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_ORIENTATION);
                Range[] rangeArr = (Range[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                int[] iArr = (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
                Boolean bool = (Boolean) cameraCharacteristics2.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                Rect rect = (Rect) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
                a4a a4aVar3 = this.j;
                StringBuilder sb3 = new StringBuilder("camera capabilities: id=");
                sb3.append(str4);
                sb3.append(", facing=");
                sb3.append(r5aVar);
                sb3.append(", hardwareLevel=");
                sb3.append(num2 != null ? "unknown" : num2.intValue() == 2 ? "LEGACY" : num2.intValue() == 0 ? "LIMITED" : num2.intValue() == 1 ? "FULL" : num2.intValue() == 3 ? "LEVEL_3" : (Build.VERSION.SDK_INT < 28 || num2.intValue() != 4) ? String.valueOf(num2) : "EXTERNAL");
                sb3.append(", sensorOrientation=");
                sb3.append(num3);
                sb3.append(", activeArray=");
                sb3.append(rect);
                sb3.append(", flashAvailable=");
                sb3.append(bool);
                sb3.append(", aeModes=");
                sb3.append(Arrays.toString(iArr));
                sb3.append(", fpsRanges=");
                sb3.append(Arrays.toString(rangeArr));
                sb3.append(", outputSizes=");
                sb3.append(Arrays.toString(sizeArr));
                a4aVar3.b(sb3.toString());
            }
            g = g();
            if (g.b != r5aVar5) {
                this.j0 = g;
                return;
            } else {
                this.k0 = g;
                return;
            }
        }
        if (!this.c0) {
            this.c0 = true;
            Integer num22 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            Integer num32 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_ORIENTATION);
            Range[] rangeArr2 = (Range[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            int[] iArr2 = (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
            Boolean bool2 = (Boolean) cameraCharacteristics2.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
            Rect rect2 = (Rect) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            a4a a4aVar32 = this.j;
            StringBuilder sb32 = new StringBuilder("camera capabilities: id=");
            sb32.append(str4);
            sb32.append(", facing=");
            sb32.append(r5aVar);
            sb32.append(", hardwareLevel=");
            sb32.append(num22 != null ? "unknown" : num22.intValue() == 2 ? "LEGACY" : num22.intValue() == 0 ? "LIMITED" : num22.intValue() == 1 ? "FULL" : num22.intValue() == 3 ? "LEVEL_3" : (Build.VERSION.SDK_INT < 28 || num22.intValue() != 4) ? String.valueOf(num22) : "EXTERNAL");
            sb32.append(", sensorOrientation=");
            sb32.append(num32);
            sb32.append(", activeArray=");
            sb32.append(rect2);
            sb32.append(", flashAvailable=");
            sb32.append(bool2);
            sb32.append(", aeModes=");
            sb32.append(Arrays.toString(iArr2));
            sb32.append(", fpsRanges=");
            sb32.append(Arrays.toString(rangeArr2));
            sb32.append(", outputSizes=");
            sb32.append(Arrays.toString(sizeArr));
            a4aVar32.b(sb32.toString());
        }
        g = g();
        if (g.b != r5aVar5) {
        }
    }

    public final boolean X(float f) {
        this.M = Math.max(0.0f, Math.min(1.0f, f));
        Handler handler = this.n;
        if (!this.V || handler == null) {
            return false;
        }
        handler.removeCallbacks(this.v1);
        handler.post(this.v1);
        return true;
    }

    public final void Z() {
        z3a z3aVar;
        boolean z;
        if (!this.V || this.z == null || (z3aVar = this.w) == null) {
            return;
        }
        synchronized (z3aVar) {
            z = z3aVar.F;
        }
        if (z) {
            return;
        }
        try {
            z3a z3aVar2 = this.w;
            this.x = z3aVar2;
            Handler handler = this.n;
            if (handler != null) {
                handler.removeCallbacks(this.o1);
                handler.postDelayed(this.o1, 3000L);
            }
            z3aVar2.v(new q3a(this, z3aVar2, (byte) 0), new q3a(this, z3aVar2, (byte) 1));
            this.j.b("first camera frame received; audio startup requested: segmentElapsedMs=" + y(this.G0));
        } catch (RuntimeException e) {
            f();
            R(e);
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
        if (!this.V || cameraCaptureSession == null || (cameraDevice = this.y) == null) {
            return;
        }
        try {
            if (cameraDevice != null) {
                try {
                    if (this.t != null) {
                        CaptureRequest.Builder v = v(cameraDevice, this.t, g(), true, false);
                        this.B = v;
                        CameraCaptureSession cameraCaptureSession2 = this.z;
                        if (cameraCaptureSession2 != null) {
                            cameraCaptureSession2.setRepeatingRequest(v.build(), this.B1, this.n);
                            return;
                        }
                        return;
                    }
                } catch (CameraAccessException e) {
                    e = e;
                    Exception exc = e;
                    if (!this.n0) {
                        z("active repeating request failed", exc, false);
                        return;
                    } else if (this.I == t5a.c) {
                        A("60 fps updated request rejected", exc);
                        return;
                    } else {
                        R(exc);
                        return;
                    }
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    Exception exc2 = e;
                    if (!this.n0) {
                    }
                } catch (IllegalStateException e3) {
                    e = e3;
                    IllegalStateException illegalStateException = e;
                    if (this.n0) {
                        z("active repeating request rejected", illegalStateException, false);
                        return;
                    }
                    if (!this.V || this.Z || cameraCaptureSession != this.z) {
                        this.j.b("stale repeating request rejection ignored: " + illegalStateException.getMessage());
                        return;
                    }
                    this.j.b("repeating request rejected by closed camera; reopening device: " + illegalStateException.getMessage());
                    k();
                    CameraDevice cameraDevice2 = this.y;
                    this.y = null;
                    if (cameraDevice2 == null) {
                        K();
                        return;
                    } else {
                        this.D0 = SystemClock.elapsedRealtimeNanos();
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

    public final void a0(r4a r4aVar, long j, r5a r5aVar) {
        if (this.x0) {
            this.j.b("camera segment start ignored: controller released");
            return;
        }
        if (this.m == null) {
            HandlerThread handlerThread = new HandlerThread("RoundVideoCamera2");
            this.m = handlerThread;
            handlerThread.start();
            this.n = new Handler(this.m.getLooper());
        }
        this.D = r4aVar;
        this.L = j;
        this.E = r5aVar;
        byte b = 1;
        this.V = true;
        this.Z = false;
        this.d0 = false;
        this.e0 = false;
        this.f0 = false;
        this.x = null;
        this.a0 = true;
        this.G0 = SystemClock.elapsedRealtimeNanos();
        T();
        S();
        this.j.b("camera segment start: facing=" + r5aVar + ", timelineOffsetUs=" + j + ", textureAvailable=" + this.c.isAvailable());
        this.c.setSurfaceTextureListener(this.w1);
        Handler handler = this.n;
        if (this.V && handler != null && this.c.isAvailable()) {
            handler.post(new l3a(this, b));
        }
    }

    public final void b(v3a v3aVar) {
        this.o = v3aVar.a;
        this.G = v3aVar.b;
        this.p = v3aVar.c;
        this.q = v3aVar.d;
        this.r = v3aVar.e;
        this.H = v3aVar.f;
        this.I = v3aVar.g;
        this.J = v3aVar.h;
        this.K = v3aVar.i;
        this.N = v3aVar.j;
        this.d0 = false;
        S();
    }

    public final boolean b0() {
        Handler handler = this.n;
        byte b = 0;
        if (!this.V || this.Z || handler == null) {
            return false;
        }
        this.Z = true;
        this.a0 = false;
        this.j.b("camera segment stop requested");
        handler.post(new l3a(this, b));
        return true;
    }

    public final boolean c0(r5a r5aVar) {
        x3a x3aVar;
        StreamConfigurationMap streamConfigurationMap;
        Size[] outputSizes;
        int i = r5aVar == r5a.a ? 0 : 1;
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
                    x3aVar = this;
                    try {
                    } catch (RuntimeException unused) {
                        continue;
                    }
                } catch (RuntimeException unused2) {
                }
                if (((t5a) x3aVar.U(str, cameraCharacteristics, streamConfigurationMap, outputSizes, h(outputSizes, W(cameraCharacteristics), this.d, this.g)).b) == t5a.c) {
                    return true;
                }
                i2++;
                this = x3aVar;
            }
            x3aVar = this;
            i2++;
            this = x3aVar;
        }
        return false;
    }

    public final void d0(r5a r5aVar) {
        if (!this.V || this.W || r5aVar == this.F) {
            return;
        }
        this.W = true;
        this.X = true;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.M = 0.0f;
        qr8 qr8Var = this.k;
        ((y5a) qr8Var.b).i.post(new wz9(qr8Var, r5aVar, (byte) 11));
        this.J0 = SystemClock.elapsedRealtimeNanos();
        this.j.b("camera device switch started: from=" + this.F + ", to=" + r5aVar);
        if (e0(r5aVar)) {
            return;
        }
        if (this.n0) {
            this.u0 = r5aVar;
            this.j.b("camera switch path: waiting for DUAL_ACTIVE standby session");
            return;
        }
        n4a n4aVar = this.v;
        if (n4aVar != null) {
            r5a r5aVar2 = this.F;
            Handler handler = n4aVar.E;
            if (n4aVar.W0 && handler != null) {
                handler.post(new m59((Object) n4aVar, (Object) r5aVar2, (Object) r5aVar, (Object) handler, (byte) 11));
            }
        }
        q();
    }

    public final boolean e0(r5a r5aVar) {
        CameraDevice cameraDevice;
        CameraDevice cameraDevice2;
        CameraCaptureSession cameraCaptureSession;
        CameraCaptureSession cameraCaptureSession2;
        v3a v3aVar;
        x3a x3aVar;
        Exception exc;
        CaptureRequest.Builder v;
        if (!this.n0 || !this.p0 || !this.q0 || (cameraDevice = this.y) == null || (cameraDevice2 = this.s0) == null || (cameraCaptureSession = this.z) == null || (cameraCaptureSession2 = this.A) == null || (v3aVar = this.t0) == null || v3aVar.b != r5aVar || this.v == null) {
            return false;
        }
        this.y = cameraDevice2;
        this.s0 = cameraDevice;
        this.z = cameraCaptureSession2;
        this.A = cameraCaptureSession;
        CaptureRequest.Builder builder = this.B;
        this.B = this.C;
        this.C = builder;
        Surface surface = this.t;
        this.t = this.u;
        this.u = surface;
        this.t0 = this.F == r5a.a ? this.j0 : this.k0;
        b(v3aVar);
        this.F = r5aVar;
        boolean z = true;
        try {
            try {
                v = v(this.y, this.t, v3aVar, true, false);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                e = e;
                x3aVar = this;
            }
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            x3aVar = this;
        }
        try {
            this.B = v;
            this.z.setRepeatingRequest(v.build(), this.B1, this.n);
            v3a v3aVar2 = this.t0;
            if (v3aVar2 != null) {
                try {
                    CaptureRequest.Builder v2 = v(this.s0, this.u, v3aVar2, false, false);
                    this.C = v2;
                    this.A.setRepeatingRequest(v2.build(), this.B1, this.n);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e3) {
                    exc = e3;
                    x3aVar = this;
                    x3aVar.z("role switch request failed", exc, false);
                    return true;
                }
            }
            boolean z2 = !this.r0;
            this.r0 = z2;
            long j = this.J0;
            n4a n4aVar = this.v;
            n3a n3aVar = new n3a(this, r5aVar, j, (byte) 0);
            Handler handler = n4aVar.E;
            if (n4aVar.W0 && handler != null) {
                handler.post(new k47((Object) n4aVar, z2, (Object) n3aVar, (byte) 21));
            }
            this.p0 = true;
            this.q0 = true;
            this.X = false;
            this.W = false;
            this.Y = false;
            S();
            this.j.b("camera switch path: DUAL_ACTIVE, activeId=" + this.y.getId() + ", standbyId=" + this.s0.getId() + ", input=" + (this.r0 ? 1 : 0) + ", elapsedMs=" + y(this.J0));
            this.c.post(new l3a(this, (byte) 4));
            qr8 qr8Var = this.k;
            ((y5a) qr8Var.b).i.post(new k47((Object) qr8Var, (Object) new u3a(this.F, this.H, this.I, this.q, this.N, I()), z, (byte) 22));
            return true;
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e4) {
            e = e4;
            x3aVar = this;
            exc = e;
            x3aVar.z("role switch request failed", exc, false);
            return true;
        }
    }

    public final void f() {
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.o1);
        }
        this.x = null;
    }

    public final void f0() {
        if (this.a0) {
            this.c.setTransform(new Matrix());
            if (x() != this.F0) {
                l3a l3aVar = new l3a(this, (byte) 3);
                Handler handler = this.n;
                if (handler != null) {
                    handler.post(l3aVar);
                }
            }
        }
    }

    public final v3a g() {
        return new v3a(this.o, this.G, this.p, this.q, this.r, this.H, this.I, this.J, this.K, this.N);
    }

    public final void j(String str, Exception exc) {
        String str2;
        this.m0 = true;
        int i = 0;
        this.l0 = false;
        this.n0 = false;
        this.u0 = null;
        k();
        n();
        this.y = null;
        this.s0 = null;
        this.t0 = null;
        this.y0 = null;
        this.z0 = null;
        a4a a4aVar = this.j;
        StringBuilder p = g09.p("camera recovery: reason=", str, ", target=");
        p.append(this.E);
        p.append(", devices=");
        p.append(this.v0.size());
        p.append(", switchElapsedMs=");
        p.append(y(this.J0));
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        p.append(str2);
        a4aVar.b(p.toString());
        if (this.v0.isEmpty()) {
            this.W = false;
            if (!this.V || this.Z) {
                return;
            }
            K();
            return;
        }
        this.D0 = SystemClock.elapsedRealtimeNanos();
        ArrayList arrayList = new ArrayList(this.v0);
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l((CameraDevice) obj, 2);
        }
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
        ArrayList arrayList = this.w0;
        if (!arrayList.contains(cameraDevice)) {
            arrayList.add(cameraDevice);
        }
        if (i != 1) {
            this.D1 = i;
        }
        cameraDevice.close();
    }

    public final void m(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        this.D0 = SystemClock.elapsedRealtimeNanos();
        this.j.b("closing camera devices: count=" + arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l((CameraDevice) obj, 1);
        }
    }

    public final void n() {
        CameraCaptureSession cameraCaptureSession = this.A;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.A = null;
        }
        this.C = null;
        this.q0 = false;
    }

    public final void o() {
        r5a r5aVar = this.u0;
        if (r5aVar != null && this.n0 && this.p0 && this.q0) {
            this.u0 = null;
            if (e0(r5aVar)) {
                return;
            }
            this.W = false;
            d0(r5aVar);
        }
    }

    public final void q() {
        this.u0 = null;
        this.j.b("camera switch path: sequential".concat(this.l0 ? ", reason=standby session not ready" : ", reason=concurrent pair unavailable"));
        k();
        CameraDevice cameraDevice = this.y;
        if (cameraDevice != null) {
            this.y = null;
            this.D0 = SystemClock.elapsedRealtimeNanos();
            l(cameraDevice, 2);
        } else {
            if (this.y0 != null) {
                return;
            }
            this.W = false;
            K();
        }
    }

    public final void r() {
        CameraDevice cameraDevice = this.y;
        if (cameraDevice == null || this.s == null || this.t == null) {
            return;
        }
        try {
            this.I0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("capture session requested: recording=" + this.q + ", fpsRange=" + this.J);
            cameraDevice.createCaptureSession(Arrays.asList(this.t), this.A1, this.n);
        } catch (CameraAccessException | IllegalArgumentException e) {
            if (this.I == t5a.c) {
                A("60 fps session creation rejected", e);
            } else {
                R(e);
            }
        }
    }

    public final void s() {
        CameraDevice cameraDevice = this.y;
        CameraDevice cameraDevice2 = this.s0;
        if (!this.n0 || cameraDevice == null || cameraDevice2 == null || this.t == null || this.u == null || this.z != null || this.A != null) {
            return;
        }
        this.p0 = false;
        this.q0 = false;
        try {
            this.I0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("dual capture sessions requested: activeId=" + cameraDevice.getId() + ", standbyId=" + cameraDevice2.getId() + ", input=" + this.q + ", fpsRange=" + this.J);
            cameraDevice.createCaptureSession(Arrays.asList(this.t), this.A1, this.n);
            cameraDevice2.createCaptureSession(Arrays.asList(this.u), this.z1, this.n);
        } catch (CameraAccessException | IllegalArgumentException e) {
            z("session request failed", e, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t() {
        int i;
        short s;
        int x;
        n4a n4aVar;
        Handler handler;
        n4a n4aVar2;
        Surface surface;
        c50 c50Var;
        int i2;
        MediaCodec mediaCodec;
        boolean z;
        byte b = this.i0;
        if (b <= 0) {
            b = this.I.a;
        }
        byte b2 = b;
        MediaCodec mediaCodec2 = null;
        byte b3 = 1;
        byte b4 = 0;
        if (this.s1 == 0) {
            if (this.n0 && this.q1 != null) {
                short s2 = this.e;
                float f = s2 / 480.0f;
                i2 = (((Math.round(f * 224.0f) + (Math.round(16.0f * f) + s2)) + 15) / 16) << 4;
                short s3 = this.e;
                synchronized (z3a.class) {
                    long j = (s3 << 48) | (i2 << 32) | b2;
                    if (j == z3a.f0) {
                        z = z3a.g0;
                    } else {
                        try {
                            mediaCodec = MediaCodec.createEncoderByType("video/avc");
                        } catch (IOException | RuntimeException unused) {
                            mediaCodec = null;
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodec.getCodecInfo().getCapabilitiesForType("video/avc").getVideoCapabilities();
                            z = videoCapabilities.isSizeSupported(s3, i2) && videoCapabilities.areSizeAndRateSupported(s3, i2, (double) b2);
                            z3a.g0 = z;
                            z3a.f0 = j;
                            mediaCodec.release();
                        } catch (IOException | RuntimeException unused2) {
                            if (mediaCodec != null) {
                                mediaCodec.release();
                            }
                            z = false;
                            if (!z) {
                            }
                            this.s1 = i2;
                            r4a r4aVar = this.D;
                            long j2 = this.L;
                            short s4 = this.e;
                            int i3 = this.s1;
                            i = this.s1;
                            s = this.e;
                            int i4 = this.f;
                            byte b5 = 2;
                            if (i > s) {
                            }
                            int i5 = i4;
                            a4a a4aVar = this.j;
                            qr8 qr8Var = this.k;
                            Objects.requireNonNull(qr8Var);
                            o3a o3aVar = new o3a(qr8Var, b4);
                            qr8 qr8Var2 = this.k;
                            Objects.requireNonNull(qr8Var2);
                            z3a z3aVar = new z3a(r4aVar, j2, s4, i3, i5, b2, a4aVar, o3aVar, new o3a(qr8Var2, b3));
                            this.w = z3aVar;
                            Surface l = z3aVar.l();
                            Size size = this.q;
                            Surface surface2 = this.s;
                            boolean z2 = this.n0;
                            short s5 = this.e;
                            int i6 = this.r;
                            boolean E = E(this.p);
                            boolean z3 = this.i;
                            a4a a4aVar2 = this.j;
                            z3a z3aVar2 = this.w;
                            qr8 qr8Var3 = this.k;
                            Objects.requireNonNull(qr8Var3);
                            n4a n4aVar3 = new n4a(size, l, surface2, z2, s5, i6, E, z3, a4aVar2, z3aVar2, new o3a(qr8Var3, b5));
                            this.v = n4aVar3;
                            n4aVar3.Z0 = new l3a(this, (byte) 5);
                            x = x();
                            this.F0 = x;
                            n4aVar = this.v;
                            n4aVar.X0 = x;
                            handler = n4aVar.E;
                            if (n4aVar.W0) {
                                handler.post(new jr7((Object) n4aVar, x, (byte) 19));
                            }
                            if (this.q1 != null) {
                                z3a z3aVar3 = this.w;
                                c50Var.j();
                                n4a n4aVar4 = this.v;
                                int i7 = this.s1;
                                c4a c4aVar = this.q1;
                                c50 c50Var2 = this.r1;
                                Objects.requireNonNull(z3aVar3);
                                p3a p3aVar = new p3a(z3aVar3, (byte) 0);
                                short s6 = n4aVar4.q;
                                n4aVar4.Q = s6;
                                n4aVar4.R = i7;
                                n4aVar4.h1 = i7 <= s6;
                                n4aVar4.e1 = c4aVar;
                                n4aVar4.f1 = c50Var2;
                                n4aVar4.g1 = p3aVar;
                            }
                            this.v.j0 = this.t1;
                            this.v.a2 = this.u1;
                            long j3 = this.L;
                            n4a n4aVar5 = this.v;
                            int M = an.M(56.0f);
                            d32 d32Var = new d32((Object) this, j3, (byte) 11);
                            n4aVar5.b = M;
                            n4aVar5.a = d32Var;
                            n4a n4aVar6 = this.v;
                            if (this.L != 0) {
                            }
                            n4aVar6.getClass();
                            n4aVar6.e0 = r2 ? -1L : 0L;
                            n4aVar2 = this.v;
                            if (!n4aVar2.W0) {
                            }
                            this.t = n4aVar2.G;
                            if (this.n0) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            mediaCodec2 = mediaCodec;
                            if (mediaCodec2 != null) {
                                mediaCodec2.release();
                            }
                            throw th;
                        }
                    }
                }
                if (!z) {
                    this.j.b("packed frame unsupported by the encoder: " + ((int) this.e) + "x" + i2);
                }
                this.s1 = i2;
            }
            i2 = this.e;
            this.s1 = i2;
        }
        r4a r4aVar2 = this.D;
        long j22 = this.L;
        short s42 = this.e;
        int i32 = this.s1;
        i = this.s1;
        s = this.e;
        int i42 = this.f;
        byte b52 = 2;
        if (i > s) {
            i42 = (i42 * 3) / 2;
        }
        int i52 = i42;
        a4a a4aVar3 = this.j;
        qr8 qr8Var4 = this.k;
        Objects.requireNonNull(qr8Var4);
        o3a o3aVar2 = new o3a(qr8Var4, b4);
        qr8 qr8Var22 = this.k;
        Objects.requireNonNull(qr8Var22);
        z3a z3aVar4 = new z3a(r4aVar2, j22, s42, i32, i52, b2, a4aVar3, o3aVar2, new o3a(qr8Var22, b3));
        this.w = z3aVar4;
        Surface l2 = z3aVar4.l();
        Size size2 = this.q;
        Surface surface22 = this.s;
        boolean z22 = this.n0;
        short s52 = this.e;
        int i62 = this.r;
        boolean E2 = E(this.p);
        boolean z32 = this.i;
        a4a a4aVar22 = this.j;
        z3a z3aVar22 = this.w;
        qr8 qr8Var32 = this.k;
        Objects.requireNonNull(qr8Var32);
        n4a n4aVar32 = new n4a(size2, l2, surface22, z22, s52, i62, E2, z32, a4aVar22, z3aVar22, new o3a(qr8Var32, b52));
        this.v = n4aVar32;
        n4aVar32.Z0 = new l3a(this, (byte) 5);
        x = x();
        this.F0 = x;
        n4aVar = this.v;
        n4aVar.X0 = x;
        handler = n4aVar.E;
        if (n4aVar.W0 && handler != null) {
            handler.post(new jr7((Object) n4aVar, x, (byte) 19));
        }
        if (this.q1 != null && (c50Var = this.r1) != null) {
            z3a z3aVar32 = this.w;
            c50Var.j();
            n4a n4aVar42 = this.v;
            int i72 = this.s1;
            c4a c4aVar2 = this.q1;
            c50 c50Var22 = this.r1;
            Objects.requireNonNull(z3aVar32);
            p3a p3aVar2 = new p3a(z3aVar32, (byte) 0);
            short s62 = n4aVar42.q;
            n4aVar42.Q = s62;
            n4aVar42.R = i72;
            n4aVar42.h1 = i72 <= s62;
            n4aVar42.e1 = c4aVar2;
            n4aVar42.f1 = c50Var22;
            n4aVar42.g1 = p3aVar2;
        }
        this.v.j0 = this.t1;
        this.v.a2 = this.u1;
        long j32 = this.L;
        n4a n4aVar52 = this.v;
        int M2 = an.M(56.0f);
        d32 d32Var2 = new d32((Object) this, j32, (byte) 11);
        n4aVar52.b = M2;
        n4aVar52.a = d32Var2;
        n4a n4aVar62 = this.v;
        boolean z4 = this.L != 0;
        n4aVar62.getClass();
        n4aVar62.e0 = z4 ? -1L : 0L;
        n4aVar2 = this.v;
        if (!n4aVar2.W0) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            HandlerThread handlerThread = new HandlerThread("RoundVideoGlProcessor");
            n4aVar2.D = handlerThread;
            handlerThread.start();
            n4aVar2.V0 = System.nanoTime();
            a4a a4aVar4 = n4aVar2.s;
            StringBuilder sb = new StringBuilder("GL processor start requested: input=");
            sb.append(n4aVar2.k);
            sb.append(", crop=");
            sb.append(n4aVar2.t);
            sb.append(", output=");
            sb.append((int) n4aVar2.q);
            sb.append("x");
            sb.append((int) n4aVar2.q);
            sb.append(", filter=");
            sb.append(n4aVar2.t == n4aVar2.q ? "NEAREST" : "LINEAR");
            sb.append(", composition=");
            sb.append(n4aVar2.r);
            sb.append(", dualInput=");
            sb.append(n4aVar2.p);
            sb.append(", glPreview=");
            sb.append(n4aVar2.o != null);
            a4aVar4.b(sb.toString());
            Handler handler2 = new Handler(n4aVar2.D.getLooper());
            n4aVar2.E = handler2;
            handler2.post(new wz9(n4aVar2, countDownLatch, (byte) 9));
            try {
                countDownLatch.await();
                if (n4aVar2.c1 != null) {
                    RuntimeException runtimeException = n4aVar2.c1;
                    n4aVar2.c1 = null;
                    n4aVar2.F();
                    throw runtimeException;
                }
                n4aVar2.E.post(new j4a(n4aVar2, b4));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                n4aVar2.F();
                av3.e("GL initialization was interrupted", e);
                return;
            }
        }
        this.t = n4aVar2.G;
        if (this.n0) {
            this.u = null;
            return;
        }
        r5a r5aVar = this.G;
        r5a r5aVar2 = r5a.a;
        v3a v3aVar = (r5aVar == r5aVar2 ? r5a.b : r5aVar2) == r5aVar2 ? this.j0 : this.k0;
        if (v3aVar == null) {
            ujd.b("Secondary camera selection is unavailable");
            return;
        }
        n4a n4aVar7 = this.v;
        Size size3 = v3aVar.d;
        int i8 = v3aVar.e;
        boolean E3 = E(v3aVar.c);
        Handler handler3 = n4aVar7.E;
        if (n4aVar7.W0 && n4aVar7.p && handler3 != null) {
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
            handler3.post(new l4a(n4aVar7, size3, i8, E3, runtimeExceptionArr, countDownLatch2, (byte) 0));
            try {
                countDownLatch2.await();
                RuntimeException runtimeException2 = runtimeExceptionArr[0];
                if (runtimeException2 != null) {
                    throw runtimeException2;
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                av3.e("Secondary input update was interrupted", e2);
                return;
            }
        }
        n4a n4aVar8 = this.v;
        if (!n4aVar8.p || (surface = n4aVar8.I) == null) {
            ujd.b("Secondary GL camera surface is unavailable");
        } else {
            this.u = surface;
        }
    }

    public final void u() {
        try {
            t();
        } catch (IOException | RuntimeException e) {
            if (!this.n0) {
                throw e;
            }
            this.j.b("camera dual-active fallback: reason=GL pipeline initialization failed, error=" + e);
            n4a n4aVar = this.v;
            if (n4aVar != null) {
                n4aVar.F();
                this.v = null;
            }
            z3a z3aVar = this.w;
            if (z3aVar != null) {
                z3aVar.w();
                this.w = null;
            }
            this.t = null;
            this.u = null;
            this.n0 = false;
            this.l0 = false;
            this.m0 = true;
            if (this.L == 0) {
                this.s1 = 0;
            }
            t();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CaptureRequest.Builder v(CameraDevice cameraDevice, Surface surface, v3a v3aVar, boolean z, boolean z2) {
        v3a v3aVar2;
        CameraCharacteristics cameraCharacteristics;
        CameraCharacteristics.Key key;
        Range range;
        CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(3);
        createCaptureRequest.addTarget(surface);
        createCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
        createCaptureRequest.set(CaptureRequest.CONTROL_CAPTURE_INTENT, 3);
        CameraCharacteristics cameraCharacteristics2 = v3aVar.c;
        if (p(cameraCharacteristics2 == null ? null : (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES), 3)) {
            createCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 3);
        }
        Range range2 = v3aVar.h;
        if (range2 != null) {
            createCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range2);
            if (z2) {
                this.j.b("capture FPS range selected: " + v3aVar.h + ", cameraId=" + v3aVar.a + ", active=" + z);
            }
        }
        if (z) {
            float z3 = this.n0 ? 1.0f : jl4.z(this.N, 1.0f, this.M, 1.0f);
            if (Build.VERSION.SDK_INT >= 30) {
                CameraCharacteristics cameraCharacteristics3 = this.p;
                if (cameraCharacteristics3 == null) {
                    range = null;
                } else {
                    key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
                    range = (Range) cameraCharacteristics3.get(key);
                }
                if (range != null) {
                    createCaptureRequest.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(Math.max(((Float) range.getLower()).floatValue(), Math.min(((Float) range.getUpper()).floatValue(), z3))));
                    boolean z4 = !this.O && I();
                    cameraCharacteristics = this.p;
                    if (p(cameraCharacteristics != null ? (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES) : null, 1)) {
                        createCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
                    }
                    CaptureRequest.Key key2 = CaptureRequest.FLASH_MODE;
                    createCaptureRequest.set(key2, Integer.valueOf(z4 ? 2 : 0));
                    if (this.Q) {
                        this.j.b("torch request configured: requested=" + this.O + ", applied=" + z4 + ", aeMode=" + createCaptureRequest.get(CaptureRequest.CONTROL_AE_MODE) + ", flashMode=" + createCaptureRequest.get(key2) + ", cameraId=" + this.o);
                    }
                }
            }
            CameraCharacteristics cameraCharacteristics4 = this.p;
            Rect rect = cameraCharacteristics4 == null ? null : (Rect) cameraCharacteristics4.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            if (rect != null) {
                int e = dd9.e(rect.width(), z3, 1);
                int e2 = dd9.e(rect.height(), z3, 1);
                int centerX = rect.centerX() - (e / 2);
                int centerY = rect.centerY() - (e2 / 2);
                this.l.set(centerX, centerY, e + centerX, e2 + centerY);
                createCaptureRequest.set(CaptureRequest.SCALER_CROP_REGION, this.l);
            }
            if (this.O) {
            }
            cameraCharacteristics = this.p;
            if (p(cameraCharacteristics != null ? (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES) : null, 1)) {
            }
            CaptureRequest.Key key22 = CaptureRequest.FLASH_MODE;
            createCaptureRequest.set(key22, Integer.valueOf(z4 ? 2 : 0));
            if (this.Q) {
            }
        } else {
            if (p((int[]) v3aVar.c.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES), 1)) {
                createCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
            }
            CaptureRequest.Key key3 = CaptureRequest.FLASH_MODE;
            if (this.P && v3aVar == (v3aVar2 = this.t0) && v3aVar2 != null && v3aVar2.b == r5a.b && D(v3aVar2.c)) {
                r9 = 2;
            }
            createCaptureRequest.set(key3, Integer.valueOf(r9));
        }
        int i = this.T + 1;
        this.T = i;
        createCaptureRequest.setTag(Integer.valueOf(i));
        if (this.Q) {
            this.U = this.T;
        }
        return createCaptureRequest;
    }

    public final void w(String str, Exception exc, int i) {
        String str2;
        this.m0 = true;
        this.l0 = false;
        this.n0 = false;
        a4a a4aVar = this.j;
        StringBuilder l = w50.l("camera dual-active disabled: reason=", str);
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        l.append(str2);
        a4aVar.b(l.toString());
        n();
        CameraDevice cameraDevice = this.s0;
        this.s0 = null;
        this.t0 = null;
        this.z0 = null;
        if (cameraDevice != null && cameraDevice != this.y) {
            l(cameraDevice, i);
        } else if (i == 5) {
            a();
        }
    }

    public final int x() {
        Display display = this.c.getDisplay();
        if (display == null) {
            return 0;
        }
        int rotation = display.getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return q28.J2;
        }
        if (rotation != 3) {
            return 0;
        }
        return q28.s4;
    }

    public final void z(String str, Exception exc, boolean z) {
        String str2;
        if (this.n0) {
            a4a a4aVar = this.j;
            StringBuilder sb = new StringBuilder("camera dual-active fallback: reason=");
            sb.append(str);
            sb.append(", keepActive=");
            sb.append(z);
            if (exc == null) {
                str2 = "";
            } else {
                str2 = ", error=" + exc;
            }
            sb.append(str2);
            a4aVar.b(sb.toString());
            boolean z2 = false;
            this.n0 = false;
            this.l0 = false;
            this.m0 = true;
            this.p0 = false;
            this.q0 = false;
            if (!z || this.z == null) {
                j("DUAL_ACTIVE ".concat(str), exc);
                return;
            }
            n();
            CameraDevice cameraDevice = this.s0;
            this.s0 = null;
            this.t0 = null;
            if (this.W && this.u0 != null) {
                z2 = true;
            }
            if (cameraDevice != null) {
                l(cameraDevice, z2 ? 4 : 1);
            } else if (z2) {
                q();
            }
        }
    }
}
