// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vl2 {
    public final String a;
    public final e67 b;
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
    public vl2(ul2 ul2Var) {
        String str;
        int i;
        e67 e67Var;
        Bundle bundle;
        StringBuilder sb;
        StringBuilder sb2;
        String str2;
        String str3;
        int i2;
        str = (String) ul2Var.c;
        this.a = str;
        str.getClass();
        i = 3;
        switch (str) {
            case "image/jpeg":
            case "image/png":
                i = 4;
                e67Var = (e67) ul2Var.h;
                e67Var = e67Var == null ? new e67(i) : e67Var;
                bundle = e67Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) ul2Var.e;
                if (str2 != null) {
                    sb.append(str2);
                }
                str3 = (String) ul2Var.f;
                if (str3 != null) {
                    sb2.append(str3);
                }
                i2 = ul2Var.a;
                if (i2 != 0 && ul2Var.b != 0) {
                    e67.d(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = ul2Var.b;
                    e67.d(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i3);
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append("(");
                    sb2.append(ul2Var.a);
                    sb2.append("x");
                    sb2.append(ul2Var.b);
                    sb2.append(")");
                }
                if (sb.length() > 0) {
                    e67Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    e67Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    e67Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                e67Var = (e67) ul2Var.h;
                if (e67Var == null) {
                }
                bundle = e67Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) ul2Var.e;
                if (str2 != null) {
                }
                str3 = (String) ul2Var.f;
                if (str3 != null) {
                }
                i2 = ul2Var.a;
                if (i2 != 0) {
                    e67.d(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = ul2Var.b;
                    e67.d(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i32);
                    if (sb2.length() > 0) {
                    }
                    sb2.append("(");
                    sb2.append(ul2Var.a);
                    sb2.append("x");
                    sb2.append(ul2Var.b);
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
                    e67Var = null;
                    break;
                }
                e67Var = (e67) ul2Var.h;
                if (e67Var == null) {
                }
                bundle = e67Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) ul2Var.e;
                if (str2 != null) {
                }
                str3 = (String) ul2Var.f;
                if (str3 != null) {
                }
                i2 = ul2Var.a;
                if (i2 != 0) {
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
        }
        this.b = e67Var;
        this.c = (Uri) ul2Var.g;
        this.d = (String) ul2Var.d;
        this.e = ul2Var.a;
        this.f = ul2Var.b;
    }
}
