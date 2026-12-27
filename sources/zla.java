// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class zla extends tk9 {
    public final /* synthetic */ ama P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zla(int i, ua3 ua3Var, ama amaVar, Context context) {
        super(1, i, ua3Var, context, false, true);
        this.P = amaVar;
    }

    @Override // tk9
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        ewb createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, vpb.a(this.P.d.r));
    }
}
