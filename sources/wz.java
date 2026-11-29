// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zx0 b;

    public /* synthetic */ wz(zx0 zx0Var, byte b) {
        this.a = b;
        this.b = zx0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zx0 zx0Var = this.b;
        switch (b) {
            case 0:
                zx0Var.run();
                break;
            default:
                RectF rectF = ProfileActivity.e7;
                zx0Var.run();
                break;
        }
    }
}
