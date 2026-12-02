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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu7 implements vhc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ atb d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ xu7(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, p55 p55Var, atb atbVar, p31 p31Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = p55Var;
        this.d = atbVar;
        this.h = p31Var;
    }

    @Override // vhc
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
                hd hdVar = new hd(3, null, this.b);
                hdVar.q(200L);
                TLRPC.TL_messages_checkUrlAuthMatchCode tL_messages_checkUrlAuthMatchCode = new TLRPC.TL_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tL_messages_checkUrlAuthMatchCode.match_code = str;
                tL_messages_checkUrlAuthMatchCode.url = ((TLRPC.TL_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tL_messages_checkUrlAuthMatchCode, new hc((byte) 0), new zu0(hdVar, (u65) obj3, (String) obj2, this.d, (byte) 14));
                break;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final p55 p55Var = (p55) obj3;
                final p31 p31Var = (p31) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                if (j > 0) {
                    b = 0;
                    a0 = ue6.a0(null, null, 2131749503, qx7.l(j), qx7.l(max));
                } else {
                    b = 0;
                    a0 = ue6.a0(null, null, 2131749501, qx7.l(max));
                }
                SpannableStringBuilder T2 = gl.T2(a0);
                if (j > 0) {
                    String l = qx7.l(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = l;
                    M0 = ue6.a0(null, null, 2131749502, objArr);
                } else {
                    M0 = ue6.M0(2131749505, null);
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
                p55Var.h = walletonchaingiftactionoffercancel;
                p55Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                dx7.j(j3, Long.MAX_VALUE);
                final atb atbVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, atbVar, context);
                xw7 xw7Var = new xw7(zArr, j3, b3);
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.setOnDismissListener(xw7Var);
                hdVar2.S = ue6.M0(2131749499, null);
                hdVar2.U = T2;
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                final int i2 = this.c;
                alertDialog$Builder.j(M0, new ed() { // from class: yw7
                    @Override // ed
                    public final void r(hd hdVar3, int i3) {
                        p55 p55Var2 = p55Var;
                        long j4 = p55Var2.b + longValue;
                        Context context2 = context;
                        int i4 = i2;
                        atb atbVar2 = atbVar;
                        if (uw7.T0(context2, i4, atbVar2, j4, 2131749568)) {
                            x01 g = hdVar3.g(i3, true, true);
                            g.d();
                            ah7 ah7Var = new ah7(new boolean[1], g, hdVar3, (byte) 20);
                            zArr[0] = true;
                            HashSet hashSet = dx7.b;
                            long j5 = j3;
                            hashSet.add(Long.valueOf(j5));
                            dx7.j(j5, 300000L);
                            c.D(i4).s0(p55Var2, new rg1(j5, ah7Var, context2, i4, atbVar2, p31Var), new v9c((Object) ah7Var, j5, (TLObject) tL_messageActionStarGiftOnchainOffer, (byte) 5), new ht(j5, ah7Var, (byte) 22));
                        }
                    }
                });
                alertDialog$Builder.o();
                break;
        }
    }

    public /* synthetic */ xu7(Context context, String[] strArr, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, int i, u65 u65Var, String str, atb atbVar) {
        this.b = context;
        this.e = strArr;
        this.f = tL_messages_requestUrlAuth;
        this.c = i;
        this.g = u65Var;
        this.h = str;
        this.d = atbVar;
    }
}
