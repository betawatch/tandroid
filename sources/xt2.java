// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xt2 implements jaa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xt2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jaa
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                zt2 zt2Var = ((fu2) obj).x;
                zt2Var.getClass();
                HashMap hashMap = zt2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(zt2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) zt2Var.g.clone());
                return bundle;
            case 1:
                dx4 dx4Var = (dx4) obj;
                while (dx4.u(dx4Var.s())) {
                }
                dx4Var.O.e(ue6.ON_STOP);
                return new Bundle();
            case 2:
                return ((dy4) obj).Y();
            default:
                return daa.a((daa) obj);
        }
    }
}
