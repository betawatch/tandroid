// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v89 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w89 b;

    public /* synthetic */ v89(w89 w89Var, byte b) {
        this.a = b;
        this.b = w89Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        w89 w89Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(w89Var.n - translationX), Math.round(w89Var.r - translationY), Math.round(w89Var.s - translationX), Math.round(w89Var.w - translationY), w89Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(w89Var.b0, w89Var.c0, view.getWidth() - w89Var.b0, view.getHeight() - w89Var.d0, ((height - r3) - w89Var.d0) / 2.0f);
                break;
        }
    }
}
