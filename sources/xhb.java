// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xhb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rib b;

    public /* synthetic */ xhb(rib ribVar, byte b) {
        this.a = b;
        this.b = ribVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        rib ribVar = this.b;
        switch (b) {
            case 0:
                if (ribVar.e > 0 && (R = LaunchActivity.R()) != null) {
                    wi0 wi0Var = new wi0();
                    wi0Var.a = true;
                    R.showAsSheet(new djb(), wi0Var);
                    break;
                }
                break;
            default:
                if (ribVar.e > 0 && (R2 = LaunchActivity.R()) != null) {
                    wi0 wi0Var2 = new wi0();
                    wi0Var2.a = true;
                    R2.showAsSheet(new djb(), wi0Var2);
                    break;
                }
                break;
        }
    }
}
