// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z7b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t8b b;

    public /* synthetic */ z7b(t8b t8bVar, byte b) {
        this.a = b;
        this.b = t8bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        t8b t8bVar = this.b;
        switch (b) {
            case 0:
                if (t8bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    Q.showAsSheet(new g9b(), kh0Var);
                    break;
                }
                break;
            default:
                if (t8bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    kh0 kh0Var2 = new kh0();
                    kh0Var2.a = true;
                    Q2.showAsSheet(new g9b(), kh0Var2);
                    break;
                }
                break;
        }
    }
}
