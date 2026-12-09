// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wbc extends FrameLayout implements fwb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ dcc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wbc(dcc dccVar, Context context) {
        super(context);
        this.d = dccVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(nwb.w0(nwb.h5, dccVar.H0));
        nwb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        dcc dccVar = this.d;
        float B0 = dccVar.B0(true);
        float X1 = bm.X1(r2f.a(B0 / bm.O(24.0f), 0.0f, 1.0f), 0, bm.M(12.0f));
        dccVar.s1.setTranslationY(Math.max(bm.m, B0));
        boolean z = B0 <= ((float) bm.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            bm.q3(dccVar.getWindow(), bm.B(z ? nwb.w0(nwb.h5, dccVar.H0) : nwb.v(nwb.w0(nwb.s8, dccVar.H0), 855638016)) > 0.721f);
        }
        dccVar.E.setTranslationY(Math.max(dccVar.E.getHeight() + bm.M(56.0f) + bm.m, B0) + getTranslationY() + ((-r1.getTop()) - dccVar.E.getHeight()));
        this.a.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + X1);
        this.a.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dcc dccVar = this.d;
        avb avbVar = dccVar.F1;
        pub pubVar = dccVar.E1;
        if (pubVar != null && avbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + pubVar.w());
            }
            if (pubVar.w() && avbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = avbVar.b(motionEvent);
            if (motionEvent.getAction() == 1) {
                Log.d("TA2", "checkOnTap=" + b);
            }
            if (b) {
                motionEvent.setAction(3);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new zz((byte) 17));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        dcc dccVar = this.d;
        dccVar.E.setTranslationY(Math.max(dccVar.E.getHeight() + bm.M(56.0f) + bm.m, dccVar.B0(true)) + ((-r0.getTop()) - dccVar.E.getHeight()) + f);
    }

    @Override // fwb
    public final void updateColors() {
        try {
            this.b.setColor(nwb.w0(nwb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
