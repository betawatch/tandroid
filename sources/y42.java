// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y42 extends FragmentContextView {
    public final /* synthetic */ FrameLayout a1;
    public final /* synthetic */ c52 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y42(c52 c52Var, Context context, e eVar, FrameLayout frameLayout, bqd bqdVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, bqdVar);
        this.b1 = c52Var;
        this.a1 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.b1.R.j(this.a1, i == 0, true);
    }
}
