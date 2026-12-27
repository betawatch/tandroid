// default package

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ up6 b;
    public final /* synthetic */ vp6 c;
    public final /* synthetic */ df d;

    public /* synthetic */ yo6(up6 up6Var, df dfVar, vp6 vp6Var) {
        this.b = up6Var;
        this.d = dfVar;
        this.c = vp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        df dfVar = this.d;
        vp6 vp6Var = this.c;
        up6 up6Var = this.b;
        switch (b) {
            case 0:
                dfVar.dismiss();
                up6Var.presentFragment(vp6Var);
                break;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(up6Var.getParentActivity(), oo6.D0().y).getFromLocationName(up6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        u0c u0cVar = new u0c();
                        u0cVar.address = up6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        u0cVar.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        u0cVar.geo_point._long = address.getLongitude();
                        vp6Var.L0 = u0cVar;
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                an.h3(new yo6(up6Var, dfVar, vp6Var));
                break;
        }
    }

    public /* synthetic */ yo6(up6 up6Var, vp6 vp6Var, df dfVar) {
        this.b = up6Var;
        this.c = vp6Var;
        this.d = dfVar;
    }
}
