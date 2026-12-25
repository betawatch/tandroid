// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ygb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ shb b;

    public /* synthetic */ ygb(shb shbVar, byte b) {
        this.a = b;
        this.b = shbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        shb shbVar = this.b;
        switch (b) {
            case 0:
                if (shbVar.e > 0 && (R = LaunchActivity.R()) != null) {
                    wi0 wi0Var = new wi0();
                    wi0Var.a = true;
                    R.showAsSheet(new eib(), wi0Var);
                    break;
                }
                break;
            default:
                if (shbVar.e > 0 && (R2 = LaunchActivity.R()) != null) {
                    wi0 wi0Var2 = new wi0();
                    wi0Var2.a = true;
                    R2.showAsSheet(new eib(), wi0Var2);
                    break;
                }
                break;
        }
    }
}
