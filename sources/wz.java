// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx0 b;

    public /* synthetic */ wz(yx0 yx0Var, byte b) {
        this.a = b;
        this.b = yx0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yx0 yx0Var = this.b;
        switch (b) {
            case 0:
                yx0Var.run();
                break;
            default:
                RectF rectF = ProfileActivity.a7;
                yx0Var.run();
                break;
        }
    }
}
