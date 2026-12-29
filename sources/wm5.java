// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class wm5 extends View implements ip4 {
    public final uo a;

    public wm5(Activity activity) {
        super(activity);
        uo uoVar = new uo(true, true, true);
        this.a = uoVar;
        uoVar.n(0.35f, 300L, i63.h);
        uoVar.u(-1);
        uoVar.w(nm.M(14.0f));
        uoVar.s(nm.M(1.4f), nm.M(0.4f), 1275068416);
        uoVar.b = 1;
        uoVar.setCallback(this);
        uoVar.N = nm.q.x;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        uo uoVar = this.a;
        uoVar.setBounds(0, 0, width, height);
        uoVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override // ip4
    public void setInvert(float f) {
        this.a.u(so2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
