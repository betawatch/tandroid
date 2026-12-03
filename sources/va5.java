// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class va5 extends UndoView {
    public final /* synthetic */ fd5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = fd5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
