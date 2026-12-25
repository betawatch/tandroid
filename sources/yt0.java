// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yt0 extends nt4 {
    public final Paint b0;
    public final /* synthetic */ cu0 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt0(cu0 cu0Var, Context context) {
        super(context, null);
        this.c0 = cu0Var;
        this.b0 = new Paint();
    }

    @Override // nt4
    public final int getColumnsCount() {
        return this.c0.b;
    }

    @Override // nt4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // nt4, android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = d7c.u0(d7c.X5, this.c0.J.c);
        Paint paint = this.b0;
        paint.setColor(u0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
