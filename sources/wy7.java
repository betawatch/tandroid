// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy7 implements xmc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ yxb d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ wy7(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, w85 w85Var, yxb yxbVar, m41 m41Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = w85Var;
        this.d = yxbVar;
        this.h = m41Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b;
        String a0;
        String M0;
        byte b2 = this.a;
        Object obj2 = this.h;
        Object obj3 = this.g;
        TLObject tLObject = this.f;
        Object obj4 = this.e;
        switch (b2) {
            case 0:
                String str = (String) obj;
                de deVar = new de(3, null, this.b);
                deVar.r(200L);
                TLRPC.TL_messages_checkUrlAuthMatchCode tL_messages_checkUrlAuthMatchCode = new TLRPC.TL_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tL_messages_checkUrlAuthMatchCode.match_code = str;
                tL_messages_checkUrlAuthMatchCode.url = ((TLRPC.TL_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tL_messages_checkUrlAuthMatchCode, new tc((byte) 0), new wv0(deVar, (ba5) obj3, (String) obj2, this.d, (byte) 14));
                break;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final w85 w85Var = (w85) obj3;
                final m41 m41Var = (m41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                if (j > 0) {
                    b = 0;
                    a0 = hi6.a0(null, null, 2131749478, v18.n(j), v18.n(max));
                } else {
                    b = 0;
                    a0 = hi6.a0(null, null, 2131749476, v18.n(max));
                }
                SpannableStringBuilder V2 = bm.V2(a0);
                if (j > 0) {
                    String n = v18.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = hi6.a0(null, null, 2131749477, objArr);
                } else {
                    M0 = hi6.M0(2131749480, null);
                }
                TL_wallet.walletOnchainGiftActionOfferCancel walletonchaingiftactionoffercancel = new TL_wallet.walletOnchainGiftActionOfferCancel();
                walletonchaingiftactionoffercancel.offer_address = tL_messageActionStarGiftOnchainOffer.offer_address;
                int i = walletonchaingiftactionoffercancel.flags;
                walletonchaingiftactionoffercancel.flags = i | 2;
                walletonchaingiftactionoffercancel.price = tL_messageActionStarGiftOnchainOffer.amount;
                walletonchaingiftactionoffercancel.refund_amount = max;
                long j2 = tL_payments_starGiftOnchainOfferTx.fine;
                if (j2 > 0) {
                    walletonchaingiftactionoffercancel.flags = i | 6;
                    walletonchaingiftactionoffercancel.fine = j2;
                }
                TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
                w85Var.h = walletonchaingiftactionoffercancel;
                w85Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                d18.j(j3, Long.MAX_VALUE);
                final yxb yxbVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, yxbVar, context);
                x08 x08Var = new x08(zArr, j3, b3);
                de deVar2 = alertDialog$Builder.a;
                deVar2.setOnDismissListener(x08Var);
                deVar2.S = hi6.M0(2131749474, null);
                deVar2.U = V2;
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                final int i2 = this.c;
                alertDialog$Builder.j(M0, new vd() { // from class: y08
                    @Override // vd
                    public final void o(de deVar3, int i3) {
                        w85 w85Var2 = w85Var;
                        long j4 = w85Var2.b + longValue;
                        Context context2 = context;
                        int i4 = i2;
                        yxb yxbVar2 = yxbVar;
                        if (u08.T0(context2, i4, yxbVar2, j4, 2131749543)) {
                            u11 h = deVar3.h(i3, true, true);
                            h.d();
                            fj7 fj7Var = new fj7(new boolean[1], h, deVar3, (byte) 23);
                            zArr[0] = true;
                            HashSet hashSet = d18.b;
                            long j5 = j3;
                            hashSet.add(Long.valueOf(j5));
                            d18.j(j5, 300000L);
                            c.D(i4).t0(w85Var2, new ph1(j5, fj7Var, context2, i4, yxbVar2, m41Var), new vec((Object) fj7Var, j5, (TLObject) tL_messageActionStarGiftOnchainOffer, (byte) 5), new hu(j5, fj7Var, (byte) 22));
                        }
                    }
                });
                alertDialog$Builder.o();
                break;
        }
    }

    public /* synthetic */ wy7(Context context, String[] strArr, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, int i, ba5 ba5Var, String str, yxb yxbVar) {
        this.b = context;
        this.e = strArr;
        this.f = tL_messages_requestUrlAuth;
        this.c = i;
        this.g = ba5Var;
        this.h = str;
        this.d = yxbVar;
    }
}
