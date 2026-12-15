// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zi6 extends d6 {
    public final /* synthetic */ lj6 a;

    public zi6(lj6 lj6Var) {
        this.a = lj6Var;
    }

    @Override // d6
    public final void b(int i) {
        lj6 lj6Var = this.a;
        if (i == -1) {
            lj6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                lj6Var.D0(false);
                return;
            }
            if (i == 6) {
                lj6Var.C0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && lj6Var.F != null) {
                lj6Var.E0();
                lj6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = lj6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            lj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
