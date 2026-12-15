// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xd5 extends View {
    public final /* synthetic */ vf5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd5(vf5 vf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = vf5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
