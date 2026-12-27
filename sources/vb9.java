// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r69 b;

    public /* synthetic */ vb9(r69 r69Var, byte b) {
        this.a = b;
        this.b = r69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r69 r69Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = r69Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                break;
            default:
                r69Var.invalidate();
                break;
        }
    }
}
