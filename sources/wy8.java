// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zt8 b;

    public /* synthetic */ wy8(zt8 zt8Var, byte b) {
        this.a = b;
        this.b = zt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zt8 zt8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = zt8Var.v0;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.Z2(false);
                break;
            default:
                zt8Var.invalidate();
                break;
        }
    }
}
