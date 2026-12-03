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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yz(Context context, stb stbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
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
        ty4 ty4Var;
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
                stb stbVar = (stb) obj2;
                n05 n05Var = (n05) obj;
                ty4 ty4Var2 = d00Var.d2;
                if (ty4Var2 != null && !ty4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == ygc.h(d00Var.a).e()) && (arrayList = (ty4Var = d00Var.d2).h) != null) {
                        new l00(context2, stbVar, j2, ty4Var.d, arrayList, n05Var, false).show();
                    } else {
                        new a00(context2, d00Var.a, d00Var.d2.d, null, j2, n05Var, false, false).show();
                    }
                }
                d00Var.dismiss();
                break;
            case 1:
                l00 l00Var = (l00) obj3;
                sz szVar = new sz(context, (stb) obj2, new rz(j, true, null), l00Var.U1);
                szVar.show();
                szVar.e2 = (n05) obj;
                l00Var.dismiss();
                break;
            case 2:
                new l00(this.c, (stb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final laa laaVar = (laa) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = laaVar.P1;
                gaa gaaVar = laaVar.k2;
                a61 a61Var = laaVar.f2;
                if (!a61Var.R) {
                    if (laaVar.U1 != null) {
                        sz szVar2 = new sz(context, laaVar.H0, new rz(j, laaVar.h2, laaVar.T0()), laaVar.U1);
                        szVar2.show();
                        szVar2.e2 = runnable;
                        ol.u1(gaaVar);
                        laaVar.dismiss();
                        if (!laaVar.o2) {
                            ol.e3(new caa(laaVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        a61Var.setLoading(true);
                        int emojiPadding = gaaVar.b.getEmojiPadding();
                        nv3 nv3Var = gaaVar.b;
                        if (emojiPadding > 0) {
                            nv3Var.m(true);
                        } else if (nv3Var.w) {
                            nv3Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            c3b.v(i, false).g(laaVar.T1, laaVar.h2, laaVar.i2, laaVar.Q1, laaVar.T0(), new aaa(laaVar, b2));
                            break;
                        } else {
                            yz4 yz4Var = laaVar.V1;
                            final TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(laaVar.Q1));
                            if (X1 == null) {
                                a61Var.setLoading(false);
                                break;
                            } else {
                                if (laaVar.j2) {
                                    TLObject tLObject2 = yz4Var.c;
                                    TLObject tLObject3 = yz4Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                lo0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, laaVar.T0(), new ov0(laaVar, (byte) 12), new pw9(laaVar, X1, (byte) 3), new bn9(laaVar, (byte) 6));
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
                                                                    ol.u1(laaVar2.k2);
                                                                    laaVar2.dismiss();
                                                                    ol.e3(new gv8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new b41(laaVar2.E, laaVar2.H0).Q(R.raw.error, 36, pf6.a0(null, null, 2131743519, str)).j();
                                                                }
                                                                laaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = laaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    ol.u1(laaVar2.k2);
                                                                    laaVar2.dismiss();
                                                                    ol.e3(new gv8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new b41(laaVar2.E, laaVar2.H0).Q(R.raw.error, 36, pf6.a0(null, null, 2131743519, str)).j();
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
                                                if (!d21.b()) {
                                                    if (aj0.h().j() && yz4Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = zg7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = yz4Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        aj0.h().c(yz4Var.a.store_product, new sw(laaVar, (byte) 16));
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
                                                        k11.u(launchActivity, yz4Var.a.bot_url);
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
                                                                    ol.u1(laaVar2.k2);
                                                                    laaVar2.dismiss();
                                                                    ol.e3(new gv8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new b41(laaVar2.E, laaVar2.H0).Q(R.raw.error, 36, pf6.a0(null, null, 2131743519, str)).j();
                                                                }
                                                                laaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = laaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    ol.u1(laaVar2.k2);
                                                                    laaVar2.dismiss();
                                                                    ol.e3(new gv8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new b41(laaVar2.E, laaVar2.H0).Q(R.raw.error, 36, pf6.a0(null, null, 2131743519, str)).j();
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
                                tLObject = yz4Var.b;
                                if (tLObject == null && (tLObject = yz4Var.a) == null) {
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
