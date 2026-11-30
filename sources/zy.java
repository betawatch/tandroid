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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zy(Context context, trb trbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = trbVar;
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
                ez ezVar = (ez) obj3;
                trb trbVar = (trb) obj2;
                wy4 wy4Var = (wy4) obj;
                cx4 cx4Var2 = ezVar.h2;
                if (cx4Var2 != null && !cx4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == wec.h(ezVar.a).e()) && (arrayList = (cx4Var = ezVar.h2).h) != null) {
                        new lz(context2, trbVar, j2, cx4Var.d, arrayList, wy4Var, false).show();
                    } else {
                        new bz(context2, ezVar.a, ezVar.h2.d, null, j2, wy4Var, false, false).show();
                    }
                }
                ezVar.dismiss();
                break;
            case 1:
                lz lzVar = (lz) obj3;
                ty tyVar = new ty(context, (trb) obj2, new sy(j, true, null), lzVar.Y1);
                tyVar.show();
                tyVar.i2 = (wy4) obj;
                lzVar.dismiss();
                break;
            case 2:
                new lz(this.c, (trb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final s8a s8aVar = (s8a) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = s8aVar.T1;
                n8a n8aVar = s8aVar.o2;
                d51 d51Var = s8aVar.j2;
                if (!d51Var.R) {
                    if (s8aVar.Y1 != null) {
                        ty tyVar2 = new ty(context, s8aVar.J0, new sy(j, s8aVar.l2, s8aVar.Z0()), s8aVar.Y1);
                        tyVar2.show();
                        tyVar2.i2 = runnable;
                        hl.u1(n8aVar);
                        s8aVar.dismiss();
                        if (!s8aVar.s2) {
                            hl.e3(new j8a(s8aVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        d51Var.setLoading(true);
                        int emojiPadding = n8aVar.b.getEmojiPadding();
                        zt3 zt3Var = n8aVar.b;
                        if (emojiPadding > 0) {
                            zt3Var.k(true);
                        } else if (zt3Var.w) {
                            zt3Var.d();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            e1b.v(i, false).g(s8aVar.X1, s8aVar.l2, s8aVar.m2, s8aVar.U1, s8aVar.Z0(), new h8a(s8aVar, b2));
                            break;
                        } else {
                            hy4 hy4Var = s8aVar.Z1;
                            final TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(s8aVar.U1));
                            if (X1 == null) {
                                d51Var.setLoading(false);
                                break;
                            } else {
                                if (s8aVar.n2) {
                                    TLObject tLObject2 = hy4Var.c;
                                    TLObject tLObject3 = hy4Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                on0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, s8aVar.Z0(), new qu0(s8aVar, (byte) 12), new wu9(s8aVar, X1, (byte) 3), new hl9(s8aVar, (byte) 6));
                                                break;
                                            } else {
                                                e1b.v(i, false).e(s8aVar.U1, tL_premiumGiftCodeOption, s8aVar.Z0(), new ggc() { // from class: i8a
                                                    @Override // ggc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = X1;
                                                        s8a s8aVar2 = s8aVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = s8aVar2.b2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    hl.u1(s8aVar2.o2);
                                                                    s8aVar2.dismiss();
                                                                    hl.e3(new lt8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new e31(s8aVar2.F, s8aVar2.J0).Q(R.raw.error, 36, xd6.a0(null, null, 2131743525, str)).j();
                                                                }
                                                                s8aVar2.j2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = s8aVar2.b2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    hl.u1(s8aVar2.o2);
                                                                    s8aVar2.dismiss();
                                                                    hl.e3(new lt8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new e31(s8aVar2.F, s8aVar2.J0).Q(R.raw.error, 36, xd6.a0(null, null, 2131743525, str)).j();
                                                                }
                                                                s8aVar2.j2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else if (tLObject instanceof TLRPC.TL_premiumGiftOption) {
                                            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                                if (!g11.b()) {
                                                    if (di0.h().j() && hy4Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = ef7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = hy4Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, di0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        di0.h().c(hy4Var.a.store_product, new gw(s8aVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new yq8(s8aVar, tL_inputStorePaymentGiftPremium, tL_payments_canPurchaseStore, (byte) 8));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new j8a(s8aVar, b3);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        n01.u(launchActivity, hy4Var.a.bot_url);
                                                        s8aVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                e1b.v(i, false).e(s8aVar.U1, tL_premiumGiftOption, s8aVar.Z0(), new ggc() { // from class: i8a
                                                    @Override // ggc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = X1;
                                                        s8a s8aVar2 = s8aVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = s8aVar2.b2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    hl.u1(s8aVar2.o2);
                                                                    s8aVar2.dismiss();
                                                                    hl.e3(new lt8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new e31(s8aVar2.F, s8aVar2.J0).Q(R.raw.error, 36, xd6.a0(null, null, 2131743525, str)).j();
                                                                }
                                                                s8aVar2.j2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = s8aVar2.b2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    hl.u1(s8aVar2.o2);
                                                                    s8aVar2.dismiss();
                                                                    hl.e3(new lt8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new e31(s8aVar2.F, s8aVar2.J0).Q(R.raw.error, 36, xd6.a0(null, null, 2131743525, str)).j();
                                                                }
                                                                s8aVar2.j2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = hy4Var.b;
                                if (tLObject == null && (tLObject = hy4Var.a) == null) {
                                    d51Var.setLoading(false);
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

    public /* synthetic */ zy(oy0 oy0Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = oy0Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
