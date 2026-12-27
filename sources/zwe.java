// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zwe extends cq3 {
    public final ShapeDrawable K;
    public final /* synthetic */ pxe L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zwe(pxe pxeVar, Context context) {
        super(context);
        this.L = pxeVar;
        this.K = ord.Z(an.M(22.0f), pxeVar.getThemedColor(ord.X5));
    }

    @Override // cq3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.K;
            shapeDrawable.getPaint().setColor(this.L.getThemedColor(ord.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
