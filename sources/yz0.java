// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yz0 implements jx7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public yz0(long j, int i) {
        a7i.q(((vk) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    public final tc4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        tc4 tc4Var = (tc4) this.c;
        return new tc4(tc4Var.a, tc4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((k60) ((db3) this.d).r).getClass();
            synchronized (i60.s) {
                z = i60.u > 0;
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

    @Override // jx7
    public final long f(ec3 ec3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    @Override // jx7
    public final a3a h() {
        a7i.q(this.a != -1);
        return new ke0((mm4) this.c, this.a, (byte) 1);
    }

    @Override // jx7
    public final void v(long j) {
        long[] jArr = (long[]) ((nw3) this.d).b;
        this.b = jArr[pjf.f(jArr, j, true)];
    }

    public /* synthetic */ yz0(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public yz0(db3 db3Var) {
        this.d = db3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
