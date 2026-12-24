// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wg4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final fc7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public wg4(int i, fc7 fc7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = fc7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? uf4.t(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean u = str != null ? xr1.u(str) : false;
        int i = this.a;
        if (!u) {
            uf4.I(i);
            u = uf4.L(this.b).exists();
        }
        this.f = u;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && uf4.I(i).V(str2)) {
            z = true;
        }
        this.g = z;
    }
}
