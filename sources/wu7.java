// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_payments_sendStarGiftOnchainOffer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu7 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wu7(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        int i = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((yu7) obj2).e0(i, j, (TLRPC.TL_error) obj);
                break;
            case 1:
                q38 q38Var = (q38) obj2;
                Long l = (Long) obj;
                if (!q38Var.I) {
                    final Context context = q38Var.getContext();
                    final int i2 = q38Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = q38Var.h1;
                    final long j2 = q38Var.i1;
                    long longValue = l.longValue();
                    final k0c k0cVar = q38Var.H0;
                    l61 l61Var = q38Var.r1;
                    Objects.requireNonNull(l61Var);
                    final qc7 qc7Var = new qc7(l61Var, (byte) 8);
                    final j41 j41Var = new j41(q38Var.c, q38Var.H0);
                    final o38 o38Var = new o38(q38Var, (byte) 1);
                    final o38 o38Var2 = new o38(q38Var, (byte) 2);
                    HashMap hashMap = t28.a;
                    TLMethod_payments_sendStarGiftOnchainOffer tLMethod_payments_sendStarGiftOnchainOffer = new TLMethod_payments_sendStarGiftOnchainOffer();
                    tLMethod_payments_sendStarGiftOnchainOffer.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    tLMethod_payments_sendStarGiftOnchainOffer.amount = j3;
                    tLMethod_payments_sendStarGiftOnchainOffer.duration = i;
                    tLMethod_payments_sendStarGiftOnchainOffer.random_id = longValue;
                    l38.j(tL_starGiftUnique);
                    qc7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_payments_sendStarGiftOnchainOffer, new tc((byte) 0), new vpc() { // from class: p28
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r9v10 */
                        /* JADX WARN: Type inference failed for: r9v4 */
                        /* JADX WARN: Type inference failed for: r9v5, types: [h61[], java.lang.String, uvb[]] */
                        @Override // vpc
                        public final void a(Object obj3, Object obj4) {
                            ?? r9;
                            k0c k0cVar2;
                            long j4;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            qc7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            k0c k0cVar3 = k0cVar;
                            j41 j41Var2 = j41Var;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                    String str = tL_starGiftUnique2.slug;
                                    en7 a0 = en7.a0(i3);
                                    a0.a.b(new im7(a0, str, (byte) 3));
                                }
                                l38.w(context2, i3, k0cVar3, j41Var2, tL_error, null);
                                return;
                            }
                            h95 p = t28.p(context2, k0cVar3, j41Var2, i3, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                return;
                            }
                            String j5 = l38.j(tL_starGiftUnique2);
                            k28 k28Var = new k28(context2, i3, tL_starGiftUnique2, k0cVar3);
                            long j6 = j2;
                            String r = j6 != 0 ? qi3.r(i3, j6) : null;
                            k28Var.c1(bm.W2(!TextUtils.isEmpty(r) ? wi6.a0(null, null, 2131749498, r, j5) : wi6.a0(null, null, 2131749499, j5)), wi6.M0(2131749497, null));
                            int h = l38.h(tL_starGiftUnique2);
                            long j7 = j3;
                            long r2 = l38.r(h, j7);
                            long j8 = p.b;
                            long j9 = ((j8 + 99999) / 100000) * 100000;
                            long max = Math.max(0L, j9 - j7);
                            String M0 = wi6.M0(2131749464, null);
                            SpannableStringBuilder l2 = l38.l(j7 - r2);
                            vvb vvbVar = k28Var.U1;
                            vvbVar.g(M0, l2, null, null);
                            if (r2 > 0) {
                                k0cVar2 = k0cVar3;
                                r9 = 0;
                                vvbVar.g(wi6.M0(2131749466, null), TextUtils.concat(l38.l(r2), " ", i61.b(l38.i(h), null, k0cVar2, null)), null, null);
                            } else {
                                r9 = 0;
                                k0cVar2 = k0cVar3;
                            }
                            if (j8 > j7) {
                                vvbVar.g(wi6.M0(2131749431, r9), l38.l(max), r9, r9);
                            }
                            vvbVar.g(wi6.M0(2131749465, r9), l38.l(j9), r9, r9);
                            vvbVar.g(wi6.M0(2131749423, r9), j5, r9, r9);
                            int i4 = tL_payments_starGiftOnchainOfferTx.expires_at;
                            if (i4 > 0) {
                                j4 = r2;
                                vvbVar.g(wi6.M0(2131749467, r9), wi6.x(i4, true), r9, r9);
                            } else {
                                j4 = r2;
                            }
                            TL_wallet.walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = new TL_wallet.walletOnchainGiftActionOfferCreate();
                            walletonchaingiftactionoffercreate.offer_address = tL_payments_starGiftOnchainOfferTx.offer_address;
                            if (!TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                walletonchaingiftactionoffercreate.flags |= 1;
                                walletonchaingiftactionoffercreate.counterparty_address = tL_starGiftUnique2.owner_address;
                            }
                            walletonchaingiftactionoffercreate.price = j7;
                            walletonchaingiftactionoffercreate.amount = j8;
                            walletonchaingiftactionoffercreate.service_fee = j4;
                            if (i4 > 0) {
                                walletonchaingiftactionoffercreate.flags |= 2;
                                walletonchaingiftactionoffercreate.expires_at = i4;
                            }
                            p.h = walletonchaingiftactionoffercreate;
                            p.i = tL_starGiftUnique2;
                            k28Var.b1(bm.W2(wi6.M0(2131749470, null)));
                            k28Var.l2 = 2131749505;
                            k28Var.a1(p);
                            k28Var.p2 = new ga5(o38Var2, p, i4, (byte) 21);
                            k28Var.Y0(new hb7(o38Var, (byte) 27), new qc7(tL_starGiftUnique2, (byte) 7), new l28(context2, i3, k0cVar2, k28Var, (byte) 1));
                            k28Var.show();
                        }
                    });
                    break;
                }
                break;
            default:
                ((kua) obj2).J0(i, j, (ArrayList) obj);
                break;
        }
    }
}
