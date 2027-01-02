// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z22 extends a89 {
    public final /* synthetic */ byte i3;
    public final Paint j3;
    public final /* synthetic */ l32 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z22(l32 l32Var, Context context, ave aveVar, byte b) {
        super(context, aveVar);
        this.i3 = b;
        switch (b) {
            case 1:
                this.k3 = l32Var;
                super(context, aveVar);
                this.j3 = new Paint();
                break;
            default:
                this.k3 = l32Var;
                this.j3 = new Paint();
                break;
        }
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.i3;
        Paint paint = this.j3;
        float f = 2.1474836E9f;
        l32 l32Var = this.k3;
        switch (b) {
            case 0:
                if (l32Var.M == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(eve.v0(null, eve.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (l32Var.M == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(eve.v0(null, eve.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 0:
                if (this.k3.M == 0) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}
