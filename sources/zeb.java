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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class zeb extends FrameLayout {
    public final tm a;
    public float b;
    private final Path c;
    public final /* synthetic */ sfb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zeb(sfb sfbVar, Context context) {
        super(context);
        this.d = sfbVar;
        this.a = new tm(250L, this, j63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        sfb sfbVar = this.d;
        View[] viewPages = sfbVar.h1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                nfb nfbVar = (nfb) view;
                float i2 = Utilities.i(1.0f - Math.abs(nfbVar.getTranslationX() / nfbVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                mc9 mc9Var = nfbVar.f;
                FrameLayout frameLayout = nfbVar.e;
                v86 v86Var = nfbVar.h;
                float f3 = (v86Var.t || nfbVar.a == 0) ? ol.q.y : f;
                for (int i3 = 0; i3 < mc9Var.getChildCount(); i3++) {
                    View childAt = mc9Var.getChildAt(i3);
                    if (!v86Var.t) {
                        if (nfbVar.a != 0) {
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
                        if (!(childAt instanceof mfb)) {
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
                if (nfbVar.getVisibility() == 0) {
                    nfbVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) ol.m) ? 1.0f : 0.0f);
        float max = Math.max(ol.m, this.b) - (ol.m * e);
        this.b = max;
        RectF rectF = ol.P;
        rectF.set(sfbVar.s0, max, getWidth() - sfbVar.s0, ol.M(8.0f) + getHeight());
        float V1 = ol.V1(e, ol.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, sfbVar.H1);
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
