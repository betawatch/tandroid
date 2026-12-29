// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wv8 extends ch9 {
    public final Paint i3;
    private Path j3;
    public final /* synthetic */ yv8 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv8(yv8 yv8Var, Context context) {
        super(context, null);
        this.k3 = yv8Var;
        Paint paint = new Paint(1);
        this.i3 = paint;
        paint.setColor(yle.v0(null, yle.b5, false));
        this.j3 = new Path();
    }

    @Override // ch9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        this.j3.rewind();
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.j3.addRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), Path.Direction.CW);
        int v0 = yle.v0(null, yle.b5, false);
        Paint paint = this.i3;
        paint.setColor(v0);
        canvas.drawPath(this.j3, paint);
        canvas.save();
        canvas.clipPath(this.j3);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // ch9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.k3.n.u0 >= 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.k3.n.u0 >= 1.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        PremiumPreviewFragment premiumPreviewFragment = this.k3.n;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            ArrayList arrayList = premiumPreviewFragment.d;
            if (i5 >= arrayList.size()) {
                premiumPreviewFragment.S = i6;
                return;
            }
            premiumPreviewFragment.Q.a((aw8) arrayList.get(i5), false);
            premiumPreviewFragment.Q.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
            ((aw8) arrayList.get(i5)).h = i6;
            i6 += premiumPreviewFragment.Q.getMeasuredHeight();
            i5++;
        }
    }
}
