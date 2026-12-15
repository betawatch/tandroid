// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vc0 extends mf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc0(zw0 zw0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = zw0Var;
        this.a = new hm(this, this, (byte) 1);
    }

    @Override // mf0
    public final ImageReceiver d() {
        switch (this.H) {
            case 6:
                return new hm(this, this, (byte) 4);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                super.invalidate();
                ((wc0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate();
                break;
            case 2:
                n91 n91Var = ((sj1) obj).f;
                if (n91Var != null) {
                    n91Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                n91 n91Var2 = ((fb2) obj).f;
                if (n91Var2 != null) {
                    n91Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!yo5.b(this)) {
                    super.invalidate();
                    ((s14) obj).f();
                    break;
                }
                break;
            case 5:
                n91 n91Var3 = ((ej5) obj).e;
                if (n91Var3 != null) {
                    n91Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                n91 n91Var4 = ((vm6) obj).h;
                if (n91Var4 != null) {
                    n91Var4.invalidate();
                }
                super.invalidate();
                break;
        }
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 1:
                if (!((zw0) obj).w) {
                    if (this.a.t() != null) {
                        this.a.i0(0.0f, 0.0f, getWidth(), (getWidth() / r2.getIntrinsicWidth()) * r2.getIntrinsicHeight());
                        this.a.h(canvas, null);
                        break;
                    }
                } else {
                    super.onDraw(canvas);
                    break;
                }
                break;
            case 8:
                if (this.a.R0) {
                    RectF rectF = bm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((ye8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                foa foaVar = (foa) obj;
                vc0 vc0Var = foaVar.b;
                float f = vc0Var.getImageReceiver().B() ? 1.0f - vc0Var.getImageReceiver().i1 : 1.0f;
                foaVar.d.setAlpha(f);
                foaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                tkc tkcVar = (tkc) obj;
                v92 v92Var = tkcVar.U;
                if (!tkcVar.G) {
                    super.onDraw(canvas);
                    break;
                } else {
                    v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ogb.h(tkcVar.V, canvas, this.a, v92Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                q5d q5dVar = (q5d) obj;
                r5d r5dVar = q5dVar.s;
                Object obj2 = q5dVar.h;
                if ((obj2 instanceof p6d) || (obj2 instanceof q6d)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, r5dVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), r5dVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), r5dVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, r5dVar.n);
                }
                if (q5dVar.e) {
                    r5dVar.r.setColor(vxb.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, bm.M(20.0f), r5dVar.r);
                    Drawable drawable = r5dVar.w;
                    drawable.setBounds(ds1.A(2, measuredWidth, drawable), ds1.z(2, measuredHeight, r5dVar.w), ds1.x(2, measuredWidth, r5dVar.w), ds1.m(2, measuredHeight, r5dVar.w));
                    r5dVar.w.draw(canvas);
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.H) {
            case 6:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(240.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.H) {
            case 10:
                if (!((tkc) this.I).U.a(this, motionEvent)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // mf0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.H) {
            case 6:
                return drawable == ((kj6) this.I).n || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vc0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((wc0) this.I).invalidate();
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                super.invalidate(i, i2, i3, i4);
                ((wc0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 2:
                n91 n91Var = ((sj1) obj).f;
                if (n91Var != null) {
                    n91Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                n91 n91Var2 = ((fb2) obj).f;
                if (n91Var2 != null) {
                    n91Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!yo5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                n91 n91Var3 = ((ej5) obj).e;
                if (n91Var3 != null) {
                    n91Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                n91 n91Var4 = ((vm6) obj).h;
                if (n91Var4 != null) {
                    n91Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
