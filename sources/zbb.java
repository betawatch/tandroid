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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class zbb extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ ndb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zbb(ndb ndbVar, Context context) {
        super(context);
        this.d = ndbVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        ndb ndbVar = this.d;
        return (ndbVar.c3.a(3) * ndbVar.A2.getMeasuredHeight()) + (ndbVar.c3.a(2) * ndbVar.y2.getMeasuredHeight()) + (ndbVar.c3.a(1) * ndbVar.p2.getMeasuredHeight()) + (ndbVar.c3.a(0) * ndbVar.a2.getMeasuredHeight()) + ndbVar.Z1.getRealHeight() + 0.0f;
    }

    public final float b() {
        pcb pcbVar;
        float max = Math.max(0.0f, getHeight() - a());
        ndb ndbVar = this.d;
        un9 un9Var = ndbVar.m1;
        int childCount = un9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = un9Var.getChildAt(childCount);
            un9Var.getClass();
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                if (U == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                }
                if (U == 1) {
                    max = childAt.getY();
                    break;
                }
                if (U == 0) {
                    max = childAt.getY() - ndbVar.Z1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (ndbVar.c3.a(4) * ndbVar.J()) + max;
        Float f = ndbVar.b3;
        return (f == null || (pcbVar = ndbVar.c3) == null || pcbVar.c >= 1.0f) ? a : cn.V1(f.floatValue(), a, ndbVar.c3.c);
    }

    public final void c() {
        float b = b();
        ndb ndbVar = this.d;
        xbb xbbVar = ndbVar.Y1;
        xbbVar.setTranslationY(b - xbbVar.getHeight());
        float l = Utilities.l(cn.B1(b - xbbVar.getHeight(), 0.0f, cn.M(32.0f)));
        xbbVar.setAlpha(ndbVar.c3.a(0) * l);
        xbbVar.setScaleX(cn.V1(0.5f, 1.0f, l));
        xbbVar.setScaleY(cn.V1(0.5f, 1.0f, l));
        jdb jdbVar = ndbVar.Z1;
        jdbVar.setTranslationY(b);
        ndbVar.a2.setTranslationY(jdbVar.getRealHeight() + b);
        ndbVar.p2.setTranslationY(jdbVar.getRealHeight() + b);
        ndbVar.y2.setTranslationY(jdbVar.getRealHeight() + b);
        ndbVar.A2.setTranslationY(jdbVar.getRealHeight() + b);
        FrameLayout frameLayout = ndbVar.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - cn.n);
        }
        cn.V3(ndbVar.l2, ndbVar.m1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ndb ndbVar = this.d;
        f11 f11Var = ndbVar.n1;
        FrameLayout frameLayout = ndbVar.i2;
        ndbVar.N0(canvas, this);
        canvas.save();
        float b = b();
        jdb jdbVar = ndbVar.Z1;
        float M = cn.M((jdbVar == null || !jdbVar.S) ? 12.0f : 20.0f);
        RectF rectF = this.a;
        rectF.set(ndbVar.v0, b, getWidth() - ndbVar.v0, getHeight() + M);
        int u0 = d7c.u0(d7c.b5, ndbVar.K0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(ndbVar.v0, getHeight() - getPaddingBottom(), getWidth() - ndbVar.v0, getHeight(), paint);
            paint.setAlpha(v28.d4);
        }
        c();
        canvas.restore();
        if (f11Var != null && f11Var.getVisibility() == 0 && f11Var.getAlpha() > 0.0f) {
            if (f11Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(f11Var.getX(), f11Var.getY(), f11Var.getMeasuredWidth() + f11Var.getX(), f11Var.getMeasuredHeight() + f11Var.getY(), (int) (f11Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(f11Var.getX(), f11Var.getY(), f11Var.getX() + f11Var.getMeasuredWidth(), f11Var.getY() + f11Var.getMeasuredHeight());
            }
            canvas.translate(f11Var.getX(), f11Var.getY());
            f11Var.draw(canvas);
            canvas.restore();
        }
        ndbVar.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            ndb ndbVar = this.d;
            if (ndbVar.b.isAttachedToWindow()) {
                ndbVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ndb ndbVar = this.d;
        if (view == ndbVar.n1) {
            return false;
        }
        if (view == ndbVar.Y1) {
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
        ndb ndbVar = this.d;
        FrameLayout frameLayout = ndbVar.k2;
        i01 i01Var = ndbVar.S2;
        if (i01Var != null) {
            i01Var.H(ndbVar.Z1.getFinalHeight(), ndbVar.o1() + ((ndbVar.c3.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        ndbVar.O1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ndb ndbVar = this.d;
        FrameLayout frameLayout = ndbVar.k2;
        int J = ndbVar.J();
        int i3 = 0;
        setPadding(0, 0, 0, J);
        jdb jdbVar = ndbVar.Z1;
        jdbVar.Q.setPadding(0, 0, 0, J);
        int size = View.MeasureSpec.getSize(i2);
        ndbVar.p1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof ss5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(cn.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == ndbVar.m1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - J, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        i01 i01Var = ndbVar.S2;
        if (i01Var != null) {
            int finalHeight = jdbVar.getFinalHeight();
            int o1 = ndbVar.o1();
            if (ndbVar.c3.d(1) && frameLayout.getVisibility() == 0) {
                i3 = frameLayout.getMeasuredHeight();
            }
            i01Var.H(finalHeight, o1 + i3);
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - cn.n);
        }
    }
}
