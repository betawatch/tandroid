// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x89 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y89 b;

    public /* synthetic */ x89(y89 y89Var, byte b) {
        this.a = b;
        this.b = y89Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        y89 y89Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(y89Var.n - translationX), Math.round(y89Var.r - translationY), Math.round(y89Var.s - translationX), Math.round(y89Var.w - translationY), y89Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(y89Var.b0, y89Var.c0, view.getWidth() - y89Var.b0, view.getHeight() - y89Var.d0, ((height - r3) - y89Var.d0) / 2.0f);
                break;
        }
    }
}
