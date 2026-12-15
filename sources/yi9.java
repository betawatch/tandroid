// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yi9 {
    public final rs a;
    public final d03 b;

    public yi9(rs rsVar, d03 d03Var) {
        rsVar.getClass();
        d03Var.getClass();
        this.a = rsVar;
        this.b = d03Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        rs rsVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(rsVar.a).appendPath("settings");
        sk skVar = rsVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", skVar.c).appendQueryParameter("display_version", skVar.b).build().toString());
    }
}
