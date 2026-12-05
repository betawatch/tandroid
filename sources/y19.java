// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx8 b;

    public /* synthetic */ y19(bx8 bx8Var, byte b) {
        this.a = b;
        this.b = bx8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bx8 bx8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = bx8Var.v0;
                RectF rectF = ProfileActivity.a7;
                profileActivity.a3(false);
                break;
            default:
                bx8Var.invalidate();
                break;
        }
    }
}
