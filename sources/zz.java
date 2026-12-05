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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zz(Context context, hvb hvbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = hvbVar;
        this.b = j;
        this.f = starGift;
        this.e = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        cz4 cz4Var;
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
                hvb hvbVar = (hvb) obj2;
                w05 w05Var = (w05) obj;
                cz4 cz4Var2 = e00Var.d2;
                if (cz4Var2 != null && !cz4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == nic.h(e00Var.a).e()) && (arrayList = (cz4Var = e00Var.d2).h) != null) {
                        new m00(context2, hvbVar, j2, cz4Var.d, arrayList, w05Var, false).show();
                    } else {
                        new b00(context2, e00Var.a, e00Var.d2.d, null, j2, w05Var, false, false).show();
                    }
                }
                e00Var.dismiss();
                break;
            case 1:
                m00 m00Var = (m00) obj3;
                tz tzVar = new tz(context, (hvb) obj2, new sz(j, true, null), m00Var.U1);
                tzVar.show();
                tzVar.e2 = (w05) obj;
                m00Var.dismiss();
                break;
            case 2:
                new m00(this.c, (hvb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final tba tbaVar = (tba) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = tbaVar.P1;
                oba obaVar = tbaVar.k2;
                b61 b61Var = tbaVar.f2;
                if (!b61Var.R) {
                    byte b3 = 5;
                    if (tbaVar.U1 != null) {
                        tz tzVar2 = new tz(context, tbaVar.H0, new sz(j, tbaVar.h2, tbaVar.T0()), tbaVar.U1);
                        tzVar2.show();
                        tzVar2.e2 = runnable;
                        pl.v1(obaVar);
                        tbaVar.dismiss();
                        if (!tbaVar.o2) {
                            pl.f3(new kba(tbaVar, b3), 500L);
                            break;
                        }
                    } else {
                        b61Var.setLoading(true);
                        int emojiPadding = obaVar.b.getEmojiPadding();
                        pv3 pv3Var = obaVar.b;
                        if (emojiPadding > 0) {
                            pv3Var.m(true);
                        } else if (pv3Var.w) {
                            pv3Var.l();
                        }
                        final byte b4 = 0;
                        if (starGift != null) {
                            o4b.v(i, false).g(tbaVar.T1, tbaVar.h2, tbaVar.i2, tbaVar.Q1, tbaVar.T0(), new iba(tbaVar, b2));
                            break;
                        } else {
                            h05 h05Var = tbaVar.V1;
                            final TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(tbaVar.Q1));
                            if (X1 == null) {
                                b61Var.setLoading(false);
                                break;
                            } else {
                                if (tbaVar.j2) {
                                    TLObject tLObject2 = h05Var.c;
                                    TLObject tLObject3 = h05Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                mo0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, tbaVar.T0(), new pv0(tbaVar, (byte) 12), new xx9(tbaVar, X1, (byte) 3), new pw9(tbaVar, (byte) 5));
                                                break;
                                            } else {
                                                o4b.v(i, false).e(tbaVar.Q1, tL_premiumGiftCodeOption, tbaVar.T0(), new yjc() { // from class: jba
                                                    @Override // yjc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b5 = b2;
                                                        TLRPC.User user = X1;
                                                        tba tbaVar2 = tbaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b5) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = tbaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    pl.v1(tbaVar2.k2);
                                                                    tbaVar2.dismiss();
                                                                    pl.f3(new nw8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new c41(tbaVar2.E, tbaVar2.H0).Q(R.raw.error, 36, ag6.a0(null, null, 2131743474, str)).j();
                                                                }
                                                                tbaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = tbaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    pl.v1(tbaVar2.k2);
                                                                    tbaVar2.dismiss();
                                                                    pl.f3(new nw8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new c41(tbaVar2.E, tbaVar2.H0).Q(R.raw.error, 36, ag6.a0(null, null, 2131743474, str)).j();
                                                                }
                                                                tbaVar2.f2.setLoading(false);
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
                                                    if (bj0.h().j() && h05Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = kh7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = h05Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        bj0.h().c(h05Var.a.store_product, new tw(tbaVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new du8(tbaVar, tL_inputStorePaymentGiftPremium, tL_payments_canPurchaseStore, (byte) 8));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new kba(tbaVar, b4);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        l11.u(launchActivity, h05Var.a.bot_url);
                                                        tbaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                o4b.v(i, false).e(tbaVar.Q1, tL_premiumGiftOption, tbaVar.T0(), new yjc() { // from class: jba
                                                    @Override // yjc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b5 = b4;
                                                        TLRPC.User user = X1;
                                                        tba tbaVar2 = tbaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b5) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = tbaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    pl.v1(tbaVar2.k2);
                                                                    tbaVar2.dismiss();
                                                                    pl.f3(new nw8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new c41(tbaVar2.E, tbaVar2.H0).Q(R.raw.error, 36, ag6.a0(null, null, 2131743474, str)).j();
                                                                }
                                                                tbaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = tbaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    pl.v1(tbaVar2.k2);
                                                                    tbaVar2.dismiss();
                                                                    pl.f3(new nw8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new c41(tbaVar2.E, tbaVar2.H0).Q(R.raw.error, 36, ag6.a0(null, null, 2131743474, str)).j();
                                                                }
                                                                tbaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = h05Var.b;
                                if (tLObject == null && (tLObject = h05Var.a) == null) {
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
