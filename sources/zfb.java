// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zfb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tgb b;

    public /* synthetic */ zfb(tgb tgbVar, byte b) {
        this.a = b;
        this.b = tgbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        tgb tgbVar = this.b;
        switch (b) {
            case 0:
                if (tgbVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    vh0 vh0Var = new vh0();
                    vh0Var.a = true;
                    Q.showAsSheet(new fhb(), vh0Var);
                    break;
                }
                break;
            default:
                if (tgbVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    vh0 vh0Var2 = new vh0();
                    vh0Var2.a = true;
                    Q2.showAsSheet(new fhb(), vh0Var2);
                    break;
                }
                break;
        }
    }
}
