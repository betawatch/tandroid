// default package

import android.os.Looper;
import java.util.Locale;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class whd {
    public static final Object i = new Object();
    public final hg6 a;
    public final int b;
    public final String c;
    public hhd g;
    public mpa h;
    public long e = -1;
    public long f = 0;
    public final tb9 d = new tb9(Looper.getMainLooper(), (byte) 3);

    public whd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new hg6("RequestTracker", str);
    }

    public final void a(long j, hhd hhdVar) {
        hhd hhdVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            hhdVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = hhdVar;
            this.f = currentTimeMillis;
        }
        if (hhdVar2 != null) {
            hhdVar2.t0(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            mpa mpaVar = this.h;
            if (mpaVar != null) {
                this.d.removeCallbacks(mpaVar);
            }
            mpa mpaVar2 = new mpa((Object) this, (byte) 27);
            this.h = mpaVar2;
            this.d.postDelayed(mpaVar2, this.b);
        }
    }

    public final void b(long j, int i2, tgd tgdVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, tgdVar, "request " + j + " completed");
            }
        }
    }

    public final boolean c(long j) {
        boolean z;
        synchronized (i) {
            long j2 = this.e;
            z = false;
            if (j2 != -1 && j2 == j) {
                z = true;
            }
        }
        return z;
    }

    public final boolean d() {
        boolean z;
        synchronized (i) {
            z = this.e != -1;
        }
        return z;
    }

    public final void e(int i2, tgd tgdVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                hhd hhdVar = this.g;
                hze.h(hhdVar);
                hhdVar.b0(this.c, this.e, i2, tgdVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                try {
                    mpa mpaVar = this.h;
                    if (mpaVar != null) {
                        this.d.removeCallbacks(mpaVar);
                        this.h = null;
                    }
                } finally {
                }
            }
        }
    }

    public final boolean f(int i2) {
        synchronized (i) {
            if (!d()) {
                return false;
            }
            Locale locale = Locale.ROOT;
            e(i2, null, "clearing request " + this.e);
            return true;
        }
    }
}
