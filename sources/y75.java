// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y75 extends UndoView {
    public final /* synthetic */ ha5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y75(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = ha5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.t2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
