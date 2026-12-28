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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt7 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wt7(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        int i = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((yt7) obj2).m0(i, j, (TLRPC.TL_error) obj);
                break;
            case 1:
                i28 i28Var = (i28) obj2;
                Long l = (Long) obj;
                if (!i28Var.L) {
                    final Context context = i28Var.getContext();
                    final int i2 = i28Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = i28Var.k1;
                    final long j2 = i28Var.l1;
                    long longValue = l.longValue();
                    final wie wieVar = i28Var.K0;
                    v61 v61Var = i28Var.u1;
                    Objects.requireNonNull(v61Var);
                    final gb7 gb7Var = new gb7(v61Var, (byte) 8);
                    final u41 u41Var = new u41(i28Var.c, i28Var.K0);
                    final g28 g28Var = new g28(i28Var, (byte) 1);
                    final g28 g28Var2 = new g28(i28Var, (byte) 2);
                    HashMap hashMap = l18.a;
                    y6e y6eVar = new y6e();
                    y6eVar.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    y6eVar.amount = j3;
                    y6eVar.duration = i;
                    y6eVar.random_id = longValue;
                    d28.j(tL_starGiftUnique);
                    gb7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(y6eVar, new lc((byte) 0), new w7f() { // from class: i18
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r13v0 */
                        /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.String, mee[], r61[]] */
                        /* JADX WARN: Type inference failed for: r13v5 */
                        @Override // w7f
                        public final void a(Object obj3, Object obj4) {
                            c18 c18Var;
                            sfd sfdVar = (sfd) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            gb7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            wie wieVar2 = wieVar;
                            u41 u41Var2 = u41Var;
                            if (sfdVar == null || sfdVar.message == null) {
                                if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                    String str = tL_starGiftUnique2.slug;
                                    xl7 b0 = xl7.b0(i3);
                                    b0.a.b(new yj7(b0, str, (byte) 11));
                                }
                                d28.w(context2, i3, wieVar2, u41Var2, tL_error, null);
                                return;
                            }
                            ma5 p = l18.p(context2, wieVar2, u41Var2, i3, sfdVar);
                            if (p == null) {
                                return;
                            }
                            String j4 = d28.j(tL_starGiftUnique2);
                            c18 c18Var2 = new c18(context2, i3, tL_starGiftUnique2, wieVar2);
                            long j5 = j2;
                            String r = j5 != 0 ? fj3.r(i3, j5) : null;
                            c18Var2.c1(nm.X2(!TextUtils.isEmpty(r) ? ki6.a0(null, null, 2131749468, r, j4) : ki6.a0(null, null, 2131749469, j4)), ki6.M0(2131749467, null));
                            int h = d28.h(tL_starGiftUnique2);
                            long j6 = j3;
                            long r2 = d28.r(h, j6);
                            long j7 = p.b;
                            long j8 = ((j7 + 99999) / 100000) * 100000;
                            long max = Math.max(0L, j8 - j6);
                            ?? r13 = 0;
                            String M0 = ki6.M0(2131749434, null);
                            SpannableStringBuilder l2 = d28.l(j6 - r2);
                            nee neeVar = c18Var2.X1;
                            neeVar.g(M0, l2, null, null);
                            if (r2 > 0) {
                                r13 = 0;
                                neeVar.g(ki6.M0(2131749436, null), TextUtils.concat(d28.l(r2), " ", s61.b(d28.i(h), null, wieVar2, null)), null, null);
                            }
                            if (j7 > j6) {
                                neeVar.g(ki6.M0(2131749401, r13), d28.l(max), r13, r13);
                            }
                            neeVar.g(ki6.M0(2131749435, r13), d28.l(j8), r13, r13);
                            neeVar.g(ki6.M0(2131749393, r13), j4, r13, r13);
                            int i4 = sfdVar.expires_at;
                            if (i4 > 0) {
                                c18Var = c18Var2;
                                neeVar.g(ki6.M0(2131749437, r13), ki6.x(i4, true), r13, r13);
                            } else {
                                c18Var = c18Var2;
                            }
                            TL_wallet.walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = new TL_wallet.walletOnchainGiftActionOfferCreate();
                            walletonchaingiftactionoffercreate.offer_address = sfdVar.offer_address;
                            if (!TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                walletonchaingiftactionoffercreate.flags |= 1;
                                walletonchaingiftactionoffercreate.counterparty_address = tL_starGiftUnique2.owner_address;
                            }
                            walletonchaingiftactionoffercreate.price = j6;
                            walletonchaingiftactionoffercreate.amount = j7;
                            walletonchaingiftactionoffercreate.service_fee = r2;
                            if (i4 > 0) {
                                walletonchaingiftactionoffercreate.flags |= 2;
                                walletonchaingiftactionoffercreate.expires_at = i4;
                            }
                            p.h = walletonchaingiftactionoffercreate;
                            p.i = tL_starGiftUnique2;
                            c18 c18Var3 = c18Var;
                            c18Var3.b1(nm.X2(ki6.M0(2131749440, null)));
                            c18Var3.o2 = 2131749475;
                            c18Var3.a1(p);
                            c18Var3.s2 = new lb5(g28Var2, p, i4, (byte) 21);
                            c18Var3.Y0(new su7(g28Var, (byte) 7), new gb7(tL_starGiftUnique2, (byte) 7), new d18(context2, i3, wieVar2, c18Var3, (byte) 1));
                            c18Var3.show();
                        }
                    });
                    break;
                }
                break;
            default:
                ((uqa) obj2).K0(i, j, (ArrayList) obj);
                break;
        }
    }
}
