// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class zr0 extends ln4 {
    public final Paint V;
    public final /* synthetic */ ds0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr0(ds0 ds0Var, Context context) {
        super(context, null);
        this.W = ds0Var;
        this.V = new Paint();
    }

    @Override // ln4
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override // ln4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // ln4, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = xtb.v0(xtb.d6, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(v0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
