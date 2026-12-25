// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vya extends FragmentContextView {
    public final /* synthetic */ a1b a1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vya(a1b a1bVar, Context context, e eVar, a1b a1bVar2, z6c z6cVar) {
        super(context, eVar, a1bVar2, false, z6cVar);
        this.a1 = a1bVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        a1b a1bVar = this.a1;
        a1bVar.G0.j(a1bVar.H0, i == 0, true);
    }
}
