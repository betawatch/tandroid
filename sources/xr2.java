// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class xr2 implements dz9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dz9
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                zr2 zr2Var = ((fs2) obj).x;
                zr2Var.getClass();
                HashMap hashMap = zr2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(zr2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) zr2Var.g.clone());
                return bundle;
            case 1:
                bs4 bs4Var = (bs4) obj;
                while (bs4.v(bs4Var.u())) {
                }
                bs4Var.L.e(u66.ON_STOP);
                return new Bundle();
            case 2:
                return ((bt4) obj).Y();
            default:
                return xy9.a((xy9) obj);
        }
    }
}
