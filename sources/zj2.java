// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zj2 {
    public final String a;
    public final uz6 b;
    public final Uri c;
    public final String d;
    public final int e;
    public final int f;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zj2(yj2 yj2Var) {
        String str;
        int i;
        uz6 uz6Var;
        Bundle bundle;
        StringBuilder sb;
        StringBuilder sb2;
        String str2;
        String str3;
        int i2;
        str = (String) yj2Var.c;
        this.a = str;
        str.getClass();
        i = 3;
        switch (str) {
            case "image/jpeg":
            case "image/png":
                i = 4;
                uz6Var = (uz6) yj2Var.h;
                uz6Var = uz6Var == null ? new uz6(i) : uz6Var;
                bundle = uz6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) yj2Var.e;
                if (str2 != null) {
                    sb.append(str2);
                }
                str3 = (String) yj2Var.f;
                if (str3 != null) {
                    sb2.append(str3);
                }
                i2 = yj2Var.a;
                if (i2 != 0 && yj2Var.b != 0) {
                    uz6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = yj2Var.b;
                    uz6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i3);
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append("(");
                    sb2.append(yj2Var.a);
                    sb2.append("x");
                    sb2.append(yj2Var.b);
                    sb2.append(")");
                }
                if (sb.length() > 0) {
                    uz6Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    uz6Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    uz6Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                uz6Var = (uz6) yj2Var.h;
                if (uz6Var == null) {
                }
                bundle = uz6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) yj2Var.e;
                if (str2 != null) {
                }
                str3 = (String) yj2Var.f;
                if (str3 != null) {
                }
                i2 = yj2Var.a;
                if (i2 != 0) {
                    uz6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = yj2Var.b;
                    uz6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i32);
                    if (sb2.length() > 0) {
                    }
                    sb2.append("(");
                    sb2.append(yj2Var.a);
                    sb2.append("x");
                    sb2.append(yj2Var.b);
                    sb2.append(")");
                    break;
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
            default:
                if (!str.startsWith("audio/")) {
                    uz6Var = null;
                    break;
                }
                uz6Var = (uz6) yj2Var.h;
                if (uz6Var == null) {
                }
                bundle = uz6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) yj2Var.e;
                if (str2 != null) {
                }
                str3 = (String) yj2Var.f;
                if (str3 != null) {
                }
                i2 = yj2Var.a;
                if (i2 != 0) {
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
        }
        this.b = uz6Var;
        this.c = (Uri) yj2Var.g;
        this.d = (String) yj2Var.d;
        this.e = yj2Var.a;
        this.f = yj2Var.b;
    }
}
