// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wza implements mkc {
    public final /* synthetic */ m2b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ p11 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ z05 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ wza(m2b m2bVar, long j, p11 p11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, z05 z05Var, boolean z, String str) {
        this.a = m2bVar;
        this.b = j;
        this.c = p11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = z05Var;
        this.h = z;
        this.i = str;
    }

    @Override // mkc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        m2b m2bVar = this.a;
        long A = c.D(m2bVar.a).A();
        byte b = 1;
        p11 p11Var = this.c;
        if (A < max) {
            p11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m2bVar.H0, m2bVar.getContext());
            String M0 = fg6.M0(2131742658, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.V(null, null, 2131742657, c.r(max, false));
            alertDialog$Builder.g(fg6.M0(2131742656, null), null);
            alertDialog$Builder.j(fg6.M0(2131742504, null), new nza(m2bVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User X1 = j > 0 ? qh7.s1(m2bVar.a).X1(Long.valueOf(j)) : null;
        final long e = uic.h(m2bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = m2bVar.a;
        c D = c.D(i);
        ds7 ds7Var = new ds7((Object) m2bVar, (Object) p11Var, (Object) this.g, (byte) 10);
        final boolean z = this.h;
        final String str = this.i;
        mkc mkcVar = j != e ? z ? null : new mkc() { // from class: a0b
            @Override // mkc
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    x4b.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                ul.e3(new vza((Object) null, document, booleanValue ? ul.U2(fg6.a0(null, null, 2131749837, str2, ai3.s(j))) : fg6.a0(null, null, 2131749574, str2), (byte) 3));
            }
        } : new mkc() { // from class: b0b
            @Override // mkc
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                byte b2 = 3;
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    ul.e3(new vza((Object) null, document2, fg6.a0(null, null, 2131749574, str), (byte) 3));
                    return;
                }
                int i2 = i;
                x4b v = x4b.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = wz7.a;
                if (!TextUtils.isEmpty(str2)) {
                    ul.f3(new tp1(i2, 0, str2, false), wz7.c[0]);
                }
                ul.e3(new vza(new h47(b2, j2), document2, fg6.M0(2131750054, null), (byte) 3));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            D.r0(X1, str2, 0L, null, null, this.f, null, ds7Var, mkcVar != null ? new yy1(D, mkcVar, (byte) 27) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            ds7Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}
