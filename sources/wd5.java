// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wd5 extends View {
    public final /* synthetic */ uf5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd5(uf5 uf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = uf5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
