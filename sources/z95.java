// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
