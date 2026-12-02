// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
