// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z9b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tab b;

    public /* synthetic */ z9b(tab tabVar, byte b) {
        this.a = b;
        this.b = tabVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        tab tabVar = this.b;
        switch (b) {
            case 0:
                if (tabVar.e > 0 && (R = LaunchActivity.R()) != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    R.showAsSheet(new fbb(), kh0Var);
                    break;
                }
                break;
            default:
                if (tabVar.e > 0 && (R2 = LaunchActivity.R()) != null) {
                    kh0 kh0Var2 = new kh0();
                    kh0Var2.a = true;
                    R2.showAsSheet(new fbb(), kh0Var2);
                    break;
                }
                break;
        }
    }
}
