// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xh2 {
    public final String a;
    public final qu6 b;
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
    public xh2(wh2 wh2Var) {
        String str;
        int i;
        qu6 qu6Var;
        Bundle bundle;
        StringBuilder sb;
        StringBuilder sb2;
        String str2;
        String str3;
        int i2;
        str = (String) wh2Var.c;
        this.a = str;
        str.getClass();
        i = 3;
        switch (str) {
            case "image/jpeg":
            case "image/png":
                i = 4;
                qu6Var = (qu6) wh2Var.h;
                qu6Var = qu6Var == null ? new qu6(i) : qu6Var;
                bundle = qu6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) wh2Var.e;
                if (str2 != null) {
                    sb.append(str2);
                }
                str3 = (String) wh2Var.f;
                if (str3 != null) {
                    sb2.append(str3);
                }
                i2 = wh2Var.a;
                if (i2 != 0 && wh2Var.b != 0) {
                    qu6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = wh2Var.b;
                    qu6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i3);
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append("(");
                    sb2.append(wh2Var.a);
                    sb2.append("x");
                    sb2.append(wh2Var.b);
                    sb2.append(")");
                }
                if (sb.length() > 0) {
                    qu6Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    qu6Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    qu6Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                qu6Var = (qu6) wh2Var.h;
                if (qu6Var == null) {
                }
                bundle = qu6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) wh2Var.e;
                if (str2 != null) {
                }
                str3 = (String) wh2Var.f;
                if (str3 != null) {
                }
                i2 = wh2Var.a;
                if (i2 != 0) {
                    qu6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = wh2Var.b;
                    qu6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i32);
                    if (sb2.length() > 0) {
                    }
                    sb2.append("(");
                    sb2.append(wh2Var.a);
                    sb2.append("x");
                    sb2.append(wh2Var.b);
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
                    qu6Var = null;
                    break;
                }
                qu6Var = (qu6) wh2Var.h;
                if (qu6Var == null) {
                }
                bundle = qu6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) wh2Var.e;
                if (str2 != null) {
                }
                str3 = (String) wh2Var.f;
                if (str3 != null) {
                }
                i2 = wh2Var.a;
                if (i2 != 0) {
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
        }
        this.b = qu6Var;
        this.c = (Uri) wh2Var.g;
        this.d = (String) wh2Var.d;
        this.e = wh2Var.a;
        this.f = wh2Var.b;
    }
}
