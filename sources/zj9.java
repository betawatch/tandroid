// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zj9 {
    public final /* synthetic */ ak9 a;

    public zj9(ak9 ak9Var) {
        this.a = ak9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        ak9 ak9Var = this.a;
        ak9Var.g = string;
        ak9Var.h = bundle.getString("transferableTitle");
    }
}
