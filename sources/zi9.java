// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zi9 {
    public final /* synthetic */ aj9 a;

    public zi9(aj9 aj9Var) {
        this.a = aj9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        aj9 aj9Var = this.a;
        aj9Var.g = string;
        aj9Var.h = bundle.getString("transferableTitle");
    }
}
