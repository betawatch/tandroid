// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wl2 {
    public final String a;
    public final s67 b;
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
    public wl2(vl2 vl2Var) {
        String str;
        int i;
        s67 s67Var;
        Bundle bundle;
        StringBuilder sb;
        StringBuilder sb2;
        String str2;
        String str3;
        int i2;
        str = (String) vl2Var.c;
        this.a = str;
        str.getClass();
        i = 3;
        switch (str) {
            case "image/jpeg":
            case "image/png":
                i = 4;
                s67Var = (s67) vl2Var.h;
                s67Var = s67Var == null ? new s67(i) : s67Var;
                bundle = s67Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) vl2Var.e;
                if (str2 != null) {
                    sb.append(str2);
                }
                str3 = (String) vl2Var.f;
                if (str3 != null) {
                    sb2.append(str3);
                }
                i2 = vl2Var.a;
                if (i2 != 0 && vl2Var.b != 0) {
                    s67.d(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = vl2Var.b;
                    s67.d(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i3);
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append("(");
                    sb2.append(vl2Var.a);
                    sb2.append("x");
                    sb2.append(vl2Var.b);
                    sb2.append(")");
                }
                if (sb.length() > 0) {
                    s67Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    s67Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    s67Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                s67Var = (s67) vl2Var.h;
                if (s67Var == null) {
                }
                bundle = s67Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) vl2Var.e;
                if (str2 != null) {
                }
                str3 = (String) vl2Var.f;
                if (str3 != null) {
                }
                i2 = vl2Var.a;
                if (i2 != 0) {
                    s67.d(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = vl2Var.b;
                    s67.d(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i32);
                    if (sb2.length() > 0) {
                    }
                    sb2.append("(");
                    sb2.append(vl2Var.a);
                    sb2.append("x");
                    sb2.append(vl2Var.b);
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
                    s67Var = null;
                    break;
                }
                s67Var = (s67) vl2Var.h;
                if (s67Var == null) {
                }
                bundle = s67Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) vl2Var.e;
                if (str2 != null) {
                }
                str3 = (String) vl2Var.f;
                if (str3 != null) {
                }
                i2 = vl2Var.a;
                if (i2 != 0) {
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
        }
        this.b = s67Var;
        this.c = (Uri) vl2Var.g;
        this.d = (String) vl2Var.d;
        this.e = vl2Var.a;
        this.f = vl2Var.b;
    }
}
