// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yd5 extends UndoView {
    public final /* synthetic */ jg5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = jg5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
