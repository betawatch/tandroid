// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class zb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w69 b;

    public /* synthetic */ zb9(w69 w69Var, byte b) {
        this.a = b;
        this.b = w69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w69 w69Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = w69Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                break;
            default:
                w69Var.invalidate();
                break;
        }
    }
}
