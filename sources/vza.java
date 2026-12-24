// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vza extends FragmentContextView {
    public final /* synthetic */ a2b a1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vza(a2b a2bVar, Context context, e eVar, a2b a2bVar2, h8c h8cVar) {
        super(context, eVar, a2bVar2, false, h8cVar);
        this.a1 = a2bVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        a2b a2bVar = this.a1;
        a2bVar.G0.j(a2bVar.H0, i == 0, true);
    }
}
