// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yzb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final yha c;
    public final /* synthetic */ y0c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yzb(y0c y0cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = y0cVar;
                super(context);
                this.b = new RectF();
                this.c = new yha(y0cVar.a);
                break;
            default:
                this.d = y0cVar;
                this.b = new RectF();
                this.c = new yha(y0cVar.a);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        yha yhaVar = this.c;
        y0c y0cVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                eyb.G1(y0cVar.F0, y0cVar.z0, yhaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, yhaVar.b(1.0f, 1));
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                eyb.G1(y0cVar.G0, y0cVar.z0, yhaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, yhaVar.b(1.0f, 1));
                break;
        }
    }
}
