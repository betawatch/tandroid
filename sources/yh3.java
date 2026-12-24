// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yh3 {
    public static final zq9 r;
    public final vcc a;
    public final tcc b;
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
    public final f16 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        bw4 bw4Var = b16.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        ljf.a(6, objArr);
        r = b16.o(6, objArr);
    }

    public yh3(xh0 xh0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new vcc();
        this.b = new tcc();
        this.c = xh0Var;
        this.d = ayc.X(i);
        this.e = ayc.X(i2);
        this.f = ayc.X(i3);
        this.g = ayc.X(i4);
        this.h = ayc.X(i5);
        this.i = ayc.X(i6);
        this.j = ayc.X(i7);
        this.k = ayc.X(i8);
        this.l = -1;
        this.m = z;
        this.n = ayc.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = f16.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        alf.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(jx8 jx8Var) {
        int i;
        xh3 xh3Var = (xh3) this.p.get(jx8Var);
        xh3Var.getClass();
        synchronized (xh3Var) {
            i = xh3Var.d;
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
    public final boolean c(nn6 nn6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        jx8 jx8Var = nn6Var.a;
        xh3 xh3Var = (xh3) this.p.get(jx8Var);
        xh3Var.getClass();
        int b = b(jx8Var);
        xh3 xh3Var2 = (xh3) this.p.get(jx8Var);
        xh3Var2.getClass();
        boolean z4 = b >= xh3Var2.c;
        if (jx8Var.equals(jx8.c)) {
            return !z4;
        }
        wcc wccVar = nn6Var.b;
        n67 n67Var = wccVar.m(wccVar.g(nn6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (n67Var != null) {
            String scheme = n67Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || r.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = nn6Var.e;
                if (f > 1.0f) {
                    j = Math.min(ayc.F(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = nn6Var.d;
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
                            xh3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                j3e.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!xh3Var.b && nn6Var.d < 500000) {
                                j3e.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        xh3Var.b = z3;
                        if (!z3) {
                            j3e.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!xh3Var.b) {
                            j3e.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    xh3Var.b = z3;
                    if (!z3) {
                    }
                    if (!xh3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    xh3Var.b = false;
                }
                return xh3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = nn6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = nn6Var.d;
        if (j3 >= max) {
        }
        return xh3Var.b;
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
                i += ((xh3) it.next()).c;
            }
            xh0Var.C(i);
        }
    }
}
