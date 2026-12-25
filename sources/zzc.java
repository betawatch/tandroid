// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zzc {
    public final la7 a;
    public final tzc b;
    public final uzc g;
    public final ts4 h;
    public long m;
    public final n11 c = new n11();
    public final js d = new js();
    public final js e = new js();
    public final q25 f = new q25(16);
    public long i = -9223372036854775807L;
    public a2d l = a2d.d;
    public long j = -9223372036854775807L;
    public long k = -9223372036854775807L;

    public zzc(la7 la7Var, tzc tzcVar, uzc uzcVar, ts4 ts4Var) {
        this.a = la7Var;
        this.b = tzcVar;
        this.g = uzcVar;
        this.h = ts4Var;
    }

    public final void a(long j, long j2) {
        final la7 la7Var = this.a;
        ck3 ck3Var = (ck3) la7Var.c;
        while (true) {
            q25 q25Var = this.f;
            if (q25Var.c == 0) {
                return;
            }
            long f = q25Var.f();
            Long l = (Long) this.e.n(f);
            tzc tzcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                tzcVar.e(2);
            }
            ts4 ts4Var = this.h;
            ts4Var.b(1000 * f);
            long j3 = this.m;
            long a = ts4Var.a();
            long j4 = ts4Var.h;
            tzc tzcVar2 = this.b;
            n11 n11Var = this.c;
            int a2 = tzcVar2.a(f, j, j2, j3, false, false, a, j4, n11Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(f, n11Var.a);
            }
            if (a2 == 0 || a2 == 1) {
                this.j = f;
                final byte b = 0;
                boolean z = a2 == 0;
                long k = q25Var.k();
                a2d a2dVar = (a2d) this.d.n(k);
                if (a2dVar != null && !a2dVar.equals(a2d.d) && !a2dVar.equals(this.l)) {
                    this.l = a2dVar;
                    fx4 fx4Var = new fx4();
                    fx4Var.z = a2dVar.a;
                    fx4Var.A = a2dVar.b;
                    fx4Var.s = lt7.n("video/raw");
                    la7Var.b = new gx4(fx4Var);
                    ck3Var.j.execute(new bk3(la7Var, a2dVar, (byte) 0));
                }
                long nanoTime = z ? System.nanoTime() : n11Var.b;
                r12 = tzcVar.e == 3 ? (byte) 0 : (byte) 1;
                tzcVar.e = 3;
                tzcVar.k.getClass();
                tzcVar.g = swc.X(SystemClock.elapsedRealtime());
                if (r12 != 0 && ck3Var.f != null) {
                    ck3Var.j.execute(new Runnable() { // from class: ak3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            la7 la7Var2 = la7Var;
                            switch (b2) {
                                case 0:
                                    ((ck3) la7Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((ck3) la7Var2.c).i.h0();
                                    break;
                            }
                        }
                    });
                }
                gx4 gx4Var = (gx4) la7Var.b;
                ck3Var.k.a(k, nanoTime, gx4Var == null ? new gx4(new fx4()) : gx4Var, null);
                ((x1d) ck3Var.d.remove()).a(nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = f;
                q25Var.k();
                ck3Var.j.execute(new Runnable() { // from class: ak3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        la7 la7Var2 = la7Var;
                        switch (b2) {
                            case 0:
                                ((ck3) la7Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((ck3) la7Var2.c).i.h0();
                                break;
                        }
                    }
                });
                ((x1d) ck3Var.d.remove()).b();
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    qac.g(String.valueOf(a2));
                    return;
                }
                this.j = f;
            }
        }
    }
}
