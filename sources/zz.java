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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zz(Context context, stb stbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = stbVar;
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
        uy4 uy4Var;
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
                e00 e00Var = (e00) obj3;
                stb stbVar = (stb) obj2;
                o05 o05Var = (o05) obj;
                uy4 uy4Var2 = e00Var.d2;
                if (uy4Var2 != null && !uy4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == ygc.h(e00Var.a).e()) && (arrayList = (uy4Var = e00Var.d2).h) != null) {
                        new m00(context2, stbVar, j2, uy4Var.d, arrayList, o05Var, false).show();
                    } else {
                        new b00(context2, e00Var.a, e00Var.d2.d, null, j2, o05Var, false, false).show();
                    }
                }
                e00Var.dismiss();
                break;
            case 1:
                m00 m00Var = (m00) obj3;
                tz tzVar = new tz(context, (stb) obj2, new sz(j, true, null), m00Var.U1);
                tzVar.show();
                tzVar.e2 = (o05) obj;
                m00Var.dismiss();
                break;
            case 2:
                new m00(this.c, (stb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final laa laaVar = (laa) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = laaVar.P1;
                gaa gaaVar = laaVar.k2;
                b61 b61Var = laaVar.f2;
                if (!b61Var.R) {
                    if (laaVar.U1 != null) {
                        tz tzVar2 = new tz(context, laaVar.H0, new sz(j, laaVar.h2, laaVar.T0()), laaVar.U1);
                        tzVar2.show();
                        tzVar2.e2 = runnable;
                        pl.v1(gaaVar);
                        laaVar.dismiss();
                        if (!laaVar.o2) {
                            pl.f3(new caa(laaVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        b61Var.setLoading(true);
                        int emojiPadding = gaaVar.b.getEmojiPadding();
                        ov3 ov3Var = gaaVar.b;
                        if (emojiPadding > 0) {
                            ov3Var.m(true);
                        } else if (ov3Var.w) {
                            ov3Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            c3b.v(i, false).g(laaVar.T1, laaVar.h2, laaVar.i2, laaVar.Q1, laaVar.T0(), new aaa(laaVar, b2));
                            break;
                        } else {
                            zz4 zz4Var = laaVar.V1;
                            final TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(laaVar.Q1));
                            if (X1 == null) {
                                b61Var.setLoading(false);
                                break;
                            } else {
                                if (laaVar.j2) {
                                    TLObject tLObject2 = zz4Var.c;
                                    TLObject tLObject3 = zz4Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                mo0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, laaVar.T0(), new pv0(laaVar, (byte) 12), new pw9(laaVar, X1, (byte) 3), new bn9(laaVar, (byte) 6));
                                                break;
                                            } else {
                                                c3b.v(i, false).e(laaVar.Q1, tL_premiumGiftCodeOption, laaVar.T0(), new jic() { // from class: baa
                                                    @Override // jic
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = X1;
                                                        laa laaVar2 = laaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = laaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    pl.v1(laaVar2.k2);
                                                                    laaVar2.dismiss();
                                                                    pl.f3(new gv8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new c41(laaVar2.E, laaVar2.H0).Q(R.raw.error, 36, qf6.a0(null, null, 2131743516, str)).j();
                                                                }
                                                                laaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = laaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    pl.v1(laaVar2.k2);
                                                                    laaVar2.dismiss();
                                                                    pl.f3(new gv8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new c41(laaVar2.E, laaVar2.H0).Q(R.raw.error, 36, qf6.a0(null, null, 2131743516, str)).j();
                                                                }
                                                                laaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else if (tLObject instanceof TLRPC.TL_premiumGiftOption) {
                                            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                                if (!e21.b()) {
                                                    if (bj0.h().j() && zz4Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = ah7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = zz4Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        bj0.h().c(zz4Var.a.store_product, new tw(laaVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new ts8(laaVar, tL_inputStorePaymentGiftPremium, tL_payments_canPurchaseStore, (byte) 8));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new caa(laaVar, b3);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        l11.u(launchActivity, zz4Var.a.bot_url);
                                                        laaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                c3b.v(i, false).e(laaVar.Q1, tL_premiumGiftOption, laaVar.T0(), new jic() { // from class: baa
                                                    @Override // jic
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = X1;
                                                        laa laaVar2 = laaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = laaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    pl.v1(laaVar2.k2);
                                                                    laaVar2.dismiss();
                                                                    pl.f3(new gv8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new c41(laaVar2.E, laaVar2.H0).Q(R.raw.error, 36, qf6.a0(null, null, 2131743516, str)).j();
                                                                }
                                                                laaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = laaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    pl.v1(laaVar2.k2);
                                                                    laaVar2.dismiss();
                                                                    pl.f3(new gv8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new c41(laaVar2.E, laaVar2.H0).Q(R.raw.error, 36, qf6.a0(null, null, 2131743516, str)).j();
                                                                }
                                                                laaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = zz4Var.b;
                                if (tLObject == null && (tLObject = zz4Var.a) == null) {
                                    b61Var.setLoading(false);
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

    public /* synthetic */ zz(mz0 mz0Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = mz0Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
