// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wd2 implements qic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ wd2(cy5 cy5Var, int i, long j, long j2, bw1 bw1Var, stb stbVar) {
        this.e = cy5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = bw1Var;
        this.g = stbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.b;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj3;
                stb stbVar = (stb) obj2;
                Integer num = (Integer) obj;
                ((cy5) obj4).v();
                int intValue = num.intValue();
                long j = this.c;
                long j2 = this.d;
                if (intValue != 0) {
                    fu7.n(i).H(j, num.intValue(), j2);
                    if (b41.a(bw1Var)) {
                        b41.z(bw1Var, 5, num.intValue(), stbVar).j();
                        break;
                    }
                } else {
                    if (zg7.s1(i).p2(j, j2, null)) {
                        fu7.n(i).G(j, j2, false);
                    }
                    if (b41.a(bw1Var)) {
                        b41.z(bw1Var, 4, num.intValue(), stbVar).j();
                        break;
                    }
                }
                break;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str = (String) obj3;
                pxa pxaVar = (pxa) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    gy7.v(tL_starGiftUnique, pf6.a0(null, null, 2131749573, str));
                    break;
                } else {
                    pxaVar.run();
                    c3b.v(i, false).O(tL_starGiftUnique.slug);
                    long j3 = this.c;
                    if (j3 == 0) {
                        c3b.v(i, false).M(this.d);
                        c D = c.D(i);
                        String str2 = tL_starGiftUnique.gift_address;
                        k55 k55Var = D.B;
                        ol.r(k55Var);
                        D.y = str2;
                        D.z = null;
                        D.A = 0;
                        D.B().d();
                        D.H().h();
                        D.M();
                        int i2 = D.A;
                        long[] jArr = c.U;
                        if (i2 < 7) {
                            D.A = i2 + 1;
                            ol.e3(k55Var, jArr[i2]);
                        }
                        gy7.v(tL_starGiftUnique, pf6.a0(null, null, 2131749617, str));
                        break;
                    } else {
                        c3b.v(i, false).M(j3);
                        gy7.v(tL_starGiftUnique, pf6.a0(null, null, 2131749616, str, uh3.r(i, j3)));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ wd2(TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, pxa pxaVar, int i, long j, long j2) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = pxaVar;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
