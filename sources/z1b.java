// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class z1b implements ubf {
    public final /* synthetic */ v4b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ e21 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ a45 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ z1b(v4b v4bVar, long j, e21 e21Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, a45 a45Var, boolean z, String str) {
        this.a = v4bVar;
        this.b = j;
        this.c = e21Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = a45Var;
        this.h = z;
        this.i = str;
    }

    @Override // ubf
    public final void a(Object obj) {
        lid lidVar = (lid) obj;
        long max = Math.max(0L, this.b) + lidVar.amount;
        v4b v4bVar = this.a;
        long C = c.F(v4bVar.a).C();
        e21 e21Var = this.c;
        ubf ubfVar = null;
        if (C < max) {
            e21Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v4bVar.K0, v4bVar.getContext());
            String M0 = fj6.M0(2131742473, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.V(null, null, 2131742472, c.t(max, false));
            alertDialog$Builder.g(fj6.M0(2131742471, null), null);
            alertDialog$Builder.j(fj6.M0(2131742315, null), new x1b(v4bVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        k2d b2 = j > 0 ? mk7.w1(v4bVar.a).b2(Long.valueOf(j)) : null;
        final long e = t9f.h(v4bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = v4bVar.a;
        c F = c.F(i);
        wy6 wy6Var = new wy6((Object) v4bVar, (Object) e21Var, (Object) this.g, (byte) 15);
        final boolean z = this.h;
        final String str = this.i;
        if (j == e) {
            ubfVar = new ubf() { // from class: i2b
                @Override // ubf
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (z) {
                            return;
                        }
                        nm.h3(new uka((Object) null, document2, fj6.a0(null, null, 2131749484, str), (byte) 18));
                    } else {
                        int i2 = i;
                        h7b v = h7b.v(i2, false);
                        long j2 = e;
                        v.M(j2);
                        v38.z(i2, tL_starGiftUnique.slug, false, null);
                        nm.h3(new uka(new ni6((byte) 4, j2), document2, fj6.M0(2131749980, null), (byte) 18));
                    }
                }
            };
        } else if (!z) {
            ubfVar = new ubf() { // from class: h2b
                @Override // ubf
                public final void a(Object obj2) {
                    Boolean bool = (Boolean) obj2;
                    if (bool.booleanValue()) {
                        h7b.v(i, false).M(e);
                    }
                    boolean booleanValue = bool.booleanValue();
                    String str2 = str;
                    nm.h3(new uka((Object) null, document, booleanValue ? nm.X2(fj6.a0(null, null, 2131749764, str2, gj3.s(j))) : fj6.a0(null, null, 2131749484, str2), (byte) 18));
                }
            };
        }
        F.j(b2, this.f, lidVar, wy6Var, ubfVar);
    }
}
