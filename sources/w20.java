// default package

import java.util.HashMap;
import org.telegram.utils.recorder.audio.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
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
        jdc jdcVar;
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
                ((n92) this.d).i0(this.b, this.c);
                break;
            case 3:
                on3 on3Var = (on3) this.d;
                long j7 = this.b;
                on3Var.l(j7, Math.max(120L, this.c - j7));
                break;
            case 4:
                ef7 ef7Var = (ef7) this.d;
                long j8 = this.b;
                long j9 = this.c;
                ik6 ik6Var = ef7Var.J1;
                HashMap hashMap = ef7Var.L1;
                if (j8 == 0) {
                    xe7 xe7Var = (xe7) ik6Var.f(j9);
                    if (xe7Var != null) {
                        ef7Var.P(xe7Var);
                        ef7Var.I1.remove(xe7Var);
                        ik6Var.l(j9);
                        break;
                    }
                } else {
                    String str = j9 + "_" + j8;
                    xe7 xe7Var2 = (xe7) hashMap.get(str);
                    if (xe7Var2 != null) {
                        ef7Var.P(xe7Var2);
                        ef7Var.K1.remove(xe7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                x1d x1dVar = (x1d) this.d;
                long j10 = this.b;
                long j11 = this.c;
                x1dVar.h = j10;
                x1dVar.n = j11;
                wa waVar = x1dVar.a;
                if (waVar != null && (jdcVar = waVar.g3) != null && waVar.H) {
                    jdcVar.O(true);
                    break;
                }
                break;
        }
    }
}
