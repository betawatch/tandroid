// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vaf extends u6f {
    static {
        u6f.h(new vaf());
    }

    public static v6f i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        v6f M = v6f.M(vaf.class);
        M.H = tLObject;
        M.y = tLObject instanceof k2d ? ((k2d) tLObject).id : tLObject instanceof bxb ? -((bxb) tLObject).id : 0L;
        M.m = str;
        if (z) {
            charSequence = fj6.M0(2131750413, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        uaf uafVar = (uaf) view;
        uafVar.getClass();
        int i = yle.s6;
        ule uleVar = uafVar.f0;
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(yle.Rl, uleVar);
        if (v6fVar.e) {
            u0 = u02;
        }
        uafVar.e0 = true;
        uafVar.U = u0;
        uafVar.V = u02;
        boolean z2 = v6fVar.H == null;
        uafVar.h0 = z2;
        if (z2 && uafVar.g0 == null) {
            uafVar.g0 = yaf.m(uafVar.getContext(), uleVar);
        }
        uafVar.e(v6fVar.H, v6fVar.m, v6fVar.n, z);
    }

    @Override // u6f
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.y == v6fVar2.y && v6fVar.e == v6fVar2.e && TextUtils.equals(v6fVar.n, v6fVar2.n);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new uaf(context, uleVar);
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.y == v6fVar2.y;
    }
}
