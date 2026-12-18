// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x52 extends bn9 {
    public final /* synthetic */ byte j3;
    public final Paint k3;
    public final /* synthetic */ j62 l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x52(j62 j62Var, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.j3 = b;
        switch (b) {
            case 1:
                this.l3 = j62Var;
                super(context, f6cVar);
                this.k3 = new Paint();
                break;
            default:
                this.l3 = j62Var;
                this.k3 = new Paint();
                break;
        }
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.j3;
        Paint paint = this.k3;
        float f = 2.1474836E9f;
        j62 j62Var = this.l3;
        switch (b) {
            case 0:
                if (j62Var.M == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(j6c.v0(null, j6c.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (j62Var.M == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(j6c.v0(null, j6c.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.j3) {
            case 0:
                if (this.l3.M == 0) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}
