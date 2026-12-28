// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xa1 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new xa1());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ya1 ya1Var = (ya1) view;
        tub tubVar = (tub) d3fVar.H;
        View.OnClickListener onClickListener = d3fVar.E;
        ya1Var.c = tubVar;
        l49 l49Var = ya1Var.b;
        l49Var.setTag(Long.valueOf(tubVar.id));
        ya1Var.a.w(tubVar, null, null, (!pe2.T(tubVar) || tubVar.megagroup) ? tubVar.has_geo ? ki6.M0(2131748281, null) : !pe2.t0(tubVar) ? ki6.M0(2131748280, null).toLowerCase() : ki6.M0(2131748277, null).toLowerCase() : !pe2.t0(tubVar) ? ki6.M0(2131752258, null).toLowerCase() : ki6.M0(2131752247, null).toLowerCase(), false, false);
        l49Var.setOnClickListener(onClickListener);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new ya1(context);
    }
}
