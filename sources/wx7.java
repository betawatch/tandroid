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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wx7 implements xkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ewb d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ wx7(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, e85 e85Var, ewb ewbVar, m41 m41Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = e85Var;
        this.d = ewbVar;
        this.h = m41Var;
    }

    @Override // xkc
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
                ce ceVar = new ce(3, null, this.b);
                ceVar.r(200L);
                TLRPC.TL_messages_checkUrlAuthMatchCode tL_messages_checkUrlAuthMatchCode = new TLRPC.TL_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tL_messages_checkUrlAuthMatchCode.match_code = str;
                tL_messages_checkUrlAuthMatchCode.url = ((TLRPC.TL_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tL_messages_checkUrlAuthMatchCode, new sc((byte) 0), new wv0(ceVar, (i95) obj3, (String) obj2, this.d, (byte) 14));
                break;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final e85 e85Var = (e85) obj3;
                final m41 m41Var = (m41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                if (j > 0) {
                    b = 0;
                    a0 = jh6.a0(null, null, 2131749487, q08.n(j), q08.n(max));
                } else {
                    b = 0;
                    a0 = jh6.a0(null, null, 2131749485, q08.n(max));
                }
                SpannableStringBuilder V2 = am.V2(a0);
                if (j > 0) {
                    String n = q08.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = jh6.a0(null, null, 2131749486, objArr);
                } else {
                    M0 = jh6.M0(2131749489, null);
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
                e85Var.h = walletonchaingiftactionoffercancel;
                e85Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                b08.j(j3, Long.MAX_VALUE);
                final ewb ewbVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, ewbVar, context);
                vz7 vz7Var = new vz7(zArr, j3, b3);
                ce ceVar2 = alertDialog$Builder.a;
                ceVar2.setOnDismissListener(vz7Var);
                ceVar2.S = jh6.M0(2131749483, null);
                ceVar2.U = V2;
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                final int i2 = this.c;
                alertDialog$Builder.j(M0, new ud() { // from class: wz7
                    @Override // ud
                    public final void p(ce ceVar3, int i3) {
                        e85 e85Var2 = e85Var;
                        long j4 = e85Var2.b + longValue;
                        Context context2 = context;
                        int i4 = i2;
                        ewb ewbVar2 = ewbVar;
                        if (sz7.T0(context2, i4, ewbVar2, j4, 2131749552)) {
                            u11 h = ceVar3.h(i3, true, true);
                            h.d();
                            fi7 fi7Var = new fi7(new boolean[1], h, ceVar3, (byte) 22);
                            zArr[0] = true;
                            HashSet hashSet = b08.b;
                            long j5 = j3;
                            hashSet.add(Long.valueOf(j5));
                            b08.j(j5, 300000L);
                            c.D(i4).s0(e85Var2, new mh1(j5, fi7Var, context2, i4, ewbVar2, m41Var), new vcc((Object) fi7Var, j5, (TLObject) tL_messageActionStarGiftOnchainOffer, (byte) 5), new gu(j5, fi7Var, (byte) 22));
                        }
                    }
                });
                alertDialog$Builder.o();
                break;
        }
    }

    public /* synthetic */ wx7(Context context, String[] strArr, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, int i, i95 i95Var, String str, ewb ewbVar) {
        this.b = context;
        this.e = strArr;
        this.f = tL_messages_requestUrlAuth;
        this.c = i;
        this.g = i95Var;
        this.h = str;
        this.d = ewbVar;
    }
}
