// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zj9 {
    public final dt a;
    public final jz2 b;

    public zj9(dt dtVar, jz2 jz2Var) {
        dtVar.getClass();
        jz2Var.getClass();
        this.a = dtVar;
        this.b = jz2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        dt dtVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(dtVar.a).appendPath("settings");
        el elVar = dtVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", elVar.c).appendQueryParameter("display_version", elVar.b).build().toString());
    }
}
