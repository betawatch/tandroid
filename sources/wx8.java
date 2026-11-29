// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at8 b;

    public /* synthetic */ wx8(at8 at8Var, byte b) {
        this.a = b;
        this.b = at8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        at8 at8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = at8Var.v0;
                RectF rectF = ProfileActivity.e7;
                profileActivity.d3(false);
                break;
            default:
                at8Var.invalidate();
                break;
        }
    }
}
