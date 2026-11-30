// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y12 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ c22 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y12(c22 c22Var, Context context, e eVar, FrameLayout frameLayout, kqb kqbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, kqbVar);
        this.Y0 = c22Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.y.j(this.X0, i == 0, true);
    }
}
