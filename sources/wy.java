// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax0 b;

    public /* synthetic */ wy(ax0 ax0Var, byte b) {
        this.a = b;
        this.b = ax0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ax0 ax0Var = this.b;
        switch (b) {
            case 0:
                ax0Var.run();
                break;
            default:
                RectF rectF = ProfileActivity.Z6;
                ax0Var.run();
                break;
        }
    }
}
