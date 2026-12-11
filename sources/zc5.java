// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zc5 extends View {
    public final /* synthetic */ xe5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = xe5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
