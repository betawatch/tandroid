// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yxa implements qic {
    public final /* synthetic */ q0b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ j11 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ k05 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ yxa(q0b q0bVar, long j, j11 j11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, k05 k05Var, boolean z, String str) {
        this.a = q0bVar;
        this.b = j;
        this.c = j11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = k05Var;
        this.h = z;
        this.i = str;
    }

    @Override // qic
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        q0b q0bVar = this.a;
        long A = c.D(q0bVar.a).A();
        byte b = 1;
        j11 j11Var = this.c;
        if (A < max) {
            j11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, q0bVar.H0, q0bVar.getContext());
            String M0 = pf6.M0(2131742702, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = pf6.V(null, null, 2131742701, c.r(max, false));
            alertDialog$Builder.g(pf6.M0(2131742700, null), null);
            alertDialog$Builder.j(pf6.M0(2131742548, null), new qxa(q0bVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User X1 = j > 0 ? zg7.s1(q0bVar.a).X1(Long.valueOf(j)) : null;
        final long e = ygc.h(q0bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = q0bVar.a;
        c D = c.D(i);
        cr7 cr7Var = new cr7((Object) q0bVar, (Object) j11Var, (Object) this.g, (byte) 10);
        final boolean z = this.h;
        final String str = this.i;
        qic qicVar = j != e ? z ? null : new qic() { // from class: bya
            @Override // qic
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    c3b.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                ol.d3(new jya((Object) null, document, booleanValue ? ol.T2(pf6.a0(null, null, 2131749836, str2, uh3.s(j))) : pf6.a0(null, null, 2131749573, str2), (byte) 1));
            }
        } : new qic() { // from class: cya
            @Override // qic
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    ol.d3(new jya((Object) null, document2, pf6.a0(null, null, 2131749573, str), (byte) 1));
                    return;
                }
                int i2 = i;
                c3b v = c3b.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = gy7.a;
                if (!TextUtils.isEmpty(str2)) {
                    ol.e3(new op1(i2, 0, str2, false), gy7.c[0]);
                }
                ol.d3(new jya(new q37((byte) 4, j2), document2, pf6.M0(2131750053, null), (byte) 1));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            D.r0(X1, str2, 0L, null, null, this.f, null, cr7Var, qicVar != null ? new ty1(D, qicVar, (byte) 27) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            cr7Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}
