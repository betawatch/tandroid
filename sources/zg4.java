// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zg4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final db7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public zg4(int i, db7 db7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = db7Var;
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
