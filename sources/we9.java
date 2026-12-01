// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class we9 {
    public final rr a;
    public final qy2 b;

    public we9(rr rrVar, qy2 qy2Var) {
        rrVar.getClass();
        qy2Var.getClass();
        this.a = rrVar;
        this.b = qy2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        rr rrVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(rrVar.a).appendPath("settings");
        xj xjVar = rrVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", xjVar.c).appendQueryParameter("display_version", xjVar.b).build().toString());
    }
}
