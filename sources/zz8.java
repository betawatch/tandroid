// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dv8 b;

    public /* synthetic */ zz8(dv8 dv8Var, byte b) {
        this.a = b;
        this.b = dv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dv8 dv8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = dv8Var.v0;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.Z2(false);
                break;
            default:
                dv8Var.invalidate();
                break;
        }
    }
}
