// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yh9 {
    public final /* synthetic */ zh9 a;

    public yh9(zh9 zh9Var) {
        this.a = zh9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        zh9 zh9Var = this.a;
        zh9Var.g = string;
        zh9Var.h = bundle.getString("transferableTitle");
    }
}
