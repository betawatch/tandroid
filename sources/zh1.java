// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class zh1 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new zh1());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ai1 ai1Var = (ai1) view;
        CharSequence charSequence = v6fVar.m;
        CharSequence charSequence2 = v6fVar.n;
        ai1Var.setText(charSequence);
        ai1Var.r.setText(charSequence2);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new ai1(context, uleVar);
    }

    @Override // u6f
    public final boolean f() {
        return false;
    }
}
