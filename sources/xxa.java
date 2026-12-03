// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xxa implements pic {
    public final /* synthetic */ p0b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ j11 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ j05 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ xxa(p0b p0bVar, long j, j11 j11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, j05 j05Var, boolean z, String str) {
        this.a = p0bVar;
        this.b = j;
        this.c = j11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = j05Var;
        this.h = z;
        this.i = str;
    }

    @Override // pic
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        p0b p0bVar = this.a;
        long A = c.D(p0bVar.a).A();
        byte b = 1;
        j11 j11Var = this.c;
        if (A < max) {
            j11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p0bVar.H0, p0bVar.getContext());
            String M0 = of6.M0(2131742702, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.V(null, null, 2131742701, c.r(max, false));
            alertDialog$Builder.g(of6.M0(2131742700, null), null);
            alertDialog$Builder.j(of6.M0(2131742548, null), new pxa(p0bVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User X1 = j > 0 ? yg7.s1(p0bVar.a).X1(Long.valueOf(j)) : null;
        final long e = xgc.h(p0bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = p0bVar.a;
        c D = c.D(i);
        br7 br7Var = new br7((Object) p0bVar, (Object) j11Var, (Object) this.g, (byte) 10);
        final boolean z = this.h;
        final String str = this.i;
        pic picVar = j != e ? z ? null : new pic() { // from class: aya
            @Override // pic
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    b3b.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                ol.d3(new iya((Object) null, document, booleanValue ? ol.T2(of6.a0(null, null, 2131749836, str2, uh3.s(j))) : of6.a0(null, null, 2131749573, str2), (byte) 1));
            }
        } : new pic() { // from class: bya
            @Override // pic
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    ol.d3(new iya((Object) null, document2, of6.a0(null, null, 2131749573, str), (byte) 1));
                    return;
                }
                int i2 = i;
                b3b v = b3b.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = fy7.a;
                if (!TextUtils.isEmpty(str2)) {
                    ol.e3(new op1(i2, 0, str2, false), fy7.c[0]);
                }
                ol.d3(new iya(new p37((byte) 4, j2), document2, of6.M0(2131750053, null), (byte) 1));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            D.r0(X1, str2, 0L, null, null, this.f, null, br7Var, picVar != null ? new ty1(D, picVar, (byte) 27) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            br7Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}
