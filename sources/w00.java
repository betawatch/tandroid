// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class w00 implements kc6, nd, gwb, hwb, lm0, lw7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ w00(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // lw7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // hwb
    public final void e(int i, View view) {
        ((b8) view).d(i, i);
    }

    @Override // gwb
    public final int f(View view) {
        b8 b8Var = (b8) view;
        if (b8Var.getTextView() != null) {
            return b8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // kc6
    public final void invoke(Object obj) {
        long j;
        s40 s40Var;
        switch (this.a) {
            case 2:
                gc3 gc3Var = (gc3) obj;
                ic3 ic3Var = gc3Var.a;
                if (gc3Var == ic3Var.j && ic3Var.n != null) {
                    dj2 dj2Var = ic3Var.p;
                    int i = dj2Var.b;
                    if (i != -1) {
                        long j2 = ((q10) dj2Var.e).f / i;
                        i50 i50Var = ic3Var.t;
                        i50Var.getClass();
                        j = wjc.Z(i50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    ic3Var.n.z0(wjc.i0(j), ((q10) ic3Var.p.e).f, SystemClock.elapsedRealtime() - ic3Var.Z);
                    break;
                }
                break;
            case 3:
                s40 s40Var2 = ((gc3) obj).a.n;
                if (s40Var2 != null) {
                    s40Var2.r(new tj5((byte) 14));
                    break;
                }
                break;
            case 4:
                gc3 gc3Var2 = (gc3) obj;
                ic3 ic3Var2 = gc3Var2.a;
                if (gc3Var2 == ic3Var2.j && (s40Var = ic3Var2.n) != null && ic3Var2.R) {
                    s40Var.t0();
                    break;
                }
                break;
            case 5:
                gc3 gc3Var3 = (gc3) obj;
                ic3 ic3Var3 = gc3Var3.a;
                if (gc3Var3 == ic3Var3.j && ic3Var3.P) {
                    ic3Var3.Q = true;
                    break;
                }
                break;
            default:
                s40 s40Var3 = ((fc3) obj).a.n;
                if (s40Var3 != null) {
                    s40Var3.W();
                    break;
                }
                break;
        }
    }

    @Override // lm0
    public final int k(hvb hvbVar, boolean z) {
        switch (this.a) {
            case 10:
                return z ? lvb.p1(0.9f, -15658735) : x1e.m(rc6.e(262144) ? 0.82f : 0.76f, lvb.v0(lvb.d6, hvbVar), -14145496);
            case 11:
                return lvb.p1(rc6.e(262144) ? 0.85f : 0.76f, lvb.v0(lvb.d6, hvbVar));
            case 12:
                if (!rc6.e(256)) {
                    return lvb.w0(null, lvb.G8, false);
                }
                return lvb.p1(z ? 0.85f : 0.825f, lvb.w0(null, lvb.G8, false));
            case 13:
                return x1e.m(rc6.e(262144) ? 0.85f : 0.76f, lvb.v0(lvb.d6, hvbVar), lvb.v0(lvb.Je, hvbVar));
            case 14:
                return x1e.m(rc6.e(262144) ? 0.85f : 0.8f, lvb.v0(lvb.a7, hvbVar), lvb.v0(lvb.d6, hvbVar));
            case 15:
                return x1e.m(rc6.e(262144) ? 0.85f : 0.76f, lvb.v0(lvb.d6, hvbVar), lvb.v0(lvb.Ql, hvbVar));
            case 16:
                return x1e.m(rc6.e(262144) ? 0.85f : 0.76f, lvb.v0(lvb.d6, hvbVar), lvb.v0(lvb.Ql, hvbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return lvb.p1(0.88f, lvb.v0(lvb.d6, hvbVar));
            case 20:
                return lvb.p1(rc6.e(262144) ? 0.85f : 0.76f, lvb.v0(lvb.wj, hvbVar));
            case 21:
                return lvb.p1(z ? 0.82f : 0.78f, lvb.v0(lvb.h5, hvbVar));
            case 22:
                return lvb.p1(0.075f, -16777216);
            case 23:
                return lvb.p1(z ? 0.85f : 0.825f, lvb.v0(lvb.G8, hvbVar));
            case 24:
                return x1e.m(rc6.e(262144) ? 0.85f : 0.76f, lvb.v0(lvb.d6, hvbVar), lvb.v0(lvb.Pl, hvbVar));
            case 25:
                return lvb.p1(rc6.e(262144) ? 0.85f : 0.76f, lvb.v0(lvb.d6, hvbVar));
            case 26:
                return lvb.p1(0.78f, lvb.v0(lvb.h5, hvbVar));
            case 27:
                return lvb.p1(0.7f, lvb.v0(lvb.d6, hvbVar));
            default:
                rc6.e(262144);
                return 0;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        qdVar.dismiss();
    }
}
