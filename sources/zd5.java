// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zd5 extends View {
    public final /* synthetic */ xf5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd5(xf5 xf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = xf5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
