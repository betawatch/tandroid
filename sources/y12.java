// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y12 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ c22 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y12(c22 c22Var, Context context, e eVar, FrameLayout frameLayout, trb trbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, trbVar);
        this.Y0 = c22Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.y.j(this.X0, i == 0, true);
    }
}
