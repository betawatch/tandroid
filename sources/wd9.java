// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
