// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zic {
    public final vz6 a;
    public final tic b;
    public final sy0 c = new sy0();
    public final iq d = new iq();
    public final iq e = new iq();
    public final mu4 f;
    public final uic g;
    public final al4 h;
    public long i;
    public long j;
    public long k;
    public fkc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public zic(vz6 vz6Var, tic ticVar, uic uicVar, al4 al4Var) {
        this.a = vz6Var;
        this.b = ticVar;
        this.g = uicVar;
        this.h = al4Var;
        mu4 mu4Var = new mu4();
        mu4Var.a = 0;
        mu4Var.b = -1;
        mu4Var.c = 0;
        mu4Var.e = new long[16];
        mu4Var.d = 15;
        this.f = mu4Var;
        this.i = -9223372036854775807L;
        this.l = fkc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final vz6 vz6Var = this.a;
        be3 be3Var = (be3) vz6Var.c;
        while (true) {
            mu4 mu4Var = this.f;
            int i = mu4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                d85.m();
                return;
            }
            long j3 = ((long[]) mu4Var.e)[mu4Var.a];
            Long l = (Long) this.e.j(j3);
            tic ticVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                ticVar.e(2);
            }
            al4 al4Var = this.h;
            al4Var.b(1000 * j3);
            long j4 = this.m;
            long a = al4Var.a();
            long j5 = al4Var.h;
            tic ticVar2 = this.b;
            sy0 sy0Var = this.c;
            int a2 = ticVar2.a(j3, j, j2, j4, false, false, a, j5, sy0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, sy0Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = mu4Var.i();
                fkc fkcVar = (fkc) this.d.j(i2);
                if (fkcVar != null && !fkcVar.equals(fkc.d) && !fkcVar.equals(this.l)) {
                    this.l = fkcVar;
                    mp4 mp4Var = new mp4();
                    mp4Var.z = fkcVar.a;
                    mp4Var.A = fkcVar.b;
                    mp4Var.s = oi7.n("video/raw");
                    vz6Var.b = new np4(mp4Var);
                    be3Var.j.execute(new mv2(vz6Var, fkcVar, (byte) 29));
                }
                long nanoTime = z ? System.nanoTime() : sy0Var.b;
                r14 = ticVar.e == 3 ? (byte) 0 : (byte) 1;
                ticVar.e = 3;
                ticVar.k.getClass();
                ticVar.g = egc.T(SystemClock.elapsedRealtime());
                if (r14 != 0 && be3Var.f != null) {
                    be3Var.j.execute(new Runnable() { // from class: ae3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            vz6 vz6Var2 = vz6Var;
                            switch (b2) {
                                case 0:
                                    ((be3) vz6Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((be3) vz6Var2.c).i.q();
                                    break;
                            }
                        }
                    });
                }
                np4 np4Var = (np4) vz6Var.b;
                be3Var.k.b(i2, nanoTime, np4Var == null ? new np4(new mp4()) : np4Var, null);
                gp6 gp6Var = (gp6) be3Var.d.remove();
                gp6Var.c.S0(gp6Var.a, gp6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                mu4Var.i();
                be3Var.j.execute(new Runnable() { // from class: ae3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        vz6 vz6Var2 = vz6Var;
                        switch (b2) {
                            case 0:
                                ((be3) vz6Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((be3) vz6Var2.c).i.q();
                                break;
                        }
                    }
                });
                gp6 gp6Var2 = (gp6) be3Var.d.remove();
                jp6 jp6Var = gp6Var2.c;
                qo6 qo6Var = gp6Var2.a;
                int i3 = gp6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                qo6Var.c(i3);
                Trace.endSection();
                jp6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    llb.g(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
