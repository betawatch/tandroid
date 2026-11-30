// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y19 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z19 b;

    public /* synthetic */ y19(z19 z19Var, byte b) {
        this.a = b;
        this.b = z19Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        z19 z19Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(z19Var.n - translationX), Math.round(z19Var.r - translationY), Math.round(z19Var.s - translationX), Math.round(z19Var.w - translationY), z19Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(z19Var.b0, z19Var.c0, view.getWidth() - z19Var.b0, view.getHeight() - z19Var.d0, ((height - r3) - z19Var.d0) / 2.0f);
                break;
        }
    }
}
