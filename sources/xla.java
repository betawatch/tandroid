// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class xla extends FragmentContextView {
    public final /* synthetic */ foa X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xla(foa foaVar, Context context, e eVar, foa foaVar2, atb atbVar) {
        super(context, eVar, foaVar2, false, atbVar);
        this.X0 = foaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        foa foaVar = this.X0;
        foaVar.S0.j(foaVar.T0, i == 0, true);
    }
}
