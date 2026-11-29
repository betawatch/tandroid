// default package

import java.util.HashMap;
import org.telegram.utils.recorder.audio.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class w30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w30(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ncc nccVar;
        byte b = 1;
        switch (this.a) {
            case 0:
                h40 h40Var = (h40) this.d;
                long j = this.b;
                long j2 = this.c;
                if (h40Var.G == 7) {
                    long j3 = ((j - j2) * 48000) / 1000;
                    h40Var.p = j3;
                    h40Var.r = 0L;
                    h40Var.s = h40.r(j3);
                    h40Var.i();
                    break;
                }
                break;
            case 1:
                m30 m30Var = (m30) this.d;
                long j4 = this.b;
                long j5 = this.c;
                h40 h40Var2 = (h40) m30Var.c;
                if (j4 == h40Var2.o) {
                    h40Var2.n = null;
                    h40Var2.p += j5;
                    h40Var2.q = 0L;
                    h40Var2.i.removeCallbacks(h40Var2.D);
                    int i = h40Var2.G;
                    if (i != 10) {
                        if (i != 9) {
                            if (!h40Var2.v) {
                                if (i == 4) {
                                    f40 f40Var = h40Var2.z;
                                    if (f40Var != null) {
                                        long j6 = h40Var2.j();
                                        h40Var2.r = 0L;
                                        h40Var2.s = j6;
                                        h40Var2.j.execute(new c(h40Var2, f40Var, b));
                                        break;
                                    } else {
                                        h40Var2.g(new IllegalStateException("Output generation is missing"));
                                        break;
                                    }
                                }
                            } else {
                                h40Var2.v = false;
                                h40Var2.i();
                                break;
                            }
                        } else {
                            h40Var2.c();
                            h40Var2.t();
                            break;
                        }
                    } else {
                        h40Var2.c();
                        h40Var2.t();
                        h40Var2.l("cancelled");
                        break;
                    }
                }
                break;
            case 2:
                ((ja2) this.d).j0(this.b, this.c);
                break;
            case 3:
                io3 io3Var = (io3) this.d;
                long j7 = this.b;
                io3Var.l(j7, Math.max(120L, this.c - j7));
                break;
            case 4:
                ye7 ye7Var = (ye7) this.d;
                long j8 = this.b;
                long j9 = this.c;
                zj6 zj6Var = ye7Var.J1;
                HashMap hashMap = ye7Var.L1;
                if (j8 == 0) {
                    re7 re7Var = (re7) zj6Var.f(j9);
                    if (re7Var != null) {
                        ye7Var.P(re7Var);
                        ye7Var.I1.remove(re7Var);
                        zj6Var.l(j9);
                        break;
                    }
                } else {
                    String str = j9 + "_" + j8;
                    re7 re7Var2 = (re7) hashMap.get(str);
                    if (re7Var2 != null) {
                        ye7Var.P(re7Var2);
                        ye7Var.K1.remove(re7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                q0d q0dVar = (q0d) this.d;
                long j10 = this.b;
                long j11 = this.c;
                q0dVar.h = j10;
                q0dVar.n = j11;
                wa waVar = q0dVar.a;
                if (waVar != null && (nccVar = waVar.g3) != null && waVar.H) {
                    nccVar.O(true);
                    break;
                }
                break;
        }
    }
}
