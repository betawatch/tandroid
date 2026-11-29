// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wi2 {
    public final String a;
    public final kv6 b;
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
    public wi2(vi2 vi2Var) {
        String str;
        int i;
        kv6 kv6Var;
        Bundle bundle;
        StringBuilder sb;
        StringBuilder sb2;
        String str2;
        String str3;
        int i2;
        str = (String) vi2Var.c;
        this.a = str;
        str.getClass();
        i = 3;
        switch (str) {
            case "image/jpeg":
            case "image/png":
                i = 4;
                kv6Var = (kv6) vi2Var.h;
                kv6Var = kv6Var == null ? new kv6(i) : kv6Var;
                bundle = kv6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) vi2Var.e;
                if (str2 != null) {
                    sb.append(str2);
                }
                str3 = (String) vi2Var.f;
                if (str3 != null) {
                    sb2.append(str3);
                }
                i2 = vi2Var.a;
                if (i2 != 0 && vi2Var.b != 0) {
                    kv6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = vi2Var.b;
                    kv6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i3);
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append("(");
                    sb2.append(vi2Var.a);
                    sb2.append("x");
                    sb2.append(vi2Var.b);
                    sb2.append(")");
                }
                if (sb.length() > 0) {
                    kv6Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    kv6Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    kv6Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                kv6Var = (kv6) vi2Var.h;
                if (kv6Var == null) {
                }
                bundle = kv6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) vi2Var.e;
                if (str2 != null) {
                }
                str3 = (String) vi2Var.f;
                if (str3 != null) {
                }
                i2 = vi2Var.a;
                if (i2 != 0) {
                    kv6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = vi2Var.b;
                    kv6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i32);
                    if (sb2.length() > 0) {
                    }
                    sb2.append("(");
                    sb2.append(vi2Var.a);
                    sb2.append("x");
                    sb2.append(vi2Var.b);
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
                    kv6Var = null;
                    break;
                }
                kv6Var = (kv6) vi2Var.h;
                if (kv6Var == null) {
                }
                bundle = kv6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) vi2Var.e;
                if (str2 != null) {
                }
                str3 = (String) vi2Var.f;
                if (str3 != null) {
                }
                i2 = vi2Var.a;
                if (i2 != 0) {
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
        }
        this.b = kv6Var;
        this.c = (Uri) vi2Var.g;
        this.d = (String) vi2Var.d;
        this.e = vi2Var.a;
        this.f = vi2Var.b;
    }
}
