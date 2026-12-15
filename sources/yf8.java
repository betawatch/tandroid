// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yf8 extends a {
    public final /* synthetic */ eg8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf8(eg8 eg8Var, Activity activity) {
        super(activity, null);
        this.I1 = eg8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
