// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class x8b extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final /* synthetic */ e9b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8b(e9b e9bVar, Activity activity) {
        super(activity);
        this.e = e9bVar;
        this.c = new Paint(1);
    }

    public static void a(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_30));
    }

    public final void b(float f) {
        float f2 = this.a;
        this.b = f;
        super.setTranslationY(f2 + f);
    }

    public final void c() {
        if (this.e.N) {
            setBackground(null);
        } else {
            setBackground(eve.Z(pm.M(12.0f), -16777216));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        e9b e9bVar = this.e;
        if (view == e9bVar.l0) {
            float f = e9bVar.Z ? pm.m : 0.0f;
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + pm.M(72.0f), new int[]{TLObject.FLAG_30, 0}, new float[]{f / (pm.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(jq7.d4);
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getWidth(), pm.M(84.0f) + f);
            canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), paint);
        }
        return drawChild;
    }

    @Override // android.view.View
    public final void invalidate() {
        ValueAnimator valueAnimator = this.e.I;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        e9b e9bVar = this.e;
        int i5 = e9bVar.Z ? e9bVar.d0 : 0;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        e9bVar.l0.layout(0, 0, e9bVar.W, e9bVar.X);
        e9bVar.l0.setPivotX(e9bVar.W * 0.5f);
        FrameLayout frameLayout = e9bVar.m0;
        frameLayout.layout(0, i5, e9bVar.W, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = e9bVar.o0;
        frameLayout2.layout(0, e9bVar.X - frameLayout2.getMeasuredHeight(), e9bVar.W, e9bVar.X);
        FrameLayout frameLayout3 = e9bVar.q0;
        int i6 = e9bVar.X;
        frameLayout3.layout(0, i6, e9bVar.W, frameLayout3.getMeasuredHeight() + i6);
        e9bVar.p0.layout(0, 0, e9bVar.W, e9bVar.X);
        zf8 zf8Var = e9bVar.x0;
        if (zf8Var != null) {
            zf8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        e9bVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        gc1 gc1Var = e9bVar.g1.Q;
        if (gc1Var != null) {
            gc1Var.layout(0, 0, e9bVar.W, e9bVar.X);
            e9bVar.g1.y();
        }
        ob8 ob8Var = e9bVar.F1;
        if (ob8Var != null) {
            ob8Var.layout(0, 0, ob8Var.getMeasuredWidth(), e9bVar.F1.getMeasuredHeight());
        }
        j8b j8bVar = e9bVar.z1;
        if (j8bVar != null) {
            j8bVar.layout(0, 0, j8bVar.getMeasuredWidth(), e9bVar.z1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof qv5) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            }
        }
        setPivotX(measuredWidth / 2.0f);
        setPivotY((-measuredHeight) * 0.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        e9b e9bVar = this.e;
        a(e9bVar.l0, e9bVar.W, e9bVar.X);
        e9bVar.h();
        a(e9bVar.m0, e9bVar.W, pm.M(150.0f));
        a(e9bVar.o0, e9bVar.W, pm.M(220.0f));
        a(e9bVar.q0, e9bVar.W, e9bVar.Y);
        a(e9bVar.p0, e9bVar.W, e9bVar.X);
        a(e9bVar.s.c, size, size2);
        zf8 zf8Var = e9bVar.x0;
        if (zf8Var != null) {
            a(zf8Var, size, size2);
        }
        gc1 gc1Var = e9bVar.g1.Q;
        if (gc1Var != null) {
            a(gc1Var, e9bVar.W, e9bVar.X);
        }
        ob8 ob8Var = e9bVar.F1;
        if (ob8Var != null) {
            a(ob8Var, size, size2);
        }
        j8b j8bVar = e9bVar.z1;
        if (j8bVar != null) {
            a(j8bVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof qv5) {
                a(childAt, size, size2);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        this.a = f;
        super.setTranslationY(this.b + f);
        float i = Utilities.i((f / getMeasuredHeight()) * 4.0f, 1.0f, 0.0f);
        e9b e9bVar = this.e;
        e9bVar.O = i;
        e9bVar.m();
        e9bVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / pm.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
