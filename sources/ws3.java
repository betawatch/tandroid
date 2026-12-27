// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ws3 {
    public final String a;
    public final String b;
    public final String c;

    public ws3(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.isEmpty() ? str : qz6.n(str, "/", str2);
    }

    public final boolean a() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b) && TextUtils.isEmpty(this.c);
    }

    public ws3(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
