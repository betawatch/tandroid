// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a7b b;

    public /* synthetic */ x6b(a7b a7bVar, byte b) {
        this.a = b;
        this.b = a7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a7b a7bVar = this.b;
        switch (b) {
            case 0:
                a7bVar.invalidate();
                bm.g3(new x6b(a7bVar, (byte) 1));
                break;
            default:
                z6b z6bVar = a7bVar.e;
                if (z6bVar != null) {
                    a7bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((oz8) z6bVar).b;
                    RectF rectF = ProfileActivity.g7;
                    profileActivity.r.setTranslationX(profileActivity.m2(profileActivity.I6, profileActivity.K6));
                    profileActivity.r.setTranslationY(profileActivity.n2(profileActivity.L6));
                    break;
                }
                break;
        }
    }
}
