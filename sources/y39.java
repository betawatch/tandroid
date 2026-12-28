// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class y39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az8 b;

    public /* synthetic */ y39(az8 az8Var, byte b) {
        this.a = b;
        this.b = az8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        az8 az8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = az8Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                break;
            default:
                az8Var.invalidate();
                break;
        }
    }
}
