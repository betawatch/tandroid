// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ya1 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new ya1());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        za1 za1Var = (za1) view;
        bxb bxbVar = (bxb) v6fVar.H;
        View.OnClickListener onClickListener = v6fVar.E;
        za1Var.c = bxbVar;
        d69 d69Var = za1Var.b;
        d69Var.setTag(Long.valueOf(bxbVar.id));
        za1Var.a.w(bxbVar, null, null, (!qe2.T(bxbVar) || bxbVar.megagroup) ? bxbVar.has_geo ? fj6.M0(2131748248, null) : !qe2.t0(bxbVar) ? fj6.M0(2131748247, null).toLowerCase() : fj6.M0(2131748244, null).toLowerCase() : !qe2.t0(bxbVar) ? fj6.M0(2131752258, null).toLowerCase() : fj6.M0(2131752247, null).toLowerCase(), false, false);
        d69Var.setOnClickListener(onClickListener);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new za1(context);
    }
}
