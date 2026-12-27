// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wb1 extends FragmentContextView {
    public final /* synthetic */ byte a1 = 0;
    public final /* synthetic */ e b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb1(u3e u3eVar, Context context, u3e u3eVar2) {
        super(context, u3eVar2, null, false, null);
        this.b1 = u3eVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        e eVar = this.b1;
        switch (b) {
            case 0:
                gc1 gc1Var = (gc1) eVar;
                gc1Var.L.j(gc1Var.M, i == 0, true);
                break;
            default:
                u3e u3eVar = (u3e) eVar;
                u3eVar.Y0.j(u3eVar.J0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb1(gc1 gc1Var, Context context, gc1 gc1Var2, ub1 ub1Var, krd krdVar) {
        super(context, gc1Var2, ub1Var, false, krdVar);
        this.b1 = gc1Var;
    }
}
