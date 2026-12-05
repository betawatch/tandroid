// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class z91 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 1;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z91(f7c f7cVar, Context context, f7c f7cVar2) {
        super(context, f7cVar2, null, false, null);
        this.Y0 = f7cVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                ja1 ja1Var = (ja1) eVar;
                ja1Var.I.j(ja1Var.J, i == 0, true);
                break;
            default:
                f7c f7cVar = (f7c) eVar;
                f7cVar.V0.j(f7cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z91(ja1 ja1Var, Context context, ja1 ja1Var2, x91 x91Var, hvb hvbVar) {
        super(context, ja1Var2, x91Var, false, hvbVar);
        this.Y0 = ja1Var;
    }
}
