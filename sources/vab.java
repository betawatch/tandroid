// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class vab implements cxc {
    public final /* synthetic */ ndb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ j31 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ e85 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ vab(ndb ndbVar, long j, j31 j31Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, e85 e85Var, boolean z, String str) {
        this.a = ndbVar;
        this.b = j;
        this.c = j31Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = e85Var;
        this.h = z;
        this.i = str;
    }

    @Override // cxc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        ndb ndbVar = this.a;
        long C = c.F(ndbVar.a).C();
        j31 j31Var = this.c;
        cxc cxcVar = null;
        if (C < max) {
            j31Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ndbVar.K0, ndbVar.getContext());
            String M0 = uo6.M0(2131742508, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.V(null, null, 2131742507, c.t(max, false));
            alertDialog$Builder.g(uo6.M0(2131742506, null), null);
            alertDialog$Builder.j(uo6.M0(2131742350, null), new mab(ndbVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User b2 = j > 0 ? cq7.w1(ndbVar.a).b2(Long.valueOf(j)) : null;
        final long e = yuc.h(ndbVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = ndbVar.a;
        c F = c.F(i);
        z08 z08Var = new z08((Object) ndbVar, (Object) j31Var, (Object) this.g, (byte) 12);
        final boolean z = this.h;
        final String str = this.i;
        if (j == e) {
            cxcVar = new cxc() { // from class: zab
                @Override // cxc
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (z) {
                            return;
                        }
                        cn.g3(new pxa((Object) null, (Object) document2, (Object) uo6.a0(null, null, 2131749484, str), (byte) 16));
                    } else {
                        int i2 = i;
                        zfb v = zfb.v(i2, false);
                        long j2 = e;
                        v.M(j2);
                        b98.z(i2, tL_starGiftUnique.slug, false, null);
                        cn.g3(new pxa((Object) new oc7((byte) 3, j2), (Object) document2, (Object) uo6.M0(2131749980, null), (byte) 16));
                    }
                }
            };
        } else if (!z) {
            cxcVar = new cxc() { // from class: yab
                @Override // cxc
                public final void a(Object obj2) {
                    Boolean bool = (Boolean) obj2;
                    if (bool.booleanValue()) {
                        zfb.v(i, false).M(e);
                    }
                    boolean booleanValue = bool.booleanValue();
                    String str2 = str;
                    cn.g3(new pxa((Object) null, document, booleanValue ? cn.W2(uo6.a0(null, null, 2131749764, str2, im3.s(j))) : uo6.a0(null, null, 2131749484, str2), (byte) 16));
                }
            };
        }
        F.j(b2, this.f, stargiftdepositpayload, z08Var, cxcVar);
    }
}
