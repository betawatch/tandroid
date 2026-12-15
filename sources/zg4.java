// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zg4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final bb7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public zg4(int i, bb7 bb7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = bb7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? xf4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean u = str != null ? ds1.u(str) : false;
        int i = this.a;
        if (!u) {
            xf4.H(i);
            u = xf4.K(this.b).exists();
        }
        this.f = u;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && xf4.H(i).U(str2)) {
            z = true;
        }
        this.g = z;
    }
}
