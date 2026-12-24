// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zt0 extends pt4 {
    public final Paint b0;
    public final /* synthetic */ du0 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt0(du0 du0Var, Context context) {
        super(context, null);
        this.c0 = du0Var;
        this.b0 = new Paint();
    }

    @Override // pt4
    public final int getColumnsCount() {
        return this.c0.b;
    }

    @Override // pt4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // pt4, android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = l8c.u0(l8c.X5, this.c0.J.c);
        Paint paint = this.b0;
        paint.setColor(u0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
