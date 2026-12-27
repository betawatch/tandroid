// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xbb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;

    public /* synthetic */ xbb(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int i;
        TLRPC.Message message;
        TLRPC.Message message2;
        byte b = this.a;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                gebVar.S1();
                break;
            case 1:
                gebVar.N1();
                break;
            case 2:
                TL_stars.TL_starGiftUnique A1 = gebVar.A1();
                if (u98.B(A1)) {
                    if (!gebVar.f1()) {
                        u98.v(gebVar.getContext(), gebVar.a, gebVar.K0, gebVar.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
                        break;
                    } else if (!u98.p(A1)) {
                        gebVar.W1();
                        break;
                    } else {
                        gebVar.X1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    gebVar.h1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique A12 = gebVar.A1();
                    if (A12 != null) {
                        if (A12.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
                            alertDialog$Builder.a.V = qo6.a0(null, null, 2131749752, gebVar.r1());
                            alertDialog$Builder.a.X = qo6.M0(2131749753, null);
                            alertDialog$Builder.j(qo6.M0(2131750312, null), new acb(gebVar, A12, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), new oga((byte) 8));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            vh7 vh7Var = gebVar.E2;
                            if (vh7Var != null && (message2 = vh7Var.k) != null) {
                                TLRPC.MessageAction messageAction = message2.action;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(gebVar.a).getCurrentTime()) {
                                        wib.r1(gebVar.getContext(), gebVar.a, null, new bcb(gebVar, A12, objArr == true ? 1 : 0), gebVar.K0);
                                        break;
                                    } else {
                                        Context context = gebVar.getContext();
                                        vh7 vh7Var2 = gebVar.E2;
                                        if (vh7Var2 != null && (message = vh7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction2 = message.action;
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                                gebVar.z2(i2 - ConnectionsManager.getInstance(gebVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift = gebVar.C2;
                                        if (savedStarGift != null) {
                                            i2 = savedStarGift.can_resell_at;
                                        }
                                        gebVar.z2(i2 - ConnectionsManager.getInstance(gebVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift2 = gebVar.C2;
                            i = savedStarGift2 != null ? savedStarGift2.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(gebVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 3:
                gebVar.Q1();
                break;
            case 4:
                qj9 x = gebVar.Z1.d[0].getImageReceiver().x();
                if (x != null && !x.m0) {
                    x.J(0, false, false);
                    x.D(false);
                    break;
                }
                break;
            case 5:
                gebVar.d2();
                break;
            case 6:
                gebVar.d2();
                break;
            case 7:
                gebVar.onBackPressed();
                break;
            default:
                gebVar.T1(false);
                break;
        }
    }
}
