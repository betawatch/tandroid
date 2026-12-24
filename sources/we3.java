// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class we3 {
    public static final gk9 q;
    public final x4c a;
    public final v4c b;
    public final lg0 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final long m;
    public final pv5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        jv5 jv5Var = lv5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        j9f.a(6, objArr);
        q = lv5.o(6, objArr);
    }

    public we3(lg0 lg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new x4c();
        this.b = new v4c();
        this.c = lg0Var;
        this.d = spc.T(i);
        this.e = spc.T(i2);
        this.f = spc.T(i3);
        this.g = spc.T(i4);
        this.h = spc.T(i5);
        this.i = spc.T(i6);
        this.j = spc.T(i7);
        this.k = spc.T(i8);
        this.l = z;
        this.m = spc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = pv5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        vaf.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(vq8 vq8Var) {
        int i;
        ve3 ve3Var = (ve3) this.o.get(vq8Var);
        ve3Var.getClass();
        synchronized (ve3Var) {
            i = ve3Var.d;
        }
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
    public final boolean c(mh6 mh6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        vq8 vq8Var = mh6Var.a;
        ve3 ve3Var = (ve3) this.o.get(vq8Var);
        ve3Var.getClass();
        int b = b(vq8Var);
        ve3 ve3Var2 = (ve3) this.o.get(vq8Var);
        ve3Var2.getClass();
        boolean z4 = b >= ve3Var2.c;
        if (vq8Var.equals(vq8.c)) {
            return !z4;
        }
        y4c y4cVar = mh6Var.b;
        k07 k07Var = y4cVar.m(y4cVar.g(mh6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (k07Var != null) {
            String scheme = k07Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = mh6Var.e;
                if (f > 1.0f) {
                    j = Math.min(spc.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = mh6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.l : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        lg0 lg0Var = this.c;
                        synchronized (lg0Var) {
                            i = lg0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            ve3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                rtd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!ve3Var.b && mh6Var.d < 500000) {
                                rtd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        ve3Var.b = z3;
                        if (!z3) {
                            rtd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!ve3Var.b) {
                            rtd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    ve3Var.b = z3;
                    if (!z3) {
                    }
                    if (!ve3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    ve3Var.b = false;
                }
                return ve3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = mh6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = mh6Var.d;
        if (j3 >= max) {
        }
        return ve3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        lg0 lg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (lg0Var) {
                lg0Var.C(0);
            }
        } else {
            Iterator it = this.o.values().iterator();
            while (it.hasNext()) {
                i += ((ve3) it.next()).c;
            }
            lg0Var.C(i);
        }
    }
}
