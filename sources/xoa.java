// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xoa extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new xoa());
    }

    public static v6f i(sv6 sv6Var, vbf vbfVar) {
        v6f M = v6f.M(xoa.class);
        M.H = sv6Var;
        M.I = vbfVar;
        return M;
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        yoa yoaVar = (yoa) view;
        Object obj = v6fVar.H;
        if (obj instanceof dc7) {
            yoaVar.f((dc7) obj, z);
        } else if (obj instanceof sv6) {
            sv6 sv6Var = (sv6) obj;
            yoaVar.setTag(sv6Var);
            yoaVar.f(sv6Var.e, z);
        }
        Object obj2 = v6fVar.I;
        if (obj2 instanceof vbf) {
            yoaVar.setNeedPlayMessageListener((vbf) obj2);
        }
        yoaVar.e(v6fVar.e, false);
    }

    @Override // u6f
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d && v6fVar.H == v6fVar2.H;
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        yoa yoaVar = new yoa(0, uleVar, context);
        yoaVar.setCheckForButtonPress(true);
        return yoaVar;
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d && v6fVar.H == v6fVar2.H;
    }
}
