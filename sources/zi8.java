// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zi8 extends bj8 {
    public int K;
    public final /* synthetic */ xj8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi8(xj8 xj8Var, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.L = xj8Var;
        this.K = 0;
    }

    @Override // bj8
    public final void a() {
        xj8 xj8Var = this.L;
        if (xj8Var.getParentActivity() != null) {
            an.p3(xj8Var.getParentActivity(), xj8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.K != actionBarButtonColor) {
            ImageView imageView = xj8Var.N;
            if (imageView != null) {
                this.K = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = xj8Var.O;
            if (imageView2 != null) {
                this.K = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        xj8Var.S0();
        xj8Var.L0();
    }
}
