// default package

import android.location.Address;
import android.location.Geocoder;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pe6 b;
    public final /* synthetic */ qe6 c;
    public final /* synthetic */ bf d;

    public /* synthetic */ zd6(pe6 pe6Var, bf bfVar, qe6 qe6Var) {
        this.b = pe6Var;
        this.d = bfVar;
        this.c = qe6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bf bfVar = this.d;
        qe6 qe6Var = this.c;
        pe6 pe6Var = this.b;
        switch (b) {
            case 0:
                bfVar.dismiss();
                pe6Var.presentFragment(qe6Var);
                break;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(pe6Var.getParentActivity(), md6.D0().y).getFromLocationName(pe6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        zkb zkbVar = new zkb();
                        zkbVar.address = pe6Var.y;
                        fwb fwbVar = new fwb();
                        zkbVar.geo_point = fwbVar;
                        fwbVar.lat = address.getLatitude();
                        zkbVar.geo_point._long = address.getLongitude();
                        qe6Var.L0 = zkbVar;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                pm.h3(new zd6(pe6Var, bfVar, qe6Var));
                break;
        }
    }

    public /* synthetic */ zd6(pe6 pe6Var, qe6 qe6Var, bf bfVar) {
        this.b = pe6Var;
        this.c = qe6Var;
        this.d = bfVar;
    }
}
