// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class xaa extends fa9 {
    public final /* synthetic */ yaa M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xaa(int i, b83 b83Var, yaa yaaVar, Context context) {
        super(1, i, b83Var, context, false, true);
        this.M = yaaVar;
    }

    @Override // fa9
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        dkb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, deb.a(this.M.d.r));
    }
}
