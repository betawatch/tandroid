// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wg9 {
    public final /* synthetic */ xg9 a;

    public wg9(xg9 xg9Var) {
        this.a = xg9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        xg9 xg9Var = this.a;
        xg9Var.g = string;
        xg9Var.h = bundle.getString("transferableTitle");
    }
}
