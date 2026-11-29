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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vz3 extends LinearLayout {
    public final zj6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ c04 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz3(c04 c04Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = c04Var;
        this.h = z;
        this.n = z2;
        this.a = new zj6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(owe.b(i, 0, getChildCount() - 1));
        if (childAt == null) {
            return;
        }
        rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
        rectF.set(rectF.centerX() - (childAt.getScaleX() * (rectF.width() / 2.0f)), rectF.centerY() - (childAt.getScaleY() * (rectF.height() / 2.0f)), (childAt.getScaleX() * (rectF.width() / 2.0f)) + rectF.centerX(), (childAt.getScaleY() * (rectF.height() / 2.0f)) + rectF.centerY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        c04 c04Var = this.r;
        boolean z = c04Var.h;
        b04 b04Var = c04Var.G;
        for (Map.Entry entry : c04Var.H.entrySet()) {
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
        mn mnVar = c04Var.r;
        if (mnVar == null) {
            mnVar = new mn(350L, this, r53.h);
            c04Var.r = mnVar;
        }
        float e = mnVar.e(false, c04Var.n ? 1.0f : 0.0f);
        int floor = (int) Math.floor(c04Var.K);
        int ceil = (int) Math.ceil(c04Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, ceil);
        float f2 = c04Var.K - floor;
        RectF rectF3 = this.e;
        hm.X1(rectF, rectF2, f2, rectF3);
        float l = b04Var != null ? 1.0f - Utilities.l(Math.abs(c04Var.K - ((c04Var.E != null ? 1 : 0) + 1))) : 0.0f;
        float f3 = c04Var.L;
        float f4 = (1.0f - f3) * 4.0f * f3;
        float z2 = yqb.z(f4, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = yqb.B(f4, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - z2, rectF3.centerY() - B, rectF3.centerX() + z2, rectF3.centerY() + B);
        float L = hm.L(hm.R1(8.0f, 16.0f, l));
        int k = c04Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) yqb.B(l, 0.5f, 1.0f, paint.getAlpha() * e));
        } else {
            paint.setAlpha((int) (paint.getAlpha() * e));
        }
        this.f.rewind();
        Path path = this.f;
        if (this.n) {
            float height = rectF3.height() / 2.0f;
            L = rectF3.height() / 2.0f;
            f = height;
        } else {
            f = L;
        }
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF3, f, L, direction);
        canvas.drawPath(this.f, paint);
        if (z) {
            this.f.rewind();
            a(rectF3, 1);
            this.f.addRoundRect(rectF3, hm.N(16.0f), hm.N(16.0f), direction);
            paint.setColor(c04Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (b04Var != null) {
            this.f.addCircle(hm.L(15.0f) + b04Var.getLeft(), (b04Var.getBottom() + b04Var.getTop()) / 2.0f, hm.L(15.0f), direction);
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
        zj6 zj6Var;
        TLRPC.StickerSet stickerSet;
        c04 c04Var = this.r;
        zz3 zz3Var = c04Var.F;
        int i5 = (i4 - i2) / 2;
        if (!this.h) {
            int childCount = (getChildCount() - (!c04Var.W ? 1 : 0)) - (!c04Var.b0 ? 1 : 0);
            int paddingLeft = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (hm.L(30.0f) * childCount)) / Math.max(1, childCount - 1));
            int paddingLeft2 = getPaddingLeft();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt((!c04Var.W ? 1 : 0) + (!c04Var.b0 ? 1 : 0) + i6);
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
            zj6Var = this.a;
            if (i7 >= childCount2) {
                break;
            }
            View childAt2 = getChildAt(i7);
            if (childAt2 != zz3Var && !c04Var.H.containsKey(childAt2) && childAt2 != null) {
                childAt2.layout(paddingLeft3, i5 - (childAt2.getMeasuredHeight() / 2), childAt2.getMeasuredWidth() + paddingLeft3, (childAt2.getMeasuredHeight() / 2) + i5);
                boolean z2 = childAt2 instanceof zz3;
                Long l = null;
                if (z2) {
                    zz3 zz3Var2 = (zz3) childAt2;
                    Long l2 = zz3Var2.a;
                    if (l2 == null) {
                        h24 h24Var = zz3Var2.w;
                        if (h24Var == null || (stickerSet = h24Var.b) == null) {
                            l2 = zz3Var2.r;
                            if (l2 == null) {
                                TLRPC.Document document = zz3Var2.s;
                                if (document != null) {
                                    l = Long.valueOf(document.id);
                                }
                            }
                        } else {
                            l = Long.valueOf(stickerSet.id);
                        }
                    }
                    l = l2;
                } else if (childAt2 instanceof b04) {
                    l = Long.valueOf(((b04) childAt2).h);
                }
                if (c04Var.O && z2) {
                    zz3 zz3Var3 = (zz3) childAt2;
                    if (zz3Var3.b) {
                        zz3Var3.b = false;
                        childAt2.setScaleX(0.0f);
                        childAt2.setScaleY(0.0f);
                        childAt2.setAlpha(0.0f);
                        childAt2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(lk5.d() ? 0L : 200L).setInterpolator(r53.h).start();
                    }
                }
                if (l != null) {
                    Integer num = (Integer) zj6Var.f(l.longValue());
                    if (num != null && num.intValue() != paddingLeft3 && Math.abs(num.intValue() - paddingLeft3) < hm.L(45.0f)) {
                        childAt2.setTranslationX(num.intValue() - paddingLeft3);
                        childAt2.animate().translationX(0.0f).setDuration(250L).setInterpolator(r53.h).start();
                    }
                    zj6Var.k(l.longValue(), Integer.valueOf(paddingLeft3));
                }
                if ((childAt2 != c04Var.y || c04Var.W) && (childAt2 != c04Var.E || c04Var.b0)) {
                    paddingLeft3 = mk9.w(3.0f, childAt2.getMeasuredWidth(), paddingLeft3);
                }
            }
            i7++;
        }
        if (zz3Var != null) {
            Long l3 = zz3Var.a;
            if (getPaddingRight() + zz3Var.getMeasuredWidth() + paddingLeft3 <= c04Var.getMeasuredWidth()) {
                int i8 = i3 - i;
                paddingLeft3 = (i8 - getPaddingRight()) - zz3Var.getMeasuredWidth();
                zz3Var.layout(paddingLeft3, i5 - (zz3Var.getMeasuredHeight() / 2), i8 - getPaddingRight(), (zz3Var.getMeasuredHeight() / 2) + i5);
            } else {
                zz3Var.layout(paddingLeft3, i5 - (zz3Var.getMeasuredHeight() / 2), zz3Var.getMeasuredWidth() + paddingLeft3, (zz3Var.getMeasuredHeight() / 2) + i5);
            }
            if (l3 != null) {
                if (zj6Var.f(l3.longValue()) != null && ((Integer) zj6Var.f(l3.longValue())).intValue() != paddingLeft3) {
                    zz3Var.setTranslationX(((Integer) zj6Var.f(l3.longValue())).intValue() - paddingLeft3);
                    zz3Var.animate().translationX(0.0f).setDuration(350L).start();
                }
                zj6Var.k(l3.longValue(), Integer.valueOf(paddingLeft3));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        zz3 zz3Var;
        zz3 zz3Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        c04 c04Var = this.r;
        float f = 0.0f;
        int alpha = paddingRight - ((int) ((c04Var.W || (zz3Var2 = c04Var.y) == null) ? 0.0f : zz3Var2.getAlpha() * hm.L(33.0f)));
        if (!c04Var.b0 && (zz3Var = c04Var.E) != null) {
            f = zz3Var.getAlpha() * hm.L(33.0f);
        }
        int i3 = alpha - ((int) f);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                i3 = childAt.getMeasuredWidth() + (i4 + 1 < getChildCount() ? hm.L(3.0f) : 0) + i3;
            }
        }
        if (this.h) {
            setMeasuredDimension(Math.max(i3, View.MeasureSpec.getSize(i)), View.MeasureSpec.getSize(i2));
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        }
    }
}
