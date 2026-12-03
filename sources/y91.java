// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y91 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 0;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y91(q5c q5cVar, Context context, q5c q5cVar2) {
        super(context, q5cVar2, null, false, null);
        this.Y0 = q5cVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                ia1 ia1Var = (ia1) eVar;
                ia1Var.I.j(ia1Var.J, i == 0, true);
                break;
            default:
                q5c q5cVar = (q5c) eVar;
                q5cVar.V0.j(q5cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y91(ia1 ia1Var, Context context, ia1 ia1Var2, w91 w91Var, rtb rtbVar) {
        super(context, ia1Var2, w91Var, false, rtbVar);
        this.Y0 = ia1Var;
    }
}
