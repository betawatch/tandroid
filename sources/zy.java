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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zy(Context context, kqb kqbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = kqbVar;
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
        hw4 hw4Var;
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
                kqb kqbVar = (kqb) obj2;
                by4 by4Var = (by4) obj;
                hw4 hw4Var2 = ezVar.h2;
                if (hw4Var2 != null && !hw4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == pdc.h(ezVar.a).e()) && (arrayList = (hw4Var = ezVar.h2).h) != null) {
                        new lz(context2, kqbVar, j2, hw4Var.d, arrayList, by4Var, false).show();
                    } else {
                        new bz(context2, ezVar.a, ezVar.h2.d, null, j2, by4Var, false, false).show();
                    }
                }
                ezVar.dismiss();
                break;
            case 1:
                lz lzVar = (lz) obj3;
                ty tyVar = new ty(context, (kqb) obj2, new sy(j, true, null), lzVar.Y1);
                tyVar.show();
                tyVar.i2 = (by4) obj;
                lzVar.dismiss();
                break;
            case 2:
                new lz(this.c, (kqb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final l7a l7aVar = (l7a) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = l7aVar.T1;
                g7a g7aVar = l7aVar.o2;
                d51 d51Var = l7aVar.j2;
                if (!d51Var.R) {
                    if (l7aVar.Y1 != null) {
                        ty tyVar2 = new ty(context, l7aVar.J0, new sy(j, l7aVar.l2, l7aVar.Z0()), l7aVar.Y1);
                        tyVar2.show();
                        tyVar2.i2 = runnable;
                        gl.u1(g7aVar);
                        l7aVar.dismiss();
                        if (!l7aVar.s2) {
                            gl.e3(new c7a(l7aVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        d51Var.setLoading(true);
                        int emojiPadding = g7aVar.b.getEmojiPadding();
                        vt3 vt3Var = g7aVar.b;
                        if (emojiPadding > 0) {
                            vt3Var.k(true);
                        } else if (vt3Var.w) {
                            vt3Var.d();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            wza.v(i, false).g(l7aVar.X1, l7aVar.l2, l7aVar.m2, l7aVar.U1, l7aVar.Z0(), new a7a(l7aVar, b2));
                            break;
                        } else {
                            mx4 mx4Var = l7aVar.Z1;
                            final TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(l7aVar.U1));
                            if (X1 == null) {
                                d51Var.setLoading(false);
                                break;
                            } else {
                                if (l7aVar.n2) {
                                    TLObject tLObject2 = mx4Var.c;
                                    TLObject tLObject3 = mx4Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                on0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, l7aVar.Z0(), new qu0(l7aVar, (byte) 12), new tw9(l7aVar, X1, (byte) 2), new ak9(l7aVar, (byte) 6));
                                                break;
                                            } else {
                                                wza.v(i, false).e(l7aVar.U1, tL_premiumGiftCodeOption, l7aVar.Z0(), new zec() { // from class: b7a
                                                    @Override // zec
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = X1;
                                                        l7a l7aVar2 = l7aVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = l7aVar2.b2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    gl.u1(l7aVar2.o2);
                                                                    l7aVar2.dismiss();
                                                                    gl.e3(new cs8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new e31(l7aVar2.F, l7aVar2.J0).Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, str)).j();
                                                                }
                                                                l7aVar2.j2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = l7aVar2.b2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    gl.u1(l7aVar2.o2);
                                                                    l7aVar2.dismiss();
                                                                    gl.e3(new cs8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new e31(l7aVar2.F, l7aVar2.J0).Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, str)).j();
                                                                }
                                                                l7aVar2.j2.setLoading(false);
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
                                                    if (di0.h().j() && mx4Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = ce7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = mx4Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, di0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        di0.h().c(mx4Var.a.store_product, new gw(l7aVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new qp8(l7aVar, tL_inputStorePaymentGiftPremium, tL_payments_canPurchaseStore, (byte) 8));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new c7a(l7aVar, b3);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        n01.u(launchActivity, mx4Var.a.bot_url);
                                                        l7aVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                wza.v(i, false).e(l7aVar.U1, tL_premiumGiftOption, l7aVar.Z0(), new zec() { // from class: b7a
                                                    @Override // zec
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = X1;
                                                        l7a l7aVar2 = l7aVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = l7aVar2.b2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    gl.u1(l7aVar2.o2);
                                                                    l7aVar2.dismiss();
                                                                    gl.e3(new cs8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new e31(l7aVar2.F, l7aVar2.J0).Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, str)).j();
                                                                }
                                                                l7aVar2.j2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = l7aVar2.b2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    gl.u1(l7aVar2.o2);
                                                                    l7aVar2.dismiss();
                                                                    gl.e3(new cs8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new e31(l7aVar2.F, l7aVar2.J0).Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, str)).j();
                                                                }
                                                                l7aVar2.j2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = mx4Var.b;
                                if (tLObject == null && (tLObject = mx4Var.a) == null) {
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
