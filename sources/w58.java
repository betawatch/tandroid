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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w58 implements ege {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ bqd d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ w58(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, jnc jncVar, oe5 oe5Var, bqd bqdVar, w51 w51Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = jncVar;
        this.g = oe5Var;
        this.d = bqdVar;
        this.h = w51Var;
    }

    @Override // ege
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
                df dfVar = new df(3, null, this.b);
                dfVar.r(200L);
                j2d j2dVar = new j2d();
                ((String[]) obj4)[0] = str;
                j2dVar.match_code = str;
                j2dVar.url = ((z8d) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(j2dVar, new oc((byte) 0), new ex0(dfVar, (tf5) obj3, (String) obj2, this.d, (byte) 14));
                break;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                jnc jncVar = (jnc) tLObject;
                final oe5 oe5Var = (oe5) obj3;
                final w51 w51Var = (w51) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = jncVar.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                if (j > 0) {
                    b = 0;
                    a0 = oo6.a0(null, null, 2131749411, w88.n(j), w88.n(max));
                } else {
                    b = 0;
                    a0 = oo6.a0(null, null, 2131749409, w88.n(max));
                }
                SpannableStringBuilder X2 = an.X2(a0);
                if (j > 0) {
                    String n = w88.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = oo6.a0(null, null, 2131749410, objArr);
                } else {
                    M0 = oo6.M0(2131749413, null);
                }
                TL_wallet.walletOnchainGiftActionOfferCancel walletonchaingiftactionoffercancel = new TL_wallet.walletOnchainGiftActionOfferCancel();
                walletonchaingiftactionoffercancel.offer_address = tL_messageActionStarGiftOnchainOffer.offer_address;
                int i = walletonchaingiftactionoffercancel.flags;
                walletonchaingiftactionoffercancel.flags = i | 2;
                walletonchaingiftactionoffercancel.price = tL_messageActionStarGiftOnchainOffer.amount;
                walletonchaingiftactionoffercancel.refund_amount = max;
                long j2 = jncVar.fine;
                if (j2 > 0) {
                    walletonchaingiftactionoffercancel.flags = i | 6;
                    walletonchaingiftactionoffercancel.fine = j2;
                }
                TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
                oe5Var.h = walletonchaingiftactionoffercancel;
                oe5Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                e88.j(j3, Long.MAX_VALUE);
                final bqd bqdVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, bqdVar, context);
                x78 x78Var = new x78(zArr, j3, b3);
                df dfVar2 = alertDialog$Builder.a;
                dfVar2.setOnDismissListener(x78Var);
                dfVar2.V = oo6.M0(2131749407, null);
                dfVar2.X = X2;
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                final int i2 = this.c;
                alertDialog$Builder.j(M0, new ve() { // from class: y78
                    @Override // ve
                    public final void o(df dfVar3, int i3) {
                        oe5 oe5Var2 = oe5Var;
                        long j4 = oe5Var2.b + longValue;
                        Context context2 = context;
                        int i4 = i2;
                        bqd bqdVar2 = bqdVar;
                        if (v78.U0(context2, i4, bqdVar2, j4, 2131749476)) {
                            e31 h = dfVar3.h(i3, true, true);
                            h.d();
                            cn7 cn7Var = new cn7(new boolean[1], h, dfVar3, (byte) 28);
                            zArr[0] = true;
                            HashSet hashSet = e88.b;
                            long j5 = j3;
                            hashSet.add(Long.valueOf(j5));
                            e88.j(j5, 300000L);
                            c.F(i4).w0(oe5Var2, new zi1(j5, cn7Var, context2, i4, bqdVar2, w51Var), new n7e(cn7Var, j5, tL_messageActionStarGiftOnchainOffer, (byte) 5), new hv(j5, cn7Var, (byte) 22));
                        }
                    }
                });
                alertDialog$Builder.o();
                break;
        }
    }

    public /* synthetic */ w58(Context context, String[] strArr, z8d z8dVar, int i, tf5 tf5Var, String str, bqd bqdVar) {
        this.b = context;
        this.e = strArr;
        this.f = z8dVar;
        this.c = i;
        this.g = tf5Var;
        this.h = str;
        this.d = bqdVar;
    }
}
