// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z0b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ m2b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0b(m2b m2bVar, Context context) {
        super(context);
        this.d = m2bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        m2b m2bVar = this.d;
        return (m2bVar.S2.a(3) * m2bVar.u2.getMeasuredHeight()) + (m2bVar.S2.a(2) * m2bVar.s2.getMeasuredHeight()) + (m2bVar.S2.a(1) * m2bVar.j2.getMeasuredHeight()) + (m2bVar.S2.a(0) * m2bVar.X1.getMeasuredHeight()) + m2bVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        o1b o1bVar;
        float max = Math.max(0.0f, getHeight() - a());
        m2b m2bVar = this.d;
        ce9 ce9Var = m2bVar.j1;
        int childCount = ce9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = ce9Var.getChildAt(childCount);
            ce9Var.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                if (S == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                }
                if (S == 1) {
                    max = childAt.getY();
                    break;
                }
                if (S == 0) {
                    max = childAt.getY() - m2bVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (m2bVar.S2.a(4) * m2bVar.K()) + max;
        Float f = m2bVar.R2;
        return (f == null || (o1bVar = m2bVar.S2) == null || o1bVar.c >= 1.0f) ? a : ul.T1(f.floatValue(), a, m2bVar.S2.c);
    }

    public final void c() {
        float b = b();
        m2b m2bVar = this.d;
        x0b x0bVar = m2bVar.V1;
        x0bVar.setTranslationY(b - x0bVar.getHeight());
        float l = Utilities.l(ul.z1(b - x0bVar.getHeight(), 0.0f, ul.M(32.0f)));
        x0bVar.setAlpha(m2bVar.S2.a(0) * l);
        x0bVar.setScaleX(ul.T1(0.5f, 1.0f, l));
        x0bVar.setScaleY(ul.T1(0.5f, 1.0f, l));
        i2b i2bVar = m2bVar.W1;
        i2bVar.setTranslationY(b);
        m2bVar.X1.setTranslationY(i2bVar.getRealHeight() + b);
        m2bVar.j2.setTranslationY(i2bVar.getRealHeight() + b);
        m2bVar.s2.setTranslationY(i2bVar.getRealHeight() + b);
        m2bVar.u2.setTranslationY(i2bVar.getRealHeight() + b);
        FrameLayout frameLayout = m2bVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - ul.n);
        }
        ul.T3(m2bVar.f2, m2bVar.j1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        m2b m2bVar = this.d;
        nz0 nz0Var = m2bVar.k1;
        FrameLayout frameLayout = m2bVar.c2;
        m2bVar.M0(canvas, this);
        canvas.save();
        float b = b();
        float M = ul.M(12.0f);
        RectF rectF = this.a;
        rectF.set(m2bVar.s0, b, getWidth() - m2bVar.s0, getHeight() + M);
        int w0 = svb.w0(svb.h5, m2bVar.H0);
        Paint paint = this.b;
        paint.setColor(w0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(m2bVar.s0, getHeight() - getPaddingBottom(), getWidth() - m2bVar.s0, getHeight(), paint);
            paint.setAlpha(yt7.d4);
        }
        c();
        canvas.restore();
        if (nz0Var != null && nz0Var.getVisibility() == 0 && nz0Var.getAlpha() > 0.0f) {
            if (nz0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(nz0Var.getX(), nz0Var.getY(), nz0Var.getMeasuredWidth() + nz0Var.getX(), nz0Var.getMeasuredHeight() + nz0Var.getY(), (int) (nz0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(nz0Var.getX(), nz0Var.getY(), nz0Var.getX() + nz0Var.getMeasuredWidth(), nz0Var.getY() + nz0Var.getMeasuredHeight());
            }
            canvas.translate(nz0Var.getX(), nz0Var.getY());
            nz0Var.draw(canvas);
            canvas.restore();
        }
        m2bVar.L0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            m2b m2bVar = this.d;
            if (m2bVar.b.isAttachedToWindow()) {
                m2bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        m2b m2bVar = this.d;
        if (view == m2bVar.k1) {
            return false;
        }
        if (view == m2bVar.V1) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipPath(this.c);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m2b m2bVar = this.d;
        FrameLayout frameLayout = m2bVar.e2;
        ry0 ry0Var = m2bVar.K2;
        if (ry0Var != null) {
            ry0Var.H(m2bVar.W1.getFinalHeight(), m2bVar.k1() + ((m2bVar.S2.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        m2bVar.J1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        m2b m2bVar = this.d;
        FrameLayout frameLayout = m2bVar.e2;
        int K = m2bVar.K();
        int i3 = 0;
        setPadding(0, 0, 0, K);
        i2b i2bVar = m2bVar.W1;
        i2bVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        m2bVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof uk5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(ul.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == m2bVar.j1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - K, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        ry0 ry0Var = m2bVar.K2;
        if (ry0Var != null) {
            int finalHeight = i2bVar.getFinalHeight();
            int k1 = m2bVar.k1();
            if (m2bVar.S2.d(1) && frameLayout.getVisibility() == 0) {
                i3 = frameLayout.getMeasuredHeight();
            }
            ry0Var.H(finalHeight, k1 + i3);
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - ul.n);
        }
    }
}
