// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z42 extends FragmentContextView {
    public final /* synthetic */ FrameLayout a1;
    public final /* synthetic */ d52 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z42(d52 d52Var, Context context, e eVar, FrameLayout frameLayout, krd krdVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, krdVar);
        this.b1 = d52Var;
        this.a1 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.b1.R.j(this.a1, i == 0, true);
    }
}
