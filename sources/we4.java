// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class we4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final a87 d;
    public final String e;
    public boolean f;
    public boolean g;

    public we4(int i, a87 a87Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = a87Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? vd4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean t = str != null ? pp1.t(str) : false;
        int i = this.a;
        if (!t) {
            vd4.H(i);
            t = vd4.J(this.b).exists();
        }
        this.f = t;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && vd4.H(i).U(str2)) {
            z = true;
        }
        this.g = z;
    }
}
