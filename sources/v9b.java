// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class v9b implements yvc {
    public final /* synthetic */ pcb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ k21 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ y65 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ v9b(pcb pcbVar, long j, k21 k21Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, y65 y65Var, boolean z, String str) {
        this.a = pcbVar;
        this.b = j;
        this.c = k21Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = y65Var;
        this.h = z;
        this.i = str;
    }

    @Override // yvc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        pcb pcbVar = this.a;
        long A = c.D(pcbVar.a).A();
        byte b = 1;
        k21 k21Var = this.c;
        if (A < max) {
            k21Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pcbVar.K0, pcbVar.getContext());
            String M0 = on6.M0(2131742581, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.V(null, null, 2131742580, c.r(max, false));
            alertDialog$Builder.g(on6.M0(2131742579, null), null);
            alertDialog$Builder.j(on6.M0(2131742423, null), new l9b(pcbVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User X1 = j > 0 ? ep7.s1(pcbVar.a).X1(Long.valueOf(j)) : null;
        final long e = ztc.h(pcbVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = pcbVar.a;
        c D = c.D(i);
        a08 a08Var = new a08((Object) pcbVar, (Object) k21Var, (Object) this.g, (byte) 11);
        final boolean z = this.h;
        final String str = this.i;
        yvc yvcVar = j != e ? z ? null : new yvc() { // from class: z9b
            @Override // yvc
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    afb.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                cm.f3(new eza((Object) null, document, booleanValue ? cm.V2(on6.a0(null, null, 2131749811, str2, gl3.s(j))) : on6.a0(null, null, 2131749527, str2), (byte) 9));
            }
        } : new yvc() { // from class: aab
            @Override // yvc
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    cm.f3(new eza((Object) null, document2, on6.a0(null, null, 2131749527, str), (byte) 9));
                    return;
                }
                int i2 = i;
                afb v = afb.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = j88.a;
                if (!TextUtils.isEmpty(str2)) {
                    cm.g3(new pq1(i2, 0, str2, false), j88.c[0]);
                }
                cm.f3(new eza(new qb7((byte) 3, j2), document2, on6.M0(2131750027, null), (byte) 9));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            D.s0(X1, str2, 0L, null, null, this.f, null, a08Var, yvcVar != null ? new py1(D, yvcVar, (byte) 28) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            a08Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}
