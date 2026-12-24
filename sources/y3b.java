// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y3b implements cqc {
    public final /* synthetic */ o6b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ r11 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ e35 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ y3b(o6b o6bVar, long j, r11 r11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, e35 e35Var, boolean z, String str) {
        this.a = o6bVar;
        this.b = j;
        this.c = r11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = e35Var;
        this.h = z;
        this.i = str;
    }

    @Override // cqc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        o6b o6bVar = this.a;
        long C = c.F(o6bVar.a).C();
        r11 r11Var = this.c;
        cqc cqcVar = null;
        if (C < max) {
            r11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
            String M0 = wi6.M0(2131742536, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.V(null, null, 2131742535, c.t(max, false));
            alertDialog$Builder.g(wi6.M0(2131742534, null), null);
            alertDialog$Builder.j(wi6.M0(2131742378, null), new o3b(o6bVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User Z1 = j > 0 ? pk7.u1(o6bVar.a).Z1(Long.valueOf(j)) : null;
        final long e = znc.h(o6bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = o6bVar.a;
        c F = c.F(i);
        dv7 dv7Var = new dv7((Object) o6bVar, (Object) r11Var, (Object) this.g, (byte) 12);
        final boolean z = this.h;
        final String str = this.i;
        if (j == e) {
            cqcVar = new cqc() { // from class: b4b
                @Override // cqc
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (z) {
                            return;
                        }
                        bm.g3(new dra((Object) null, document2, wi6.a0(null, null, 2131749514, str), (byte) 15));
                    } else {
                        int i2 = i;
                        a9b v = a9b.v(i2, false);
                        long j2 = e;
                        v.M(j2);
                        l38.z(i2, tL_starGiftUnique.slug, false, null);
                        bm.g3(new dra(new d77((byte) 3, j2), document2, wi6.M0(2131750014, null), (byte) 15));
                    }
                }
            };
        } else if (!z) {
            cqcVar = new cqc() { // from class: a4b
                @Override // cqc
                public final void a(Object obj2) {
                    Boolean bool = (Boolean) obj2;
                    if (bool.booleanValue()) {
                        a9b.v(i, false).M(e);
                    }
                    boolean booleanValue = bool.booleanValue();
                    String str2 = str;
                    bm.g3(new dra((Object) null, document, booleanValue ? bm.W2(wi6.a0(null, null, 2131749798, str2, qi3.s(j))) : wi6.a0(null, null, 2131749514, str2), (byte) 15));
                }
            };
        }
        F.j(Z1, this.f, stargiftdepositpayload, dv7Var, cqcVar);
    }
}
