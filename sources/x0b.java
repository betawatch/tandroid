// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x0b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q1b b;

    public /* synthetic */ x0b(q1b q1bVar, byte b) {
        this.a = b;
        this.b = q1bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        q1b q1bVar = this.b;
        switch (b) {
            case 0:
                if (q1bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    bg0 bg0Var = new bg0();
                    bg0Var.a = true;
                    Q.showAsSheet(new b2b(), bg0Var);
                    break;
                }
                break;
            default:
                if (q1bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    bg0 bg0Var2 = new bg0();
                    bg0Var2.a = true;
                    Q2.showAsSheet(new b2b(), bg0Var2);
                    break;
                }
                break;
        }
    }
}
