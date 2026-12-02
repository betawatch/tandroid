// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
