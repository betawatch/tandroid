// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zg6 extends d6 {
    public final /* synthetic */ lh6 a;

    public zg6(lh6 lh6Var) {
        this.a = lh6Var;
    }

    @Override // d6
    public final void b(int i) {
        lh6 lh6Var = this.a;
        if (i == -1) {
            lh6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                lh6Var.C0(false);
                return;
            }
            if (i == 6) {
                lh6Var.B0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && lh6Var.F != null) {
                lh6Var.D0();
                lh6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = lh6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            lh6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
