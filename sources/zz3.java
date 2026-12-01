// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zz3 extends LinearLayout {
    public final gl6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ g04 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz3(g04 g04Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = g04Var;
        this.h = z;
        this.n = z2;
        this.a = new gl6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(aze.b(i, 0, getChildCount() - 1));
        if (childAt == null) {
            return;
        }
        rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
        rectF.set(rectF.centerX() - (childAt.getScaleX() * (rectF.width() / 2.0f)), rectF.centerY() - (childAt.getScaleY() * (rectF.height() / 2.0f)), (childAt.getScaleX() * (rectF.width() / 2.0f)) + rectF.centerX(), (childAt.getScaleY() * (rectF.height() / 2.0f)) + rectF.centerY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        g04 g04Var = this.r;
        boolean z = g04Var.h;
        f04 f04Var = g04Var.G;
        for (Map.Entry entry : g04Var.H.entrySet()) {
            View view = (View) entry.getKey();
            if (view != null) {
                Rect rect = (Rect) entry.getValue();
                canvas.save();
                canvas.translate(rect.left, rect.top);
                canvas.scale(view.getScaleX(), view.getScaleY(), rect.width() / 2.0f, rect.height() / 2.0f);
                view.draw(canvas);
                canvas.restore();
            }
        }
        lm lmVar = g04Var.r;
        if (lmVar == null) {
            lmVar = new lm(350L, this, q53.h);
            g04Var.r = lmVar;
        }
        float e = lmVar.e(false, g04Var.n ? 1.0f : 0.0f);
        int floor = (int) Math.floor(g04Var.K);
        int ceil = (int) Math.ceil(g04Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, ceil);
        float f2 = g04Var.K - floor;
        RectF rectF3 = this.e;
        gl.W1(f2, rectF, rectF2, rectF3);
        float l = f04Var != null ? 1.0f - Utilities.l(Math.abs(g04Var.K - ((g04Var.E != null ? 1 : 0) + 1))) : 0.0f;
        float f3 = g04Var.L;
        float f4 = (1.0f - f3) * 4.0f * f3;
        float A = nsb.A(f4, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = nsb.B(f4, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - A, rectF3.centerY() - B, rectF3.centerX() + A, rectF3.centerY() + B);
        float M = gl.M(gl.S1(8.0f, 16.0f, l));
        int k = g04Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) nsb.B(l, 0.5f, 1.0f, paint.getAlpha() * e));
        } else {
            paint.setAlpha((int) (paint.getAlpha() * e));
        }
        this.f.rewind();
        Path path = this.f;
        if (this.n) {
            float height = rectF3.height() / 2.0f;
            M = rectF3.height() / 2.0f;
            f = height;
        } else {
            f = M;
        }
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF3, f, M, direction);
        canvas.drawPath(this.f, paint);
        if (z) {
            this.f.rewind();
            a(rectF3, 1);
            this.f.addRoundRect(rectF3, gl.O(16.0f), gl.O(16.0f), direction);
            paint.setColor(g04Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (f04Var != null) {
            this.f.addCircle(gl.M(15.0f) + f04Var.getLeft(), (f04Var.getBottom() + f04Var.getTop()) / 2.0f, gl.M(15.0f), direction);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.r.G) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipPath(this.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gl6 gl6Var;
        TLRPC.StickerSet stickerSet;
        g04 g04Var = this.r;
        d04 d04Var = g04Var.F;
        int i5 = (i4 - i2) / 2;
        if (!this.h) {
            int childCount = (getChildCount() - (!g04Var.W ? 1 : 0)) - (!g04Var.b0 ? 1 : 0);
            int paddingLeft = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (gl.M(30.0f) * childCount)) / Math.max(1, childCount - 1));
            int paddingLeft2 = getPaddingLeft();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt((!g04Var.W ? 1 : 0) + (!g04Var.b0 ? 1 : 0) + i6);
                if (childAt != null) {
                    childAt.layout(paddingLeft2, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft2, (childAt.getMeasuredHeight() / 2) + i5);
                    paddingLeft2 = childAt.getMeasuredWidth() + paddingLeft + paddingLeft2;
                }
            }
            return;
        }
        int paddingLeft3 = getPaddingLeft();
        int i7 = 0;
        while (true) {
            int childCount2 = getChildCount();
            gl6Var = this.a;
            if (i7 >= childCount2) {
                break;
            }
            View childAt2 = getChildAt(i7);
            if (childAt2 != d04Var && !g04Var.H.containsKey(childAt2) && childAt2 != null) {
                childAt2.layout(paddingLeft3, i5 - (childAt2.getMeasuredHeight() / 2), childAt2.getMeasuredWidth() + paddingLeft3, (childAt2.getMeasuredHeight() / 2) + i5);
                boolean z2 = childAt2 instanceof d04;
                Long l = null;
                if (z2) {
                    d04 d04Var2 = (d04) childAt2;
                    Long l2 = d04Var2.a;
                    if (l2 == null) {
                        l24 l24Var = d04Var2.w;
                        if (l24Var == null || (stickerSet = l24Var.b) == null) {
                            l2 = d04Var2.r;
                            if (l2 == null) {
                                TLRPC.Document document = d04Var2.s;
                                if (document != null) {
                                    l = Long.valueOf(document.id);
                                }
                            }
                        } else {
                            l = Long.valueOf(stickerSet.id);
                        }
                    }
                    l = l2;
                } else if (childAt2 instanceof f04) {
                    l = Long.valueOf(((f04) childAt2).h);
                }
                if (g04Var.O && z2) {
                    d04 d04Var3 = (d04) childAt2;
                    if (d04Var3.b) {
                        d04Var3.b = false;
                        childAt2.setScaleX(0.0f);
                        childAt2.setScaleY(0.0f);
                        childAt2.setAlpha(0.0f);
                        childAt2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(sl5.d() ? 0L : 200L).setInterpolator(q53.h).start();
                    }
                }
                if (l != null) {
                    Integer num = (Integer) gl6Var.f(l.longValue());
                    if (num != null && num.intValue() != paddingLeft3 && Math.abs(num.intValue() - paddingLeft3) < gl.M(45.0f)) {
                        childAt2.setTranslationX(num.intValue() - paddingLeft3);
                        childAt2.animate().translationX(0.0f).setDuration(250L).setInterpolator(q53.h).start();
                    }
                    gl6Var.k(l.longValue(), Integer.valueOf(paddingLeft3));
                }
                if ((childAt2 != g04Var.y || g04Var.W) && (childAt2 != g04Var.E || g04Var.b0)) {
                    paddingLeft3 = mm9.v(3.0f, childAt2.getMeasuredWidth(), paddingLeft3);
                }
            }
            i7++;
        }
        if (d04Var != null) {
            Long l3 = d04Var.a;
            if (getPaddingRight() + d04Var.getMeasuredWidth() + paddingLeft3 <= g04Var.getMeasuredWidth()) {
                int i8 = i3 - i;
                paddingLeft3 = (i8 - getPaddingRight()) - d04Var.getMeasuredWidth();
                d04Var.layout(paddingLeft3, i5 - (d04Var.getMeasuredHeight() / 2), i8 - getPaddingRight(), (d04Var.getMeasuredHeight() / 2) + i5);
            } else {
                d04Var.layout(paddingLeft3, i5 - (d04Var.getMeasuredHeight() / 2), d04Var.getMeasuredWidth() + paddingLeft3, (d04Var.getMeasuredHeight() / 2) + i5);
            }
            if (l3 != null) {
                if (gl6Var.f(l3.longValue()) != null && ((Integer) gl6Var.f(l3.longValue())).intValue() != paddingLeft3) {
                    d04Var.setTranslationX(((Integer) gl6Var.f(l3.longValue())).intValue() - paddingLeft3);
                    d04Var.animate().translationX(0.0f).setDuration(350L).start();
                }
                gl6Var.k(l3.longValue(), Integer.valueOf(paddingLeft3));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        d04 d04Var;
        d04 d04Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        g04 g04Var = this.r;
        float f = 0.0f;
        int alpha = paddingRight - ((int) ((g04Var.W || (d04Var2 = g04Var.y) == null) ? 0.0f : d04Var2.getAlpha() * gl.M(33.0f)));
        if (!g04Var.b0 && (d04Var = g04Var.E) != null) {
            f = d04Var.getAlpha() * gl.M(33.0f);
        }
        int i3 = alpha - ((int) f);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                i3 = childAt.getMeasuredWidth() + (i4 + 1 < getChildCount() ? gl.M(3.0f) : 0) + i3;
            }
        }
        if (this.h) {
            setMeasuredDimension(Math.max(i3, View.MeasureSpec.getSize(i)), View.MeasureSpec.getSize(i2));
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        }
    }
}
