// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xj4 extends View implements kvb {
    public final zn a;
    public lm0 b;
    public String c;

    public xj4(Activity activity) {
        super(activity);
        zn znVar = new zn(true, false, false);
        this.a = znVar;
        znVar.u(-1);
        znVar.b = 17;
        znVar.x(ul.o());
        znVar.w(ul.M(14.0f));
        znVar.setCallback(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        zn znVar = this.a;
        int O = (int) (ul.O(30.0f) + znVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        lm0 lm0Var = this.b;
        if (lm0Var != null) {
            lm0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        znVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override // kvb
    public final void updateColors() {
        lm0 lm0Var = this.b;
        if (lm0Var != null) {
            lm0Var.updateColors();
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
