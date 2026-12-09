// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zyc extends em3 {
    public final ShapeDrawable H;
    public final /* synthetic */ ozc I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zyc(ozc ozcVar, Context context) {
        super(context);
        this.I = ozcVar;
        this.H = nwb.b0(bm.M(22.0f), ozcVar.getThemedColor(nwb.d6));
    }

    @Override // em3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(nwb.d6));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
