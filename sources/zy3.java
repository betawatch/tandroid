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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zy3 extends LinearLayout {
    public final ej6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ gz3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy3(gz3 gz3Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = gz3Var;
        this.h = z;
        this.n = z2;
        this.a = new ej6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(bwe.b(i, 0, getChildCount() - 1));
        if (childAt == null) {
            return;
        }
        rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
        rectF.set(rectF.centerX() - (childAt.getScaleX() * (rectF.width() / 2.0f)), rectF.centerY() - (childAt.getScaleY() * (rectF.height() / 2.0f)), (childAt.getScaleX() * (rectF.width() / 2.0f)) + rectF.centerX(), (childAt.getScaleY() * (rectF.height() / 2.0f)) + rectF.centerY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        gz3 gz3Var = this.r;
        boolean z = gz3Var.h;
        fz3 fz3Var = gz3Var.G;
        for (Map.Entry entry : gz3Var.H.entrySet()) {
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
        lm lmVar = gz3Var.r;
        if (lmVar == null) {
            lmVar = new lm(350L, this, t43.h);
            gz3Var.r = lmVar;
        }
        float e = lmVar.e(false, gz3Var.n ? 1.0f : 0.0f);
        int floor = (int) Math.floor(gz3Var.K);
        int ceil = (int) Math.ceil(gz3Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, ceil);
        float f2 = gz3Var.K - floor;
        RectF rectF3 = this.e;
        gl.W1(f2, rectF, rectF2, rectF3);
        float l = fz3Var != null ? 1.0f - Utilities.l(Math.abs(gz3Var.K - ((gz3Var.E != null ? 1 : 0) + 1))) : 0.0f;
        float f3 = gz3Var.L;
        float f4 = (1.0f - f3) * 4.0f * f3;
        float z2 = mqb.z(f4, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = mqb.B(f4, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - z2, rectF3.centerY() - B, rectF3.centerX() + z2, rectF3.centerY() + B);
        float M = gl.M(gl.S1(8.0f, 16.0f, l));
        int k = gz3Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) mqb.B(l, 0.5f, 1.0f, paint.getAlpha() * e));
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
            paint.setColor(gz3Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (fz3Var != null) {
            this.f.addCircle(gl.M(15.0f) + fz3Var.getLeft(), (fz3Var.getBottom() + fz3Var.getTop()) / 2.0f, gl.M(15.0f), direction);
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
        ej6 ej6Var;
        TLRPC.StickerSet stickerSet;
        gz3 gz3Var = this.r;
        dz3 dz3Var = gz3Var.F;
        int i5 = (i4 - i2) / 2;
        if (!this.h) {
            int childCount = (getChildCount() - (!gz3Var.W ? 1 : 0)) - (!gz3Var.b0 ? 1 : 0);
            int paddingLeft = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (gl.M(30.0f) * childCount)) / Math.max(1, childCount - 1));
            int paddingLeft2 = getPaddingLeft();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt((!gz3Var.W ? 1 : 0) + (!gz3Var.b0 ? 1 : 0) + i6);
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
            ej6Var = this.a;
            if (i7 >= childCount2) {
                break;
            }
            View childAt2 = getChildAt(i7);
            if (childAt2 != dz3Var && !gz3Var.H.containsKey(childAt2) && childAt2 != null) {
                childAt2.layout(paddingLeft3, i5 - (childAt2.getMeasuredHeight() / 2), childAt2.getMeasuredWidth() + paddingLeft3, (childAt2.getMeasuredHeight() / 2) + i5);
                boolean z2 = childAt2 instanceof dz3;
                Long l = null;
                if (z2) {
                    dz3 dz3Var2 = (dz3) childAt2;
                    Long l2 = dz3Var2.a;
                    if (l2 == null) {
                        l14 l14Var = dz3Var2.w;
                        if (l14Var == null || (stickerSet = l14Var.b) == null) {
                            l2 = dz3Var2.r;
                            if (l2 == null) {
                                TLRPC.Document document = dz3Var2.s;
                                if (document != null) {
                                    l = Long.valueOf(document.id);
                                }
                            }
                        } else {
                            l = Long.valueOf(stickerSet.id);
                        }
                    }
                    l = l2;
                } else if (childAt2 instanceof fz3) {
                    l = Long.valueOf(((fz3) childAt2).h);
                }
                if (gz3Var.O && z2) {
                    dz3 dz3Var3 = (dz3) childAt2;
                    if (dz3Var3.b) {
                        dz3Var3.b = false;
                        childAt2.setScaleX(0.0f);
                        childAt2.setScaleY(0.0f);
                        childAt2.setAlpha(0.0f);
                        childAt2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(qj5.d() ? 0L : 200L).setInterpolator(t43.h).start();
                    }
                }
                if (l != null) {
                    Integer num = (Integer) ej6Var.f(l.longValue());
                    if (num != null && num.intValue() != paddingLeft3 && Math.abs(num.intValue() - paddingLeft3) < gl.M(45.0f)) {
                        childAt2.setTranslationX(num.intValue() - paddingLeft3);
                        childAt2.animate().translationX(0.0f).setDuration(250L).setInterpolator(t43.h).start();
                    }
                    ej6Var.k(l.longValue(), Integer.valueOf(paddingLeft3));
                }
                if ((childAt2 != gz3Var.y || gz3Var.W) && (childAt2 != gz3Var.E || gz3Var.b0)) {
                    paddingLeft3 = ck9.w(3.0f, childAt2.getMeasuredWidth(), paddingLeft3);
                }
            }
            i7++;
        }
        if (dz3Var != null) {
            Long l3 = dz3Var.a;
            if (getPaddingRight() + dz3Var.getMeasuredWidth() + paddingLeft3 <= gz3Var.getMeasuredWidth()) {
                int i8 = i3 - i;
                paddingLeft3 = (i8 - getPaddingRight()) - dz3Var.getMeasuredWidth();
                dz3Var.layout(paddingLeft3, i5 - (dz3Var.getMeasuredHeight() / 2), i8 - getPaddingRight(), (dz3Var.getMeasuredHeight() / 2) + i5);
            } else {
                dz3Var.layout(paddingLeft3, i5 - (dz3Var.getMeasuredHeight() / 2), dz3Var.getMeasuredWidth() + paddingLeft3, (dz3Var.getMeasuredHeight() / 2) + i5);
            }
            if (l3 != null) {
                if (ej6Var.f(l3.longValue()) != null && ((Integer) ej6Var.f(l3.longValue())).intValue() != paddingLeft3) {
                    dz3Var.setTranslationX(((Integer) ej6Var.f(l3.longValue())).intValue() - paddingLeft3);
                    dz3Var.animate().translationX(0.0f).setDuration(350L).start();
                }
                ej6Var.k(l3.longValue(), Integer.valueOf(paddingLeft3));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        dz3 dz3Var;
        dz3 dz3Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        gz3 gz3Var = this.r;
        float f = 0.0f;
        int alpha = paddingRight - ((int) ((gz3Var.W || (dz3Var2 = gz3Var.y) == null) ? 0.0f : dz3Var2.getAlpha() * gl.M(33.0f)));
        if (!gz3Var.b0 && (dz3Var = gz3Var.E) != null) {
            f = dz3Var.getAlpha() * gl.M(33.0f);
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
