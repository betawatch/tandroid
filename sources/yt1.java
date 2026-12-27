// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yt1 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ rx1 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt1(rx1 rx1Var, Context context, rx1 rx1Var2, krd krdVar, byte b) {
        super(context, rx1Var2, null, true, krdVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = rx1Var;
                super(context, rx1Var2, null, false, krdVar);
                break;
            default:
                this.b1 = rx1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        rx1 rx1Var = this.b1;
        switch (b) {
            case 0:
                rx1Var.f1.j(rx1Var.t2, i == 0, true);
                break;
            default:
                rx1Var.f1.j(rx1Var.r2, i == 0, true);
                break;
        }
    }
}
