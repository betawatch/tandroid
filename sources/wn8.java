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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wn8 extends a89 {
    public final Paint i3;
    private Path j3;
    public final /* synthetic */ yn8 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn8(yn8 yn8Var, Context context) {
        super(context, null);
        this.k3 = yn8Var;
        Paint paint = new Paint(1);
        this.i3 = paint;
        paint.setColor(eve.v0(null, eve.b5, false));
        this.j3 = new Path();
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        this.j3.rewind();
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.j3.addRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), Path.Direction.CW);
        int v0 = eve.v0(null, eve.b5, false);
        Paint paint = this.i3;
        paint.setColor(v0);
        canvas.drawPath(this.j3, paint);
        canvas.save();
        canvas.clipPath(this.j3);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.k3.n.u0 >= 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.k3.n.u0 >= 1.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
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
            premiumPreviewFragment.Q.a((ao8) arrayList.get(i5), false);
            premiumPreviewFragment.Q.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
            ((ao8) arrayList.get(i5)).h = i6;
            i6 += premiumPreviewFragment.Q.getMeasuredHeight();
            i5++;
        }
    }
}
