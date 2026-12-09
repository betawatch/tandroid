// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z42 extends hf9 {
    public final /* synthetic */ byte g3;
    public final Paint h3;
    public final /* synthetic */ l52 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z42(l52 l52Var, Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
        this.g3 = b;
        switch (b) {
            case 1:
                this.i3 = l52Var;
                super(context, iwbVar);
                this.h3 = new Paint();
                break;
            default:
                this.i3 = l52Var;
                this.h3 = new Paint();
                break;
        }
    }

    @Override // hf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.g3;
        Paint paint = this.h3;
        float f = 2.1474836E9f;
        l52 l52Var = this.i3;
        switch (b) {
            case 0:
                if (l52Var.J == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(nwb.x0(null, nwb.h5, false));
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (l52Var.J == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(nwb.x0(null, nwb.h5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 0:
                if (this.i3.J == 0) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}
