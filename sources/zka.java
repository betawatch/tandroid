// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class zka extends tj9 {
    public final /* synthetic */ ala P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zka(int i, ta3 ta3Var, ala alaVar, Context context) {
        super(1, i, ta3Var, context, false, true);
        this.P = alaVar;
    }

    @Override // tj9
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        gvb createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, vob.a(this.P.d.r));
    }
}
