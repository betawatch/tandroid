// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class vb8 extends a {
    public final /* synthetic */ bc8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb8(bc8 bc8Var, Activity activity) {
        super(activity, null);
        this.I1 = bc8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
