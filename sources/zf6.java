// default package

import android.text.TextUtils;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf6 implements nic, md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg6 b;

    public /* synthetic */ zf6(tg6 tg6Var, byte b) {
        this.a = b;
        this.b = tg6Var;
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tg6 tg6Var = this.b;
        bec becVar = (bec) obj;
        int i = becVar.d;
        byte b = 3;
        if (i != 1 && becVar.c != tg6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tg6Var.getParentActivity());
                alertDialog$Builder.a.S = of6.M0(2131752667, null);
                alertDialog$Builder.a.U = of6.M0(2131752668, null);
                alertDialog$Builder.j(of6.M0(2131746035, null), new zf6(tg6Var, b));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                tg6Var.showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        if (tg6Var.x != null && becVar.c != tg6Var.f) {
            tg6Var.x = null;
            tg6Var.a.g3.O(true);
            return;
        }
        ug6 ug6Var = new ug6(8);
        TLRPC.GeoPoint geoPoint = tg6Var.x;
        if (geoPoint != null) {
            TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
            tL_channelLocation.address = tg6Var.y;
            TLRPC.GeoPoint geoPoint2 = tg6Var.x;
            tL_channelLocation.geo_point = geoPoint2;
            ug6Var.I0 = tL_channelLocation;
            geoPoint = geoPoint2;
        }
        ug6Var.M0 = new x54(tg6Var, ug6Var, (byte) 21);
        if (geoPoint != null || TextUtils.isEmpty(tg6Var.y)) {
            tg6Var.presentFragment(ug6Var);
            return;
        }
        pd pdVar = new pd(3, null, tg6Var.getParentActivity());
        pdVar.j0 = false;
        pdVar.q(200L);
        Utilities.g.c(new xf6(tg6Var, ug6Var, pdVar));
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        tg6 tg6Var = this.b;
        switch (b) {
            case 1:
                tg6Var.b0();
                break;
            case 2:
                tg6Var.finishFragment();
                break;
            default:
                tg6Var.b.b(true);
                TLRPC.UserFull Y1 = tg6Var.getMessagesController().Y1(tg6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                tg6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new gg6(tg6Var, (byte) 1));
                break;
        }
    }
}
