// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class we8 extends a {
    public final /* synthetic */ cf8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we8(cf8 cf8Var, Activity activity) {
        super(activity, null);
        this.I1 = cf8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
