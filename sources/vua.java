// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vua extends jdc {
    public final /* synthetic */ ava Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vua(ava avaVar, ra9 ra9Var, Context context, int i, wl8 wl8Var, trb trbVar) {
        super(ra9Var, context, i, 0, true, wl8Var, trbVar);
        this.Q = avaVar;
    }

    @Override // jdc, xa9
    public final void t(ub9 ub9Var, int i) {
        super.t(ub9Var, i);
        View view = ub9Var.a;
        if (view instanceof yua) {
            yua yuaVar = (yua) view;
            wua wuaVar = yuaVar.w;
            boolean b1 = this.Q.b1(wuaVar);
            yuaVar.c.f(b1, false);
            yuaVar.r.a(b1, false);
            yuaVar.setOnClickListener(new b19(this, wuaVar, (byte) 16));
        }
    }
}
