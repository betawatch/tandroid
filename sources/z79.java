// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z79 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a89 b;

    public /* synthetic */ z79(a89 a89Var, byte b) {
        this.a = b;
        this.b = a89Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        a89 a89Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(a89Var.n - translationX), Math.round(a89Var.r - translationY), Math.round(a89Var.s - translationX), Math.round(a89Var.w - translationY), a89Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(a89Var.b0, a89Var.c0, view.getWidth() - a89Var.b0, view.getHeight() - a89Var.d0, ((height - r3) - a89Var.d0) / 2.0f);
                break;
        }
    }
}
