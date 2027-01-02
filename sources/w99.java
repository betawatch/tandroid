// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w99 {
    public final /* synthetic */ x99 a;

    public w99(x99 x99Var) {
        this.a = x99Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        x99 x99Var = this.a;
        x99Var.g = string;
        x99Var.h = bundle.getString("transferableTitle");
    }
}
