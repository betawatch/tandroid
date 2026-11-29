// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wta extends ncc {
    public final /* synthetic */ bua Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wta(bua buaVar, u99 u99Var, Context context, int i, tl8 tl8Var, wqb wqbVar) {
        super(u99Var, context, i, 0, true, tl8Var, wqbVar);
        this.Q = buaVar;
    }

    @Override // ncc, aa9
    public final void t(xa9 xa9Var, int i) {
        super.t(xa9Var, i);
        View view = xa9Var.a;
        if (view instanceof zta) {
            zta ztaVar = (zta) view;
            xta xtaVar = ztaVar.w;
            boolean b1 = this.Q.b1(xtaVar);
            ztaVar.c.f(b1, false);
            ztaVar.r.a(b1, false);
            ztaVar.setOnClickListener(new y09(this, xtaVar, (byte) 15));
        }
    }
}
