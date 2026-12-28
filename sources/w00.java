// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy0 b;

    public /* synthetic */ w00(qy0 qy0Var, byte b) {
        this.a = b;
        this.b = qy0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                qy0Var.run();
                break;
            default:
                RectF rectF = ProfileActivity.o7;
                qy0Var.run();
                break;
        }
    }
}
