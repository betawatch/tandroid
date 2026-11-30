// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wz implements ha6, fd, ssb, tsb, nl0, gt7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ wz(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor b(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // tsb
    public final void a(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override // gt7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // ssb
    public final int e(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // ha6
    public final void invoke(Object obj) {
        long j;
        u30 u30Var;
        switch (this.a) {
            case 2:
                ta3 ta3Var = (ta3) obj;
                va3 va3Var = ta3Var.a;
                if (ta3Var == va3Var.j && va3Var.n != null) {
                    xh2 xh2Var = va3Var.p;
                    int i = xh2Var.b;
                    if (i != -1) {
                        long j2 = ((r00) xh2Var.e).f / i;
                        k40 k40Var = va3Var.t;
                        k40Var.getClass();
                        j = egc.Z(k40Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    va3Var.n.A0(egc.i0(j), ((r00) va3Var.p.e).f, SystemClock.elapsedRealtime() - va3Var.Z);
                    break;
                }
                break;
            case 3:
                u30 u30Var2 = ((ta3) obj).a.n;
                if (u30Var2 != null) {
                    u30Var2.u(new sh5((byte) 14));
                    break;
                }
                break;
            case 4:
                ta3 ta3Var2 = (ta3) obj;
                va3 va3Var2 = ta3Var2.a;
                if (ta3Var2 == va3Var2.j && (u30Var = va3Var2.n) != null && va3Var2.R) {
                    u30Var.s0();
                    break;
                }
                break;
            case 5:
                ta3 ta3Var3 = (ta3) obj;
                va3 va3Var3 = ta3Var3.a;
                if (ta3Var3 == va3Var3.j && va3Var3.P) {
                    va3Var3.Q = true;
                    break;
                }
                break;
            default:
                u30 u30Var3 = ((sa3) obj).a.n;
                if (u30Var3 != null) {
                    u30Var3.Y();
                    break;
                }
                break;
        }
    }

    @Override // nl0
    public final int k(trb trbVar, boolean z) {
        switch (this.a) {
            case 10:
                return z ? xrb.p1(0.9f, -15658735) : cyd.m(oa6.e(262144) ? 0.82f : 0.76f, xrb.v0(xrb.d6, trbVar), -14145496);
            case 11:
                return xrb.p1(oa6.e(262144) ? 0.85f : 0.76f, xrb.v0(xrb.d6, trbVar));
            case 12:
                if (!oa6.e(256)) {
                    return xrb.w0(null, xrb.G8, false);
                }
                return xrb.p1(z ? 0.85f : 0.825f, xrb.w0(null, xrb.G8, false));
            case 13:
                return cyd.m(oa6.e(262144) ? 0.85f : 0.76f, xrb.v0(xrb.d6, trbVar), xrb.v0(xrb.Je, trbVar));
            case 14:
                return cyd.m(oa6.e(262144) ? 0.85f : 0.8f, xrb.v0(xrb.a7, trbVar), xrb.v0(xrb.d6, trbVar));
            case 15:
                return cyd.m(oa6.e(262144) ? 0.85f : 0.76f, xrb.v0(xrb.d6, trbVar), xrb.v0(xrb.Ql, trbVar));
            case 16:
                return cyd.m(oa6.e(262144) ? 0.85f : 0.76f, xrb.v0(xrb.d6, trbVar), xrb.v0(xrb.Ql, trbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return xrb.p1(0.88f, xrb.v0(xrb.d6, trbVar));
            case 20:
                return xrb.p1(oa6.e(262144) ? 0.85f : 0.76f, xrb.v0(xrb.wj, trbVar));
            case 21:
                return xrb.p1(z ? 0.82f : 0.78f, xrb.v0(xrb.h5, trbVar));
            case 22:
                return xrb.p1(0.075f, -16777216);
            case 23:
                return xrb.p1(z ? 0.85f : 0.825f, xrb.v0(xrb.G8, trbVar));
            case 24:
                return cyd.m(oa6.e(262144) ? 0.85f : 0.76f, xrb.v0(xrb.d6, trbVar), xrb.v0(xrb.Pl, trbVar));
            case 25:
                return xrb.p1(oa6.e(262144) ? 0.85f : 0.76f, xrb.v0(xrb.d6, trbVar));
            case 26:
                return xrb.p1(0.78f, xrb.v0(xrb.h5, trbVar));
            case 27:
                return xrb.p1(0.7f, xrb.v0(xrb.d6, trbVar));
            default:
                oa6.e(262144);
                return 0;
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        idVar.dismiss();
    }
}
