// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xi9 extends Drawable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ yi9 c;

    /* JADX WARN: Multi-variable type inference failed */
    public xi9(yi9 yi9Var, int i, int i2) {
        this.c = yi9Var;
        this.a = i;
        this.b = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = cn.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (cn.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (cn.M(f2) / 2), (cn.M(f) / 2) + getBounds().centerX(), (cn.M(f2) / 2) + getBounds().centerY());
        yi9 yi9Var = this.c;
        yi9Var.c.i0(rect);
        yi9Var.c.g(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.c.c.setAlpha(i / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.c.r1 = colorFilter;
    }
}
