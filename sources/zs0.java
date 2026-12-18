// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zs0 extends js4 {
    public final Paint b0;
    public final /* synthetic */ dt0 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs0(dt0 dt0Var, Context context) {
        super(context, null);
        this.c0 = dt0Var;
        this.b0 = new Paint();
    }

    @Override // js4
    public final int getColumnsCount() {
        return this.c0.b;
    }

    @Override // js4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // js4, android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = j6c.u0(j6c.X5, this.c0.J.c);
        Paint paint = this.b0;
        paint.setColor(u0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
