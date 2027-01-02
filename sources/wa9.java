// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wa9 {
    public final ft a;
    public final uw2 b;

    public wa9(ft ftVar, uw2 uw2Var) {
        ftVar.getClass();
        uw2Var.getClass();
        this.a = ftVar;
        this.b = uw2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        ft ftVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(ftVar.a).appendPath("settings");
        gl glVar = ftVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", glVar.c).appendQueryParameter("display_version", glVar.b).build().toString());
    }
}
