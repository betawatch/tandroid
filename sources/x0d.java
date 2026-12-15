// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x0d extends rm3 {
    public final ShapeDrawable H;
    public final /* synthetic */ m1d I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0d(m1d m1dVar, Context context) {
        super(context);
        this.I = m1dVar;
        this.H = gyb.Y(bm.M(22.0f), m1dVar.getThemedColor(gyb.X5));
    }

    @Override // rm3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(gyb.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
