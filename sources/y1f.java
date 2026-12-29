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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y1f extends FrameLayout implements rle {
    private Path a;
    public final Paint b;
    public final ec c;
    public Boolean d;
    public final /* synthetic */ h2f e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1f(h2f h2fVar, Context context) {
        super(context);
        this.e = h2fVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new ec(this, (byte) 12);
        paint.setColor(yle.u0(yle.b5, h2fVar.K0));
        yle.m(paint);
    }

    public final void a() {
        h2f h2fVar = this.e;
        if (h2fVar.H != null) {
            float max = ((Math.max(h2fVar.H.getHeight() + (nm.M(56.0f) + nm.m), h2fVar.D0(true)) + getY()) - h2fVar.H.getTop()) - h2fVar.H.getHeight();
            if (Math.abs(h2fVar.H.getTranslationY() - max) > 0.5f) {
                h2fVar.H.setTranslationY(max);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        h2f h2fVar = this.e;
        float D0 = h2fVar.D0(true);
        float Y1 = nm.Y1(mvh.a(D0 / nm.O(24.0f), 0.0f, 1.0f), 0, nm.M(12.0f));
        h2fVar.v1.setTranslationY(Math.max(nm.m, D0));
        boolean z = D0 <= ((float) nm.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            this.d = Boolean.valueOf(z);
            nm.s3(h2fVar.getWindow(), nm.B(z ? yle.u0(yle.b5, h2fVar.K0) : yle.s(yle.u0(yle.m8, h2fVar.K0), 855638016)) > 0.721f);
        }
        a();
        this.a.rewind();
        RectF rectF = nm.P;
        rectF.set(0.0f, D0, getWidth(), getHeight() + Y1);
        this.a.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        h2f h2fVar = this.e;
        jke jkeVar = h2fVar.I1;
        yje yjeVar = h2fVar.H1;
        if (yjeVar != null && jkeVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + yjeVar.w());
            }
            if (yjeVar.w() && jkeVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = jkeVar.b(motionEvent);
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
        getViewTreeObserver().addOnPreDrawListener(this.c);
        setTag(R.id.bulletin_delegate_tag, new o00((byte) 17));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.c);
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        a();
    }

    @Override // rle
    public final void updateColors() {
        try {
            this.b.setColor(yle.u0(yle.b5, this.e.K0));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
