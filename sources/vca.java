// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class vca extends ic9 {
    public final /* synthetic */ wca M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vca(int i, s83 s83Var, wca wcaVar, Context context) {
        super(1, i, s83Var, context, false, true);
        this.M = wcaVar;
    }

    @Override // ic9
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        smb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, mgb.a(this.M.d.r));
    }
}
