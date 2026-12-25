// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wh3 {
    public static final zp9 r;
    public final kbc a;
    public final ibc b;
    public final xh0 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final int l;
    public final boolean m;
    public final long n;
    public final b16 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        zv4 zv4Var = x06.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        fif.a(6, objArr);
        r = x06.o(6, objArr);
    }

    public wh3(xh0 xh0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
        a(i5, 0, "bufferForPlaybackMs", "0");
        a(i6, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        a(i7, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i8, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        a(i, i5, "minBufferMs", "bufferForPlaybackMs");
        a(i2, i6, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        a(i, i7, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i2, i8, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        a(i3, i, "maxBufferMs", "minBufferMs");
        a(i4, i2, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.a = new kbc();
        this.b = new ibc();
        this.c = xh0Var;
        this.d = swc.X(i);
        this.e = swc.X(i2);
        this.f = swc.X(i3);
        this.g = swc.X(i4);
        this.h = swc.X(i5);
        this.i = swc.X(i6);
        this.j = swc.X(i7);
        this.k = swc.X(i8);
        this.l = -1;
        this.m = z;
        this.n = swc.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = b16.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        tjf.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(jw8 jw8Var) {
        int i;
        vh3 vh3Var = (vh3) this.p.get(jw8Var);
        vh3Var.getClass();
        synchronized (vh3Var) {
            i = vh3Var.d;
        }
        this.c.getClass();
        return i << 16;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(kn6 kn6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        jw8 jw8Var = kn6Var.a;
        vh3 vh3Var = (vh3) this.p.get(jw8Var);
        vh3Var.getClass();
        int b = b(jw8Var);
        vh3 vh3Var2 = (vh3) this.p.get(jw8Var);
        vh3Var2.getClass();
        boolean z4 = b >= vh3Var2.c;
        if (jw8Var.equals(jw8.c)) {
            return !z4;
        }
        lbc lbcVar = kn6Var.b;
        y57 y57Var = lbcVar.m(lbcVar.g(kn6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (y57Var != null) {
            String scheme = y57Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || r.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = kn6Var.e;
                if (f > 1.0f) {
                    j = Math.min(swc.F(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = kn6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.m : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        xh0 xh0Var = this.c;
                        synchronized (xh0Var) {
                            i = xh0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            vh3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                b2e.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!vh3Var.b && kn6Var.d < 500000) {
                                b2e.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        vh3Var.b = z3;
                        if (!z3) {
                            b2e.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!vh3Var.b) {
                            b2e.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    vh3Var.b = z3;
                    if (!z3) {
                    }
                    if (!vh3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    vh3Var.b = false;
                }
                return vh3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = kn6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = kn6Var.d;
        if (j3 >= max) {
        }
        return vh3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.p.isEmpty();
        xh0 xh0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (xh0Var) {
                xh0Var.C(0);
            }
        } else {
            Iterator it = this.p.values().iterator();
            while (it.hasNext()) {
                i += ((vh3) it.next()).c;
            }
            xh0Var.C(i);
        }
    }
}
