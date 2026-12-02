// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
