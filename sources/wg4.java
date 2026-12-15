// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wg4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final xa7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public wg4(int i, xa7 xa7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = xa7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? uf4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean u = str != null ? ds1.u(str) : false;
        int i = this.a;
        if (!u) {
            uf4.H(i);
            u = uf4.K(this.b).exists();
        }
        this.f = u;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && uf4.H(i).U(str2)) {
            z = true;
        }
        this.g = z;
    }
}
