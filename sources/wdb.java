// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zdb b;

    public /* synthetic */ wdb(zdb zdbVar, byte b) {
        this.a = b;
        this.b = zdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zdb zdbVar = this.b;
        switch (b) {
            case 0:
                zdbVar.invalidate();
                cn.g3(new wdb(zdbVar, (byte) 1));
                break;
            default:
                ydb ydbVar = zdbVar.e;
                if (ydbVar != null) {
                    zdbVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((h59) ydbVar).b;
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.r.setTranslationX(profileActivity.u2(profileActivity.Q6, profileActivity.S6));
                    profileActivity.r.setTranslationY(profileActivity.v2(profileActivity.T6));
                    break;
                }
                break;
        }
    }
}
