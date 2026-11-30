// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class zsc extends gk3 {
    public final ShapeDrawable H;
    public final /* synthetic */ otc I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zsc(otc otcVar, Context context) {
        super(context);
        this.I = otcVar;
        this.H = pqb.b0(gl.M(22.0f), otcVar.getThemedColor(pqb.d6));
    }

    @Override // gk3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(pqb.d6));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
