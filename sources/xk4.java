// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xk4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public xk4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = fib.a;
        w1f.j("ApplicationId must be set.", !(str == null || str.trim().isEmpty()));
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static xk4 a(Context context) {
        jl4 jl4Var = new jl4(context, (byte) 29);
        String l = jl4Var.l("google_app_id");
        if (TextUtils.isEmpty(l)) {
            return null;
        }
        return new xk4(l, jl4Var.l("google_api_key"), jl4Var.l("firebase_database_url"), jl4Var.l("ga_trackingId"), jl4Var.l("gcm_defaultSenderId"), jl4Var.l("google_storage_bucket"), jl4Var.l("recaptcha_site_key"), jl4Var.l("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xk4)) {
            return false;
        }
        xk4 xk4Var = (xk4) obj;
        return Objects.equals(this.b, xk4Var.b) && Objects.equals(this.a, xk4Var.a) && Objects.equals(this.c, xk4Var.c) && Objects.equals(this.d, xk4Var.d) && Objects.equals(this.e, xk4Var.e) && Objects.equals(this.f, xk4Var.f) && Objects.equals(this.g, xk4Var.g) && Objects.equals(this.h, xk4Var.h);
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        ap4 ap4Var = new ap4(this);
        ap4Var.a(this.b, "applicationId");
        ap4Var.a(this.a, "apiKey");
        ap4Var.a(this.c, "databaseUrl");
        ap4Var.a(this.e, "gcmSenderId");
        ap4Var.a(this.f, "storageBucket");
        ap4Var.a(this.g, "recaptchaSiteKey");
        ap4Var.a(this.h, "projectId");
        return ap4Var.toString();
    }
}
