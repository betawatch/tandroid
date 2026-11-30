// default package

import java.util.HashMap;
import org.telegram.utils.recorder.audio.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class w20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w20(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ccc cccVar;
        byte b = 1;
        switch (this.a) {
            case 0:
                h30 h30Var = (h30) this.d;
                long j = this.b;
                long j2 = this.c;
                if (h30Var.G == 7) {
                    long j3 = ((j - j2) * 48000) / 1000;
                    h30Var.p = j3;
                    h30Var.r = 0L;
                    h30Var.s = h30.r(j3);
                    h30Var.i();
                    break;
                }
                break;
            case 1:
                m20 m20Var = (m20) this.d;
                long j4 = this.b;
                long j5 = this.c;
                h30 h30Var2 = (h30) m20Var.c;
                if (j4 == h30Var2.o) {
                    h30Var2.n = null;
                    h30Var2.p += j5;
                    h30Var2.q = 0L;
                    h30Var2.i.removeCallbacks(h30Var2.D);
                    int i = h30Var2.G;
                    if (i != 10) {
                        if (i != 9) {
                            if (!h30Var2.v) {
                                if (i == 4) {
                                    f30 f30Var = h30Var2.z;
                                    if (f30Var != null) {
                                        long j6 = h30Var2.j();
                                        h30Var2.r = 0L;
                                        h30Var2.s = j6;
                                        h30Var2.j.execute(new c(h30Var2, f30Var, b));
                                        break;
                                    } else {
                                        h30Var2.g(new IllegalStateException("Output generation is missing"));
                                        break;
                                    }
                                }
                            } else {
                                h30Var2.v = false;
                                h30Var2.i();
                                break;
                            }
                        } else {
                            h30Var2.c();
                            h30Var2.t();
                            break;
                        }
                    } else {
                        h30Var2.c();
                        h30Var2.t();
                        h30Var2.l("cancelled");
                        break;
                    }
                }
                break;
            case 2:
                ((m92) this.d).h0(this.b, this.c);
                break;
            case 3:
                ln3 ln3Var = (ln3) this.d;
                long j7 = this.b;
                ln3Var.l(j7, Math.max(120L, this.c - j7));
                break;
            case 4:
                ce7 ce7Var = (ce7) this.d;
                long j8 = this.b;
                long j9 = this.c;
                ej6 ej6Var = ce7Var.J1;
                HashMap hashMap = ce7Var.L1;
                if (j8 == 0) {
                    vd7 vd7Var = (vd7) ej6Var.f(j9);
                    if (vd7Var != null) {
                        ce7Var.P(vd7Var);
                        ce7Var.I1.remove(vd7Var);
                        ej6Var.l(j9);
                        break;
                    }
                } else {
                    String str = j9 + "_" + j8;
                    vd7 vd7Var2 = (vd7) hashMap.get(str);
                    if (vd7Var2 != null) {
                        ce7Var.P(vd7Var2);
                        ce7Var.K1.remove(vd7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                f0d f0dVar = (f0d) this.d;
                long j10 = this.b;
                long j11 = this.c;
                f0dVar.h = j10;
                f0dVar.n = j11;
                va vaVar = f0dVar.a;
                if (vaVar != null && (cccVar = vaVar.g3) != null && vaVar.H) {
                    cccVar.O(true);
                    break;
                }
                break;
        }
    }
}
