// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vs3 {
    public final String a;
    public final String b;
    public final String c;

    public vs3(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.isEmpty() ? str : cz6.n(str, "/", str2);
    }

    public final boolean a() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b) && TextUtils.isEmpty(this.c);
    }

    public vs3(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
