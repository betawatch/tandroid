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
/* loaded from: classes2.dex */
public final class wr9 extends FrameLayout {
    public final go a;
    public float b;
    private final Path c;
    public Boolean d;
    public final /* synthetic */ as9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr9(as9 as9Var, Context context) {
        super(context);
        this.e = as9Var;
        this.a = new go(250L, this, c93.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kce kceVar;
        View[] viewArr;
        zae G;
        as9 as9Var = this.e;
        View[] viewPages = as9Var.k1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                zr9 zr9Var = (zr9) view;
                FrameLayout frameLayout = zr9Var.e;
                qce qceVar = zr9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(zr9Var.getTranslationX() / zr9Var.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = qceVar.getChildCount();
                    kceVar = qceVar.j3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = qceVar.getChildAt(i3);
                    qceVar.i3.getClass();
                    int G2 = bo9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < kceVar.H.size() && (G = kceVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f2;
                if (zr9Var.getVisibility() == 0) {
                    dr0 dr0Var = zr9Var.h;
                    float f3 = -dr0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= qceVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = qceVar.getChildAt(i4);
                        qceVar.i3.getClass();
                        if (kceVar.G(bo9.G(childAt2)).a == 28) {
                            f3 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    dr0Var.setTranslationY(Math.max(an.m, f3));
                }
            }
            i++;
            viewPages = viewArr;
            f = 0.0f;
        }
        float f4 = this.a.f(false, this.b <= ((float) an.m) ? 1.0f : 0.0f);
        float f5 = an.m;
        float f6 = f5 * f4;
        float max = Math.max(f5, this.b) - (an.m * f4);
        this.b = max;
        RectF rectF = an.P;
        rectF.set(as9Var.v0, max, getWidth() - as9Var.v0, an.M(8.0f) + getHeight());
        float Y1 = an.Y1(f4, an.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, as9Var.l1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        boolean z = f6 > ((float) an.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = an.B(fqd.u0(fqd.b5, as9Var.K0)) > 0.721f;
            boolean z3 = an.B(fqd.s(fqd.u0(fqd.m8, as9Var.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            an.s3(as9Var.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.b) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.e.dismiss();
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
