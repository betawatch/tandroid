// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xa4 extends u6f {
    static {
        u6f.h(new xa4());
    }

    public static v6f i(String str, CharSequence charSequence, int i) {
        v6f M = v6f.M(xa4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((ya4) view).a(v6fVar.A, v6fVar.m, v6fVar.n);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new ya4(0, uleVar, context);
    }
}
