// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x0 extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final Paint e;
    public final /* synthetic */ k0c f;
    public final /* synthetic */ FrameLayout h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(a1 a1Var, Context context, k0c k0cVar) {
        super(context);
        this.h = a1Var;
        this.f = k0cVar;
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        byte b = this.a;
        k0c k0cVar = this.f;
        FrameLayout frameLayout = this.h;
        RectF rectF = this.b;
        RectF rectF2 = this.c;
        RectF rectF3 = this.d;
        Paint paint = this.e;
        switch (b) {
            case 0:
                a1 a1Var = (a1) frameLayout;
                gn gnVar = a1Var.s;
                if (gnVar == null) {
                    f = 1.0f;
                } else {
                    f = gnVar.f(false, a1Var.h >= 0 ? 1.0f : 0.0f);
                }
                gn gnVar2 = a1Var.n;
                if (gnVar2 == null) {
                    f2 = 0.0f;
                } else {
                    int i = a1Var.h;
                    if (i < 0) {
                        i = a1Var.r;
                    }
                    f2 = gnVar2.f(false, i);
                }
                double d = f2;
                float f6 = f2;
                int floor = (int) Math.floor(d);
                int ceil = (int) Math.ceil(d);
                float f7 = f6 - floor;
                if (floor < 0 || floor >= getChildCount()) {
                    f3 = 0.0f;
                    f4 = 1.0f;
                } else {
                    View childAt = getChildAt(floor);
                    f4 = 1.0f;
                    f3 = 0.0f;
                    rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                }
                if (ceil >= 0 && ceil < getChildCount()) {
                    View childAt2 = getChildAt(ceil);
                    rectF2.set(childAt2.getLeft(), childAt2.getTop(), childAt2.getRight(), childAt2.getBottom());
                }
                bm.Z1(f7, rectF, rectF2, rectF3);
                paint.setColor(p0c.p1(f * 0.1f, p0c.u0(p0c.xi, k0cVar)));
                if (f > f3) {
                    canvas.drawRoundRect(rectF3, bm.M(a1Var.e), bm.M(a1Var.e), paint);
                }
                int i2 = 0;
                while (i2 < getChildCount()) {
                    View childAt3 = getChildAt(i2);
                    if (childAt3 instanceof z0) {
                        f5 = f3;
                        ((z0) childAt3).b(false, Math.max(f5, f4 - Math.abs(i2 - f6)) * f);
                    } else {
                        f5 = f3;
                    }
                    i2++;
                    f3 = f5;
                }
                super.dispatchDraw(canvas);
                break;
            default:
                n4d n4dVar = (n4d) frameLayout;
                float f8 = n4dVar.f.f(false, n4dVar.d);
                double d2 = f8;
                int floor2 = (int) Math.floor(d2);
                TextView[] textViewArr = n4dVar.c;
                int j = Utilities.j(floor2, textViewArr.length, 0);
                int j2 = Utilities.j((int) Math.ceil(d2), textViewArr.length, 0);
                if (j >= 0 && j < textViewArr.length) {
                    TextView textView = textViewArr[j];
                    rectF.set(textView.getX(), textView.getY(), textView.getX() + textView.getWidth(), textView.getY() + textView.getHeight());
                }
                if (j2 >= 0 && j2 < textViewArr.length) {
                    TextView textView2 = textViewArr[j2];
                    rectF2.set(textView2.getX(), textView2.getY(), textView2.getX() + textView2.getWidth(), textView2.getY() + textView2.getHeight());
                }
                bm.Z1(f8 - j, rectF, rectF2, rectF3);
                paint.setColor(p0c.p1(0.1f, p0c.u0(p0c.xi, k0cVar)));
                canvas.drawRoundRect(rectF3, bm.M(14.0f), bm.M(14.0f), paint);
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        switch (this.a) {
            case 0:
                boolean z = getOrientation() == 0;
                int size = z ? View.MeasureSpec.getSize(i) : View.MeasureSpec.getSize(i2);
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < getChildCount(); i7++) {
                    View childAt = getChildAt(i7);
                    childAt.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                    if (z) {
                        i4 = i2;
                        i3 = 0;
                    } else {
                        i3 = i;
                        i4 = 0;
                    }
                    childAt.measure(i3, i4);
                    int measuredWidth = z ? childAt.getMeasuredWidth() : childAt.getMeasuredHeight();
                    i6 = Math.max(i6, measuredWidth);
                    i5 += measuredWidth;
                }
                boolean z2 = i5 <= size && ((float) i6) < ((float) size) / ((float) getChildCount());
                for (int i8 = 0; i8 < getChildCount(); i8++) {
                    View childAt2 = getChildAt(i8);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt2.getLayoutParams();
                    childAt2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                    if (z2) {
                        if (z) {
                            layoutParams.width = 0;
                        } else {
                            layoutParams.height = 0;
                        }
                        layoutParams.weight = 1.0f;
                    } else {
                        if (z) {
                            layoutParams.width = -2;
                        } else {
                            layoutParams.height = -2;
                        }
                        layoutParams.weight = 0.0f;
                    }
                }
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(n4d n4dVar, Context context, k0c k0cVar) {
        super(context);
        this.h = n4dVar;
        this.f = k0cVar;
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Paint(1);
    }
}
