// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xmc {
    public final fj2 a;
    public final rmc b;
    public final vz0 c = new vz0();
    public final ar d = new ar();
    public final ar e = new ar();
    public final qw4 f;
    public final smc g;
    public final dn4 h;
    public long i;
    public long j;
    public long k;
    public foc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public xmc(fj2 fj2Var, rmc rmcVar, smc smcVar, dn4 dn4Var) {
        this.a = fj2Var;
        this.b = rmcVar;
        this.g = smcVar;
        this.h = dn4Var;
        qw4 qw4Var = new qw4();
        qw4Var.a = 0;
        qw4Var.b = -1;
        qw4Var.c = 0;
        qw4Var.e = new long[16];
        qw4Var.d = 15;
        this.f = qw4Var;
        this.i = -9223372036854775807L;
        this.l = foc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final fj2 fj2Var = this.a;
        vf3 vf3Var = (vf3) fj2Var.c;
        while (true) {
            qw4 qw4Var = this.f;
            int i = qw4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                ka5.n();
                return;
            }
            long j3 = ((long[]) qw4Var.e)[qw4Var.a];
            Long l = (Long) this.e.m(j3);
            rmc rmcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                rmcVar.e(2);
            }
            dn4 dn4Var = this.h;
            dn4Var.b(1000 * j3);
            long j4 = this.m;
            long a = dn4Var.a();
            long j5 = dn4Var.h;
            rmc rmcVar2 = this.b;
            vz0 vz0Var = this.c;
            int a2 = rmcVar2.a(j3, j, j2, j4, false, false, a, j5, vz0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, vz0Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = qw4Var.i();
                foc focVar = (foc) this.d.m(i2);
                if (focVar != null && !focVar.equals(foc.d) && !focVar.equals(this.l)) {
                    this.l = focVar;
                    nr4 nr4Var = new nr4();
                    nr4Var.z = focVar.a;
                    nr4Var.A = focVar.b;
                    nr4Var.s = al7.n("video/raw");
                    fj2Var.b = new or4(nr4Var);
                    vf3Var.j.execute(new dx2(fj2Var, focVar, (byte) 28));
                }
                long nanoTime = z ? System.nanoTime() : vz0Var.b;
                r14 = rmcVar.e == 3 ? (byte) 0 : (byte) 1;
                rmcVar.e = 3;
                rmcVar.k.getClass();
                rmcVar.g = dkc.T(SystemClock.elapsedRealtime());
                if (r14 != 0 && vf3Var.f != null) {
                    vf3Var.j.execute(new Runnable() { // from class: uf3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            fj2 fj2Var2 = fj2Var;
                            switch (b2) {
                                case 0:
                                    ((vf3) fj2Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((vf3) fj2Var2.c).i.w();
                                    break;
                            }
                        }
                    });
                }
                or4 or4Var = (or4) fj2Var.b;
                vf3Var.k.b(i2, nanoTime, or4Var == null ? new or4(new nr4()) : or4Var, null);
                pr6 pr6Var = (pr6) vf3Var.d.remove();
                pr6Var.c.S0(pr6Var.a, pr6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                qw4Var.i();
                vf3Var.j.execute(new Runnable() { // from class: uf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        fj2 fj2Var2 = fj2Var;
                        switch (b2) {
                            case 0:
                                ((vf3) fj2Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((vf3) fj2Var2.c).i.w();
                                break;
                        }
                    }
                });
                pr6 pr6Var2 = (pr6) vf3Var.d.remove();
                sr6 sr6Var = pr6Var2.c;
                ar6 ar6Var = pr6Var2.a;
                int i3 = pr6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                ar6Var.c(i3);
                Trace.endSection();
                sr6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    fpb.c(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
