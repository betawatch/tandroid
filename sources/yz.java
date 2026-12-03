// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yz(Context context, rtb rtbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = rtbVar;
        this.b = j;
        this.f = starGift;
        this.e = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0114  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        sy4 sy4Var;
        ArrayList arrayList;
        byte b = this.a;
        TLObject tLObject = null;
        Context context = this.c;
        long j = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.f;
        final byte b2 = 1;
        switch (b) {
            case 0:
                d00 d00Var = (d00) obj3;
                rtb rtbVar = (rtb) obj2;
                m05 m05Var = (m05) obj;
                sy4 sy4Var2 = d00Var.d2;
                if (sy4Var2 != null && !sy4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == xgc.h(d00Var.a).e()) && (arrayList = (sy4Var = d00Var.d2).h) != null) {
                        new l00(context2, rtbVar, j2, sy4Var.d, arrayList, m05Var, false).show();
                    } else {
                        new a00(context2, d00Var.a, d00Var.d2.d, null, j2, m05Var, false, false).show();
                    }
                }
                d00Var.dismiss();
                break;
            case 1:
                l00 l00Var = (l00) obj3;
                sz szVar = new sz(context, (rtb) obj2, new rz(j, true, null), l00Var.U1);
                szVar.show();
                szVar.e2 = (m05) obj;
                l00Var.dismiss();
                break;
            case 2:
                new l00(this.c, (rtb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final kaa kaaVar = (kaa) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = kaaVar.P1;
                faa faaVar = kaaVar.k2;
                a61 a61Var = kaaVar.f2;
                if (!a61Var.R) {
                    if (kaaVar.U1 != null) {
                        sz szVar2 = new sz(context, kaaVar.H0, new rz(j, kaaVar.h2, kaaVar.T0()), kaaVar.U1);
                        szVar2.show();
                        szVar2.e2 = runnable;
                        ol.u1(faaVar);
                        kaaVar.dismiss();
                        if (!kaaVar.o2) {
                            ol.e3(new baa(kaaVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        a61Var.setLoading(true);
                        int emojiPadding = faaVar.b.getEmojiPadding();
                        nv3 nv3Var = faaVar.b;
                        if (emojiPadding > 0) {
                            nv3Var.m(true);
                        } else if (nv3Var.w) {
                            nv3Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            b3b.v(i, false).g(kaaVar.T1, kaaVar.h2, kaaVar.i2, kaaVar.Q1, kaaVar.T0(), new z9a(kaaVar, b2));
                            break;
                        } else {
                            xz4 xz4Var = kaaVar.V1;
                            final TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(kaaVar.Q1));
                            if (X1 == null) {
                                a61Var.setLoading(false);
                                break;
                            } else {
                                if (kaaVar.j2) {
                                    TLObject tLObject2 = xz4Var.c;
                                    TLObject tLObject3 = xz4Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                lo0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, kaaVar.T0(), new ov0(kaaVar, (byte) 12), new ow9(kaaVar, X1, (byte) 3), new an9(kaaVar, (byte) 6));
                                                break;
                                            } else {
                                                b3b.v(i, false).e(kaaVar.Q1, tL_premiumGiftCodeOption, kaaVar.T0(), new iic() { // from class: aaa
                                                    @Override // iic
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = X1;
                                                        kaa kaaVar2 = kaaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = kaaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    ol.u1(kaaVar2.k2);
                                                                    kaaVar2.dismiss();
                                                                    ol.e3(new fv8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new b41(kaaVar2.E, kaaVar2.H0).Q(R.raw.error, 36, of6.a0(null, null, 2131743519, str)).j();
                                                                }
                                                                kaaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = kaaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    ol.u1(kaaVar2.k2);
                                                                    kaaVar2.dismiss();
                                                                    ol.e3(new fv8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new b41(kaaVar2.E, kaaVar2.H0).Q(R.raw.error, 36, of6.a0(null, null, 2131743519, str)).j();
                                                                }
                                                                kaaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else if (tLObject instanceof TLRPC.TL_premiumGiftOption) {
                                            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                                if (!d21.b()) {
                                                    if (aj0.h().j() && xz4Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = yg7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = xz4Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        aj0.h().c(xz4Var.a.store_product, new sw(kaaVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new ss8(kaaVar, tL_inputStorePaymentGiftPremium, tL_payments_canPurchaseStore, (byte) 8));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new baa(kaaVar, b3);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        k11.u(launchActivity, xz4Var.a.bot_url);
                                                        kaaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                b3b.v(i, false).e(kaaVar.Q1, tL_premiumGiftOption, kaaVar.T0(), new iic() { // from class: aaa
                                                    @Override // iic
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = X1;
                                                        kaa kaaVar2 = kaaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = kaaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    ol.u1(kaaVar2.k2);
                                                                    kaaVar2.dismiss();
                                                                    ol.e3(new fv8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new b41(kaaVar2.E, kaaVar2.H0).Q(R.raw.error, 36, of6.a0(null, null, 2131743519, str)).j();
                                                                }
                                                                kaaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = kaaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    ol.u1(kaaVar2.k2);
                                                                    kaaVar2.dismiss();
                                                                    ol.e3(new fv8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new b41(kaaVar2.E, kaaVar2.H0).Q(R.raw.error, 36, of6.a0(null, null, 2131743519, str)).j();
                                                                }
                                                                kaaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = xz4Var.b;
                                if (tLObject == null && (tLObject = xz4Var.a) == null) {
                                    a61Var.setLoading(false);
                                    break;
                                }
                                if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ yz(lz0 lz0Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = lz0Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
