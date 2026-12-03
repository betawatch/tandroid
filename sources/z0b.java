// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c1b b;

    public /* synthetic */ z0b(c1b c1bVar, byte b) {
        this.a = b;
        this.b = c1bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c1b c1bVar = this.b;
        switch (b) {
            case 0:
                c1bVar.invalidate();
                pl.e3(new z0b(c1bVar, (byte) 1));
                break;
            default:
                b1b b1bVar = c1bVar.e;
                if (b1bVar != null) {
                    c1bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((lu8) b1bVar).b;
                    RectF rectF = ProfileActivity.a7;
                    profileActivity.r.setTranslationX(profileActivity.g2(profileActivity.C6, profileActivity.E6));
                    profileActivity.r.setTranslationY(profileActivity.h2(profileActivity.F6));
                    break;
                }
                break;
        }
    }
}
