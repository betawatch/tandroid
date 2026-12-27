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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yrb extends FrameLayout {
    public final go a;
    public float b;
    private final Path c;
    public final /* synthetic */ qsb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yrb(qsb qsbVar, Context context) {
        super(context);
        this.d = qsbVar;
        this.a = new go(250L, this, c93.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        qsb qsbVar = this.d;
        View[] viewPages = qsbVar.k1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                lsb lsbVar = (lsb) view;
                float i2 = Utilities.i(1.0f - Math.abs(lsbVar.getTranslationX() / lsbVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                pn9 pn9Var = lsbVar.f;
                FrameLayout frameLayout = lsbVar.e;
                vh6 vh6Var = lsbVar.h;
                float f3 = (vh6Var.t || lsbVar.a == 0) ? an.q.y : f;
                for (int i3 = 0; i3 < pn9Var.getChildCount(); i3++) {
                    View childAt = pn9Var.getChildAt(i3);
                    if (!vh6Var.t) {
                        if (lsbVar.a != 0) {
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
                        if (!(childAt instanceof ksb)) {
                            f3 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f3);
                        }
                    } else {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f3) {
                            f3 = an.V1(f3, y2, alpha);
                        }
                    }
                }
                this.b = (f3 * i2) + f2;
                if (lsbVar.getVisibility() == 0) {
                    lsbVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float f4 = this.a.f(false, this.b <= ((float) an.m) ? 1.0f : 0.0f);
        float max = Math.max(an.m, this.b) - (an.m * f4);
        this.b = max;
        RectF rectF = an.P;
        rectF.set(qsbVar.v0, max, getWidth() - qsbVar.v0, an.M(8.0f) + getHeight());
        float Y1 = an.Y1(f4, an.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, qsbVar.K1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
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
