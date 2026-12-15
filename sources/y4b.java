// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b5b b;

    public /* synthetic */ y4b(b5b b5bVar, byte b) {
        this.a = b;
        this.b = b5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b5b b5bVar = this.b;
        switch (b) {
            case 0:
                b5bVar.invalidate();
                bm.f3(new y4b(b5bVar, (byte) 1));
                break;
            default:
                a5b a5bVar = b5bVar.e;
                if (a5bVar != null) {
                    b5bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((tx8) a5bVar).b;
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.r.setTranslationX(profileActivity.q2(profileActivity.U6, profileActivity.W6));
                    profileActivity.r.setTranslationY(profileActivity.r2(profileActivity.X6));
                    break;
                }
                break;
        }
    }
}
