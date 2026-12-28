// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ve3 {
    public static final oh9 r;
    public final bne a;
    public final zme b;
    public final bh0 c;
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
    public final hv5 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        xr4 xr4Var = dv5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        oth.a(6, objArr);
        r = dv5.o(6, objArr);
    }

    public ve3(bh0 bh0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new bne();
        this.b = new zme();
        this.c = bh0Var;
        this.d = t7f.X(i);
        this.e = t7f.X(i2);
        this.f = t7f.X(i3);
        this.g = t7f.X(i4);
        this.h = t7f.X(i5);
        this.i = t7f.X(i6);
        this.j = t7f.X(i7);
        this.k = t7f.X(i8);
        this.l = -1;
        this.m = z;
        this.n = t7f.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = hv5.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        evh.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(uo8 uo8Var) {
        int i;
        ue3 ue3Var = (ue3) this.p.get(uo8Var);
        ue3Var.getClass();
        synchronized (ue3Var) {
            i = ue3Var.d;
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
    public final boolean c(ah6 ah6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        uo8 uo8Var = ah6Var.a;
        ue3 ue3Var = (ue3) this.p.get(uo8Var);
        ue3Var.getClass();
        int b = b(uo8Var);
        ue3 ue3Var2 = (ue3) this.p.get(uo8Var);
        ue3Var2.getClass();
        boolean z4 = b >= ue3Var2.c;
        if (uo8Var.equals(uo8.c)) {
            return !z4;
        }
        cne cneVar = ah6Var.b;
        iz6 iz6Var = cneVar.m(cneVar.g(ah6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (iz6Var != null) {
            String scheme = iz6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || r.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = ah6Var.e;
                if (f > 1.0f) {
                    j = Math.min(t7f.F(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = ah6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.m : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        bh0 bh0Var = this.c;
                        synchronized (bh0Var) {
                            i = bh0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            ue3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                cdg.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!ue3Var.b && ah6Var.d < 500000) {
                                cdg.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        ue3Var.b = z3;
                        if (!z3) {
                            cdg.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!ue3Var.b) {
                            cdg.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    ue3Var.b = z3;
                    if (!z3) {
                    }
                    if (!ue3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    ue3Var.b = false;
                }
                return ue3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = ah6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = ah6Var.d;
        if (j3 >= max) {
        }
        return ue3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.p.isEmpty();
        bh0 bh0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (bh0Var) {
                bh0Var.C(0);
            }
        } else {
            Iterator it = this.p.values().iterator();
            while (it.hasNext()) {
                i += ((ue3) it.next()).c;
            }
            bh0Var.C(i);
        }
    }
}
