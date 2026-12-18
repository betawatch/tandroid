// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ycb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bdb b;

    public /* synthetic */ ycb(bdb bdbVar, byte b) {
        this.a = b;
        this.b = bdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bdb bdbVar = this.b;
        switch (b) {
            case 0:
                bdbVar.invalidate();
                cm.f3(new ycb(bdbVar, (byte) 1));
                break;
            default:
                adb adbVar = bdbVar.e;
                if (adbVar != null) {
                    bdbVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((s49) adbVar).b;
                    RectF rectF = ProfileActivity.v7;
                    profileActivity.r.setTranslationX(profileActivity.x2(profileActivity.X6, profileActivity.Z6));
                    profileActivity.r.setTranslationY(profileActivity.y2(profileActivity.a7));
                    break;
                }
                break;
        }
    }
}
