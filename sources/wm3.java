// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wm3 {
    public final String a;
    public final String b;
    public final String c;

    public wm3(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.isEmpty() ? str : tm6.p(str, "/", str2);
    }

    public final boolean a() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b) && TextUtils.isEmpty(this.c);
    }

    public wm3(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
