// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class we3 {
    public static final gj9 r;
    public final cqe a;
    public final aqe b;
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
    public final jv5 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        yr4 yr4Var = fv5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        fxh.a(6, objArr);
        r = fv5.o(6, objArr);
    }

    public we3(bh0 bh0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new cqe();
        this.b = new aqe();
        this.c = bh0Var;
        this.d = lbf.X(i);
        this.e = lbf.X(i2);
        this.f = lbf.X(i3);
        this.g = lbf.X(i4);
        this.h = lbf.X(i5);
        this.i = lbf.X(i6);
        this.j = lbf.X(i7);
        this.k = lbf.X(i8);
        this.l = -1;
        this.m = z;
        this.n = lbf.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = jv5.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        wyh.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(mq8 mq8Var) {
        int i;
        ve3 ve3Var = (ve3) this.p.get(mq8Var);
        ve3Var.getClass();
        synchronized (ve3Var) {
            i = ve3Var.d;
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
    public final boolean c(eh6 eh6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        mq8 mq8Var = eh6Var.a;
        ve3 ve3Var = (ve3) this.p.get(mq8Var);
        ve3Var.getClass();
        int b = b(mq8Var);
        ve3 ve3Var2 = (ve3) this.p.get(mq8Var);
        ve3Var2.getClass();
        boolean z4 = b >= ve3Var2.c;
        if (mq8Var.equals(mq8.c)) {
            return !z4;
        }
        dqe dqeVar = eh6Var.b;
        p07 p07Var = dqeVar.m(dqeVar.g(eh6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (p07Var != null) {
            String scheme = p07Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || r.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = eh6Var.e;
                if (f > 1.0f) {
                    j = Math.min(lbf.F(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = eh6Var.d;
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
                            ve3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                tgg.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!ve3Var.b && eh6Var.d < 500000) {
                                tgg.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        ve3Var.b = z3;
                        if (!z3) {
                            tgg.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!ve3Var.b) {
                            tgg.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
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
        f = eh6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = eh6Var.d;
        if (j3 >= max) {
        }
        return ve3Var.b;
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
                i += ((ve3) it.next()).c;
            }
            bh0Var.C(i);
        }
    }
}
