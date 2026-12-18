// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zo9 {
    public final /* synthetic */ ap9 a;

    public zo9(ap9 ap9Var) {
        this.a = ap9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        ap9 ap9Var = this.a;
        ap9Var.g = string;
        ap9Var.h = bundle.getString("transferableTitle");
    }
}
