// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yg4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final ab7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public yg4(int i, ab7 ab7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = ab7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? wf4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean u = str != null ? ds1.u(str) : false;
        int i = this.a;
        if (!u) {
            wf4.H(i);
            u = wf4.K(this.b).exists();
        }
        this.f = u;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && wf4.H(i).U(str2)) {
            z = true;
        }
        this.g = z;
    }
}
