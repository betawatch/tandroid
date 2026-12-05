// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vj4 extends View implements evb {
    public final un a;
    public hm0 b;
    public String c;

    public vj4(Activity activity) {
        super(activity);
        un unVar = new un(true, false, false);
        this.a = unVar;
        unVar.u(-1);
        unVar.b = 17;
        unVar.x(pl.o());
        unVar.w(pl.M(14.0f));
        unVar.setCallback(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        un unVar = this.a;
        int O = (int) (pl.O(30.0f) + unVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        hm0 hm0Var = this.b;
        if (hm0Var != null) {
            hm0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        unVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override // evb
    public final void updateColors() {
        hm0 hm0Var = this.b;
        if (hm0Var != null) {
            hm0Var.updateColors();
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
