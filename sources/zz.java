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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zz(Context context, wqb wqbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = wqbVar;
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
        cx4 cx4Var;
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
                wqb wqbVar = (wqb) obj2;
                xy4 xy4Var = (xy4) obj;
                cx4 cx4Var2 = e00Var.h2;
                if (cx4Var2 != null && !cx4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == aec.h(e00Var.a).e()) && (arrayList = (cx4Var = e00Var.h2).h) != null) {
                        new m00(context2, wqbVar, j2, cx4Var.d, arrayList, xy4Var, false).show();
                    } else {
                        new b00(context2, e00Var.a, e00Var.h2.d, null, j2, xy4Var, false, false).show();
                    }
                }
                e00Var.dismiss();
                break;
            case 1:
                m00 m00Var = (m00) obj3;
                tz tzVar = new tz(context, (wqb) obj2, new sz(j, true, null), m00Var.Y1);
                tzVar.show();
                tzVar.i2 = (xy4) obj;
                m00Var.dismiss();
                break;
            case 2:
                new m00(this.c, (wqb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final s7a s7aVar = (s7a) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = s7aVar.T1;
                n7a n7aVar = s7aVar.o2;
                c61 c61Var = s7aVar.j2;
                if (!c61Var.R) {
                    if (s7aVar.Y1 != null) {
                        tz tzVar2 = new tz(context, s7aVar.J0, new sz(j, s7aVar.l2, s7aVar.Z0()), s7aVar.Y1);
                        tzVar2.show();
                        tzVar2.i2 = runnable;
                        hm.t1(n7aVar);
                        s7aVar.dismiss();
                        if (!s7aVar.s2) {
                            hm.d3(new j7a(s7aVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        c61Var.setLoading(true);
                        int emojiPadding = n7aVar.b.getEmojiPadding();
                        uu3 uu3Var = n7aVar.b;
                        if (emojiPadding > 0) {
                            uu3Var.k(true);
                        } else if (uu3Var.w) {
                            uu3Var.d();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            e0b.v(i, false).g(s7aVar.X1, s7aVar.l2, s7aVar.m2, s7aVar.U1, s7aVar.Z0(), new h7a(s7aVar, b2));
                            break;
                        } else {
                            iy4 iy4Var = s7aVar.Z1;
                            final TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(s7aVar.U1));
                            if (Y1 == null) {
                                c61Var.setLoading(false);
                                break;
                            } else {
                                if (s7aVar.n2) {
                                    TLObject tLObject2 = iy4Var.c;
                                    TLObject tLObject3 = iy4Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                oo0.m(new ArrayList(Arrays.asList(Y1)), tL_premiumGiftCodeOption, null, s7aVar.Z0(), new qv0(s7aVar, (byte) 12), new xt9(s7aVar, Y1, (byte) 3), new kk9(s7aVar, (byte) 6));
                                                break;
                                            } else {
                                                e0b.v(i, false).e(s7aVar.U1, tL_premiumGiftCodeOption, s7aVar.Z0(), new kfc() { // from class: i7a
                                                    @Override // kfc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = Y1;
                                                        s7a s7aVar2 = s7aVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = s7aVar2.b2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    hm.t1(s7aVar2.o2);
                                                                    s7aVar2.dismiss();
                                                                    hm.d3(new ms8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new d41(s7aVar2.F, s7aVar2.J0).Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, str)).j();
                                                                }
                                                                s7aVar2.j2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = s7aVar2.b2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    hm.t1(s7aVar2.o2);
                                                                    s7aVar2.dismiss();
                                                                    hm.d3(new ms8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new d41(s7aVar2.F, s7aVar2.J0).Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, str)).j();
                                                                }
                                                                s7aVar2.j2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else if (tLObject instanceof TLRPC.TL_premiumGiftOption) {
                                            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                                if (!f21.b()) {
                                                    if (dj0.h().j() && iy4Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = ye7.t1(i).r1(Y1);
                                                        tL_inputStorePaymentGiftPremium.currency = iy4Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, dj0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        dj0.h().c(iy4Var.a.store_product, new gx(s7aVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new dq8((Object) s7aVar, (Object) tL_inputStorePaymentGiftPremium, (Object) tL_payments_canPurchaseStore, (byte) 7));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new j7a(s7aVar, b3);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        m11.u(launchActivity, iy4Var.a.bot_url);
                                                        s7aVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                e0b.v(i, false).e(s7aVar.U1, tL_premiumGiftOption, s7aVar.Z0(), new kfc() { // from class: i7a
                                                    @Override // kfc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = Y1;
                                                        s7a s7aVar2 = s7aVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = s7aVar2.b2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    hm.t1(s7aVar2.o2);
                                                                    s7aVar2.dismiss();
                                                                    hm.d3(new ms8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new d41(s7aVar2.F, s7aVar2.J0).Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, str)).j();
                                                                }
                                                                s7aVar2.j2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = s7aVar2.b2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    hm.t1(s7aVar2.o2);
                                                                    s7aVar2.dismiss();
                                                                    hm.d3(new ms8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new d41(s7aVar2.F, s7aVar2.J0).Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, str)).j();
                                                                }
                                                                s7aVar2.j2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = iy4Var.b;
                                if (tLObject == null && (tLObject = iy4Var.a) == null) {
                                    c61Var.setLoading(false);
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

    public /* synthetic */ zz(nz0 nz0Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = nz0Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
