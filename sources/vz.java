// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx0 b;

    public /* synthetic */ vz(xx0 xx0Var, byte b) {
        this.a = b;
        this.b = xx0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xx0 xx0Var = this.b;
        switch (b) {
            case 0:
                xx0Var.run();
                break;
            default:
                RectF rectF = ProfileActivity.Z6;
                xx0Var.run();
                break;
        }
    }
}
