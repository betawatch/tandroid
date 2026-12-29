// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w2g implements qs2, kw3 {
    public /* synthetic */ w2g(Context context) {
    }

    @Override // kw3
    public final qe0 a(Context context, String str, jw3 jw3Var) {
        qe0 qe0Var = new qe0();
        int a = jw3Var.a(context, str, true);
        qe0Var.b = a;
        if (a != 0) {
            qe0Var.c = 1;
            return qe0Var;
        }
        int b = jw3Var.b(context, str);
        qe0Var.a = b;
        if (b != 0) {
            qe0Var.c = -1;
        }
        return qe0Var;
    }

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        return new x84(vn2Var.e(fo7.class));
    }
}
