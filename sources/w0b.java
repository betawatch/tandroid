// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;

    public /* synthetic */ w0b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0111  */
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
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.K1();
                break;
            case 1:
                TL_stars.TL_starGiftUnique x1 = d3bVar.x1();
                if (q08.A(x1)) {
                    if (!d3bVar.c1()) {
                        q08.v(d3bVar.getContext(), d3bVar.a, d3bVar.H0, d3bVar.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(x1.fixed_sale));
                        break;
                    } else if (!q08.p(x1)) {
                        d3bVar.T1();
                        break;
                    } else {
                        d3bVar.U1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    d3bVar.e1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique x12 = d3bVar.x1();
                    if (x12 != null) {
                        if (x12.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d3bVar.H0, d3bVar.getContext());
                            String a0 = jh6.a0(null, null, 2131749827, d3bVar.o1());
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = a0;
                            ceVar.U = jh6.M0(2131749828, null);
                            alertDialog$Builder.j(jh6.M0(2131750387, null), new z0b(d3bVar, x12, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), new sma((byte) 1));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            ca7 ca7Var = d3bVar.B2;
                            if (ca7Var != null && (message2 = ca7Var.k) != null) {
                                TLRPC.MessageAction messageAction = message2.action;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(d3bVar.a).getCurrentTime()) {
                                        t7b.k1(d3bVar.getContext(), d3bVar.a, null, new a1b(d3bVar, x12, objArr == true ? 1 : 0), d3bVar.H0);
                                        break;
                                    } else {
                                        Context context = d3bVar.getContext();
                                        ca7 ca7Var2 = d3bVar.B2;
                                        if (ca7Var2 != null && (message = ca7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction2 = message.action;
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                                d3bVar.t2(i2 - ConnectionsManager.getInstance(d3bVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift = d3bVar.z2;
                                        if (savedStarGift != null) {
                                            i2 = savedStarGift.can_resell_at;
                                        }
                                        d3bVar.t2(i2 - ConnectionsManager.getInstance(d3bVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift2 = d3bVar.z2;
                            i = savedStarGift2 != null ? savedStarGift2.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(d3bVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 2:
                d3bVar.N1();
                break;
            case 3:
                d3bVar.a2();
                break;
            case 4:
                d3bVar.a2();
                break;
            case 5:
                d3bVar.onBackPressed();
                break;
            case 6:
                d3bVar.Q1(false);
                break;
            default:
                d3bVar.c2();
                break;
        }
    }
}
