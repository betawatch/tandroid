// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class wd9 {
    public final /* synthetic */ xd9 a;

    public wd9(xd9 xd9Var) {
        this.a = xd9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        xd9 xd9Var = this.a;
        xd9Var.g = string;
        xd9Var.h = bundle.getString("transferableTitle");
    }
}
