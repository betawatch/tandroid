// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class xba extends sb9 {
    public final /* synthetic */ yba P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xba(int i, x73 x73Var, yba ybaVar, Context context) {
        super(1, i, x73Var, context, false, true);
        this.P = ybaVar;
    }

    @Override // sb9
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        qkb createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, leb.a(this.P.d.r));
    }
}
