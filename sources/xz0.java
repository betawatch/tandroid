// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xz0 implements zx7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public xz0(long j, int i) {
        u4f.p(((bk) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // zx7
    public final c6a C() {
        u4f.p(this.a != -1);
        return new td0((kn4) this.c, this.a, (byte) 1);
    }

    public final ld4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        ld4 ld4Var = (ld4) this.c;
        return new ld4(ld4Var.a, ld4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((p50) ((nc3) this.d).r).getClass();
            synchronized (n50.s) {
                z = n50.u > 0;
            }
            if (!z) {
                this.a = 200 + elapsedRealtime;
            }
        }
        long j = this.a;
        if (j == -9223372036854775807L || elapsedRealtime < j) {
            this.b = elapsedRealtime + 50;
            return;
        }
        Exception exc2 = (Exception) this.c;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = (Exception) this.c;
        this.c = null;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
        throw exc3;
    }

    @Override // zx7
    public final long o(hd3 hd3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    @Override // zx7
    public final void o0(long j) {
        long[] jArr = (long[]) ((e27) this.d).b;
        this.b = jArr[dkc.f(jArr, j, true)];
    }

    public /* synthetic */ xz0(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public xz0(nc3 nc3Var) {
        this.d = nc3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
