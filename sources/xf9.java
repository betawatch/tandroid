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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xf9 extends FrameLayout {
    public final un a;
    public float b;
    private final Path c;
    public Boolean d;
    public final /* synthetic */ bg9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf9(bg9 bg9Var, Context context) {
        super(context);
        this.e = bg9Var;
        this.a = new un(250L, this, t43.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kgf kgfVar;
        View[] viewArr;
        aff G;
        bg9 bg9Var = this.e;
        View[] viewPages = bg9Var.k1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                ag9 ag9Var = (ag9) view;
                FrameLayout frameLayout = ag9Var.e;
                pgf pgfVar = ag9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(ag9Var.getTranslationX() / ag9Var.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = pgfVar.getChildCount();
                    kgfVar = pgfVar.j3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = pgfVar.getChildAt(i3);
                    pgfVar.i3.getClass();
                    int G2 = cc9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < kgfVar.H.size() && (G = kgfVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f2;
                if (ag9Var.getVisibility() == 0) {
                    xp0 xp0Var = ag9Var.h;
                    float f3 = -xp0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= pgfVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = pgfVar.getChildAt(i4);
                        pgfVar.i3.getClass();
                        if (kgfVar.G(cc9.G(childAt2)).a == 28) {
                            f3 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    xp0Var.setTranslationY(Math.max(pm.m, f3));
                }
            }
            i++;
            viewPages = viewArr;
            f = 0.0f;
        }
        float f4 = this.a.f(false, this.b <= ((float) pm.m) ? 1.0f : 0.0f);
        float f5 = pm.m;
        float f6 = f5 * f4;
        float max = Math.max(f5, this.b) - (pm.m * f4);
        this.b = max;
        RectF rectF = pm.P;
        rectF.set(bg9Var.v0, max, getWidth() - bg9Var.v0, pm.M(8.0f) + getHeight());
        float Y1 = pm.Y1(f4, pm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, bg9Var.l1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        boolean z = f6 > ((float) pm.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = pm.B(ave.u0(ave.b5, bg9Var.K0)) > 0.721f;
            boolean z3 = pm.B(ave.s(ave.u0(ave.m8, bg9Var.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            pm.s3(bg9Var.getWindow(), z2);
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
