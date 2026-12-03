// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b1b b;

    public /* synthetic */ y0b(b1b b1bVar, byte b) {
        this.a = b;
        this.b = b1bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b1b b1bVar = this.b;
        switch (b) {
            case 0:
                b1bVar.invalidate();
                ol.d3(new y0b(b1bVar, (byte) 1));
                break;
            default:
                a1b a1bVar = b1bVar.e;
                if (a1bVar != null) {
                    b1bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((ku8) a1bVar).b;
                    RectF rectF = ProfileActivity.Z6;
                    profileActivity.r.setTranslationX(profileActivity.g2(profileActivity.B6, profileActivity.D6));
                    profileActivity.r.setTranslationY(profileActivity.h2(profileActivity.E6));
                    break;
                }
                break;
        }
    }
}
