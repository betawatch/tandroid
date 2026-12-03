// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zr0 extends kn4 {
    public final Paint V;
    public final /* synthetic */ ds0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr0(ds0 ds0Var, Context context) {
        super(context, null);
        this.W = ds0Var;
        this.V = new Paint();
    }

    @Override // kn4
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override // kn4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // kn4, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = wtb.v0(wtb.d6, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(v0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
