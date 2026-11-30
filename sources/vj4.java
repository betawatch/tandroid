// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vj4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public vj4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = tfb.a;
        vye.j("ApplicationId must be set.", !(str == null || str.trim().isEmpty()));
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static vj4 a(Context context) {
        vn4 vn4Var = new vn4(context, (byte) 27);
        String C = vn4Var.C("google_app_id");
        if (TextUtils.isEmpty(C)) {
            return null;
        }
        return new vj4(C, vn4Var.C("google_api_key"), vn4Var.C("firebase_database_url"), vn4Var.C("ga_trackingId"), vn4Var.C("gcm_defaultSenderId"), vn4Var.C("google_storage_bucket"), vn4Var.C("recaptcha_site_key"), vn4Var.C("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vj4)) {
            return false;
        }
        vj4 vj4Var = (vj4) obj;
        return Objects.equals(this.b, vj4Var.b) && Objects.equals(this.a, vj4Var.a) && Objects.equals(this.c, vj4Var.c) && Objects.equals(this.d, vj4Var.d) && Objects.equals(this.e, vj4Var.e) && Objects.equals(this.f, vj4Var.f) && Objects.equals(this.g, vj4Var.g) && Objects.equals(this.h, vj4Var.h);
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        rn4 rn4Var = new rn4(this);
        rn4Var.a(this.b, "applicationId");
        rn4Var.a(this.a, "apiKey");
        rn4Var.a(this.c, "databaseUrl");
        rn4Var.a(this.e, "gcmSenderId");
        rn4Var.a(this.f, "storageBucket");
        rn4Var.a(this.g, "recaptchaSiteKey");
        rn4Var.a(this.h, "projectId");
        return rn4Var.toString();
    }
}
