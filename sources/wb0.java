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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class wb0 extends ne0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb0(cw0 cw0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = cw0Var;
        this.a = new ml(this, this, (byte) 1);
    }

    @Override // ne0
    public final ImageReceiver c() {
        switch (this.H) {
            case 6:
                return new ml(this, this, (byte) 4);
            default:
                return super.c();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                super.invalidate();
                ((xb0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate();
                break;
            case 2:
                m81 m81Var = ((ui1) obj).h;
                if (m81Var != null) {
                    m81Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                m81 m81Var2 = ((ha2) obj).f;
                if (m81Var2 != null) {
                    m81Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!rl5.b(this)) {
                    super.invalidate();
                    ((c04) obj).f();
                    break;
                }
                break;
            case 5:
                m81 m81Var3 = ((xf5) obj).e;
                if (m81Var3 != null) {
                    m81Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                m81 m81Var4 = ((jj6) obj).h;
                if (m81Var4 != null) {
                    m81Var4.invalidate();
                }
                super.invalidate();
                break;
        }
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 1:
                if (!((cw0) obj).w) {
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
                    RectF rectF = gl.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((va8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                yja yjaVar = (yja) obj;
                wb0 wb0Var = yjaVar.b;
                float f = wb0Var.getImageReceiver().B() ? 1.0f - wb0Var.getImageReceiver().i1 : 1.0f;
                yjaVar.d.setAlpha(f);
                yjaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                agc agcVar = (agc) obj;
                b92 b92Var = agcVar.U;
                if (!agcVar.G) {
                    super.onDraw(canvas);
                    break;
                } else {
                    b92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    vbb.h(agcVar.V, canvas, this.a, b92Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                u0d u0dVar = (u0d) obj;
                v0d v0dVar = u0dVar.s;
                Object obj2 = u0dVar.h;
                if ((obj2 instanceof p1d) || (obj2 instanceof q1d)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, v0dVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), v0dVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), v0dVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, v0dVar.n);
                }
                if (u0dVar.e) {
                    v0dVar.r.setColor(etb.b0);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, gl.M(20.0f), v0dVar.r);
                    Drawable drawable = v0dVar.w;
                    drawable.setBounds(pp1.A(2, measuredWidth, drawable), pp1.y(2, measuredHeight, v0dVar.w), pp1.w(2, measuredWidth, v0dVar.w), pp1.i(2, measuredHeight, v0dVar.w));
                    v0dVar.w.draw(canvas);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(240.0f), TLObject.FLAG_30));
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
                if (!((agc) this.I).U.a(this, motionEvent)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // ne0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.H) {
            case 6:
                return drawable == ((zf6) this.I).n || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((xb0) this.I).invalidate();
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
                ((xb0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 2:
                m81 m81Var = ((ui1) obj).h;
                if (m81Var != null) {
                    m81Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                m81 m81Var2 = ((ha2) obj).f;
                if (m81Var2 != null) {
                    m81Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!rl5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                m81 m81Var3 = ((xf5) obj).e;
                if (m81Var3 != null) {
                    m81Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                m81 m81Var4 = ((jj6) obj).h;
                if (m81Var4 != null) {
                    m81Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
