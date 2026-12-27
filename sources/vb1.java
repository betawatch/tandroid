// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vb1 extends FragmentContextView {
    public final /* synthetic */ byte a1 = 0;
    public final /* synthetic */ e b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb1(h2e h2eVar, Context context, h2e h2eVar2) {
        super(context, h2eVar2, null, false, null);
        this.b1 = h2eVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        e eVar = this.b1;
        switch (b) {
            case 0:
                fc1 fc1Var = (fc1) eVar;
                fc1Var.L.j(fc1Var.M, i == 0, true);
                break;
            default:
                h2e h2eVar = (h2e) eVar;
                h2eVar.Y0.j(h2eVar.J0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb1(fc1 fc1Var, Context context, fc1 fc1Var2, tb1 tb1Var, bqd bqdVar) {
        super(context, fc1Var2, tb1Var, false, bqdVar);
        this.b1 = fc1Var;
    }
}
