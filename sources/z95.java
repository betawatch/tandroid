// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class z95 extends UndoView {
    public final /* synthetic */ jc5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z95(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = jc5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
