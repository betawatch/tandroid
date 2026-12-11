// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class voa extends FragmentContextView {
    public final /* synthetic */ era X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public voa(era eraVar, Context context, e eVar, era eraVar2, ewb ewbVar) {
        super(context, eVar, eraVar2, false, ewbVar);
        this.X0 = eraVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        era eraVar = this.X0;
        eraVar.S0.j(eraVar.T0, i == 0, true);
    }
}
