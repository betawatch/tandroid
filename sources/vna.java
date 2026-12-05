// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vna extends FragmentContextView {
    public final /* synthetic */ bqa X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vna(bqa bqaVar, Context context, e eVar, bqa bqaVar2, hvb hvbVar) {
        super(context, eVar, bqaVar2, false, hvbVar);
        this.X0 = bqaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        bqa bqaVar = this.X0;
        bqaVar.S0.j(bqaVar.T0, i == 0, true);
    }
}
