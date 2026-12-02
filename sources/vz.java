// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
