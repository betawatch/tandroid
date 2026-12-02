// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
