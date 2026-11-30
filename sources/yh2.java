// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yh2 {
    public final String a;
    public final sv6 b;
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
    public yh2(xh2 xh2Var) {
        String str;
        int i;
        sv6 sv6Var;
        Bundle bundle;
        StringBuilder sb;
        StringBuilder sb2;
        String str2;
        String str3;
        int i2;
        str = (String) xh2Var.c;
        this.a = str;
        str.getClass();
        i = 3;
        switch (str) {
            case "image/jpeg":
            case "image/png":
                i = 4;
                sv6Var = (sv6) xh2Var.h;
                sv6Var = sv6Var == null ? new sv6(i) : sv6Var;
                bundle = sv6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) xh2Var.e;
                if (str2 != null) {
                    sb.append(str2);
                }
                str3 = (String) xh2Var.f;
                if (str3 != null) {
                    sb2.append(str3);
                }
                i2 = xh2Var.a;
                if (i2 != 0 && xh2Var.b != 0) {
                    sv6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = xh2Var.b;
                    sv6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i3);
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append("(");
                    sb2.append(xh2Var.a);
                    sb2.append("x");
                    sb2.append(xh2Var.b);
                    sb2.append(")");
                }
                if (sb.length() > 0) {
                    sv6Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    sv6Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    sv6Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                sv6Var = (sv6) xh2Var.h;
                if (sv6Var == null) {
                }
                bundle = sv6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) xh2Var.e;
                if (str2 != null) {
                }
                str3 = (String) xh2Var.f;
                if (str3 != null) {
                }
                i2 = xh2Var.a;
                if (i2 != 0) {
                    sv6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = xh2Var.b;
                    sv6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i32);
                    if (sb2.length() > 0) {
                    }
                    sb2.append("(");
                    sb2.append(xh2Var.a);
                    sb2.append("x");
                    sb2.append(xh2Var.b);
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
                    sv6Var = null;
                    break;
                }
                sv6Var = (sv6) xh2Var.h;
                if (sv6Var == null) {
                }
                bundle = sv6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) xh2Var.e;
                if (str2 != null) {
                }
                str3 = (String) xh2Var.f;
                if (str3 != null) {
                }
                i2 = xh2Var.a;
                if (i2 != 0) {
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
        }
        this.b = sv6Var;
        this.c = (Uri) xh2Var.g;
        this.d = (String) xh2Var.d;
        this.e = xh2Var.a;
        this.f = xh2Var.b;
    }
}
