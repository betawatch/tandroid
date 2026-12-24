// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class veb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yeb b;

    public /* synthetic */ veb(yeb yebVar, byte b) {
        this.a = b;
        this.b = yebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yeb yebVar = this.b;
        switch (b) {
            case 0:
                yebVar.invalidate();
                cn.g3(new veb(yebVar, (byte) 1));
                break;
            default:
                xeb xebVar = yebVar.e;
                if (xebVar != null) {
                    yebVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((g69) xebVar).b;
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.r.setTranslationX(profileActivity.u2(profileActivity.Q6, profileActivity.S6));
                    profileActivity.r.setTranslationY(profileActivity.v2(profileActivity.T6));
                    break;
                }
                break;
        }
    }
}
