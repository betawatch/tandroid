// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t79 b;

    public /* synthetic */ yc9(t79 t79Var, byte b) {
        this.a = b;
        this.b = t79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t79 t79Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = t79Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                break;
            default:
                t79Var.invalidate();
                break;
        }
    }
}
