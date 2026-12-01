// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xla extends FragmentContextView {
    public final /* synthetic */ eoa X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xla(eoa eoaVar, Context context, e eVar, eoa eoaVar2, ysb ysbVar) {
        super(context, eVar, eoaVar2, false, ysbVar);
        this.X0 = eoaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        eoa eoaVar = this.X0;
        eoaVar.S0.j(eoaVar.T0, i == 0, true);
    }
}
