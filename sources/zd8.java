// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd8 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ae8 b;

    public /* synthetic */ zd8(ae8 ae8Var, byte b) {
        this.a = b;
        this.b = ae8Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        int i;
        me8 me8Var;
        he8 he8Var;
        byte b = this.a;
        ae8 ae8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                he8 he8Var2 = ae8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) he8Var2.N.get(num);
                he8Var2.L = starGift;
                oe8 oe8Var = he8Var2.q0;
                wn9 wn9Var = he8Var2.K;
                if (starGift == null) {
                    if (wn9Var != null) {
                        wn9Var.i();
                        he8Var2.K = null;
                    }
                } else if (wn9Var == null || !wn9Var.k(starGift.id)) {
                    i = ((e) oe8Var).currentAccount;
                    wn9 wn9Var2 = new wn9(i, he8Var2.L.id, new zd8(ae8Var, (byte) 2));
                    wn9Var2.x = true;
                    he8Var2.K = wn9Var2;
                    wn9Var2.q(false);
                }
                he8Var2.e();
                (oe8Var.J.getCurrentPosition() == 1 ? oe8Var.n : oe8Var.h).d();
                break;
            case 1:
                he8 he8Var3 = ae8Var.e;
                he8Var3.h = ((Integer) obj).intValue();
                he8Var3.r = null;
                he8Var3.s = null;
                he8Var3.J = null;
                he8Var3.j(true);
                he8Var3.i();
                he8Var3.f(true);
                ge8 ge8Var = he8Var3.E;
                if (ge8Var != null) {
                    ge8Var.invalidate();
                }
                oe8 oe8Var2 = he8Var3.q0;
                he8 he8Var4 = oe8Var2.n;
                if (he8Var4 != null && (me8Var = he8Var4.a) != null && (he8Var = oe8Var2.h) != null) {
                    me8Var.a(he8Var.h);
                    break;
                }
                break;
            default:
                ae8Var.e.d();
                break;
        }
    }
}
