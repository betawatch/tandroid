// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vj5 extends View {
    public final /* synthetic */ ul5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = ul5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.E0();
        }
    }
}
