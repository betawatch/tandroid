// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vd9 {
    public final /* synthetic */ wd9 a;

    public vd9(wd9 wd9Var) {
        this.a = wd9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        wd9 wd9Var = this.a;
        wd9Var.g = string;
        wd9Var.h = bundle.getString("transferableTitle");
    }
}
