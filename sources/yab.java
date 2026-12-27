// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yab implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;

    public /* synthetic */ yab(hdb hdbVar, byte b) {
        this.a = b;
        this.b = hdbVar;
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
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                hdbVar.S1();
                break;
            case 1:
                hdbVar.N1();
                break;
            case 2:
                TL_stars.TL_starGiftUnique A1 = hdbVar.A1();
                if (w88.B(A1)) {
                    if (!hdbVar.f1()) {
                        w88.v(hdbVar.getContext(), hdbVar.a, hdbVar.K0, hdbVar.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
                        break;
                    } else if (!w88.p(A1)) {
                        hdbVar.W1();
                        break;
                    } else {
                        hdbVar.X1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    hdbVar.h1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique A12 = hdbVar.A1();
                    if (A12 != null) {
                        if (A12.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hdbVar.K0, hdbVar.getContext());
                            alertDialog$Builder.a.V = oo6.a0(null, null, 2131749752, hdbVar.r1());
                            alertDialog$Builder.a.X = oo6.M0(2131749753, null);
                            alertDialog$Builder.j(oo6.M0(2131750312, null), new bbb(hdbVar, A12, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(oo6.M0(2131752532, null), new pfa((byte) 8));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            hh7 hh7Var = hdbVar.E2;
                            if (hh7Var != null && (message2 = hh7Var.k) != null) {
                                TLRPC.MessageAction messageAction = message2.action;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(hdbVar.a).getCurrentTime()) {
                                        xhb.r1(hdbVar.getContext(), hdbVar.a, null, new cbb(hdbVar, A12, objArr == true ? 1 : 0), hdbVar.K0);
                                        break;
                                    } else {
                                        Context context = hdbVar.getContext();
                                        hh7 hh7Var2 = hdbVar.E2;
                                        if (hh7Var2 != null && (message = hh7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction2 = message.action;
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                                hdbVar.z2(i2 - ConnectionsManager.getInstance(hdbVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift = hdbVar.C2;
                                        if (savedStarGift != null) {
                                            i2 = savedStarGift.can_resell_at;
                                        }
                                        hdbVar.z2(i2 - ConnectionsManager.getInstance(hdbVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift2 = hdbVar.C2;
                            i = savedStarGift2 != null ? savedStarGift2.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(hdbVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 3:
                hdbVar.Q1();
                break;
            case 4:
                qi9 x = hdbVar.Z1.d[0].getImageReceiver().x();
                if (x != null && !x.m0) {
                    x.J(0, false, false);
                    x.D(false);
                    break;
                }
                break;
            case 5:
                hdbVar.d2();
                break;
            case 6:
                hdbVar.d2();
                break;
            case 7:
                hdbVar.onBackPressed();
                break;
            default:
                hdbVar.T1(false);
                break;
        }
    }
}
