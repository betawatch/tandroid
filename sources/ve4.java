// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ve4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final z77 d;
    public final String e;
    public boolean f;
    public boolean g;

    public ve4(int i, z77 z77Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = z77Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? ud4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean t = str != null ? pp1.t(str) : false;
        int i = this.a;
        if (!t) {
            ud4.H(i);
            t = ud4.J(this.b).exists();
        }
        this.f = t;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && ud4.H(i).U(str2)) {
            z = true;
        }
        this.g = z;
    }
}
