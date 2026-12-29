// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zb extends u6f {
    static {
        u6f.h(new zb());
    }

    public static v6f i(int i, int i2, CharSequence charSequence, String str) {
        v6f M = v6f.M(zb.class);
        M.d = i;
        M.A = i2;
        M.k = R.drawable.filled_earn_stars;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((ac) view).a(v6fVar.A, v6fVar.k, v6fVar.m, v6fVar.n);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new ac(context, uleVar);
    }
}
