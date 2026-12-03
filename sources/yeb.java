// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class yeb extends FrameLayout {
    public final tm a;
    public float b;
    private final Path c;
    public final /* synthetic */ rfb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yeb(rfb rfbVar, Context context) {
        super(context);
        this.d = rfbVar;
        this.a = new tm(250L, this, j63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        rfb rfbVar = this.d;
        View[] viewPages = rfbVar.h1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                mfb mfbVar = (mfb) view;
                float i2 = Utilities.i(1.0f - Math.abs(mfbVar.getTranslationX() / mfbVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                lc9 lc9Var = mfbVar.f;
                FrameLayout frameLayout = mfbVar.e;
                u86 u86Var = mfbVar.h;
                float f3 = (u86Var.t || mfbVar.a == 0) ? ol.q.y : f;
                for (int i3 = 0; i3 < lc9Var.getChildCount(); i3++) {
                    View childAt = lc9Var.getChildAt(i3);
                    if (!u86Var.t) {
                        if (mfbVar.a != 0) {
                            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 33) {
                                paddingTop = childAt.getBottom() + frameLayout.getPaddingTop();
                                y = childAt.getTranslationY();
                            } else if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                                paddingTop = frameLayout.getPaddingTop();
                                y = childAt.getY();
                            }
                            f3 = y + paddingTop;
                            break;
                        }
                        if (!(childAt instanceof lfb)) {
                            f3 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f3);
                        }
                    } else {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f3) {
                            f3 = ol.S1(f3, y2, alpha);
                        }
                    }
                }
                this.b = (f3 * i2) + f2;
                if (mfbVar.getVisibility() == 0) {
                    mfbVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) ol.m) ? 1.0f : 0.0f);
        float max = Math.max(ol.m, this.b) - (ol.m * e);
        this.b = max;
        RectF rectF = ol.P;
        rectF.set(rfbVar.s0, max, getWidth() - rfbVar.s0, ol.M(8.0f) + getHeight());
        float V1 = ol.V1(e, ol.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, rfbVar.H1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.b) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.d.dismiss();
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
