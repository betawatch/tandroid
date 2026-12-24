// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class yr0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final io c;
    public final gn d;
    public lr e;
    public final wr0[] f;
    public wr0 h;
    public kyc n;
    public Runnable r;

    public yr0(Context context, h8c h8cVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        m93 m93Var = m93.h;
        this.c = new io(this, 0L, 320L, m93Var);
        this.d = new gn(this, 320L, m93Var, 0);
        lr lrVar = new lr((byte) 2, false);
        lrVar.c = new xr0();
        lrVar.d = new xr0();
        this.e = lrVar;
        this.f = new wr0[]{new wr0(this), new wr0(this)};
        setWillNotDraw(false);
        paint2.setColor(l8c.q1(0.1f, -16777216));
        lr lrVar2 = this.e;
        int u0 = l8c.u0(l8c.X5, h8cVar);
        lrVar2.b = u0;
        paint.setColor(u0);
    }

    public static void b(jp jpVar, xr0 xr0Var, boolean z) {
        jpVar.a();
        if (xr0Var.f == 0) {
            jpVar.t(xr0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) xr0Var.e);
        spannableStringBuilder.setSpan(new co(xr0Var.f, 1.4f, jpVar.a.getFontMetricsInt()), 0, 1, 33);
        jpVar.t(spannableStringBuilder, z, true);
    }

    public final wr0 a(float f, float f2) {
        int i = 0;
        while (true) {
            wr0[] wr0VarArr = this.f;
            if (i >= wr0VarArr.length) {
                return null;
            }
            lr lrVar = this.e;
            xr0 xr0Var = (xr0) (i == 0 ? lrVar.c : lrVar.d);
            if (wr0VarArr[i].a.contains(f, f2) && xr0Var.a && xr0Var.b) {
                return wr0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jh1 jh1Var;
        float f;
        float f2;
        tm2 tm2Var;
        float f3;
        float f4;
        float f5;
        float f6;
        yr0 yr0Var;
        l4a l4aVar;
        int i;
        yr0 yr0Var2 = this;
        float height = yr0Var2.getHeight() - yr0Var2.c.f(false, yr0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, yr0Var2.getWidth(), height, yr0Var2.b);
        int a = yr0Var2.d.a(yr0Var2.e.b, false);
        Paint paint = yr0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, yr0Var2.getWidth(), yr0Var2.getHeight(), paint);
        float f7 = height;
        String str = ((xr0) yr0Var2.e.d).i;
        wr0[] wr0VarArr = yr0Var2.f;
        int i2 = 1;
        int i3 = wr0VarArr[1].b.c < wr0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            wr0 wr0Var = wr0VarArr[i4];
            lr lrVar = yr0Var2.e;
            xr0 xr0Var = (xr0) (i4 == 0 ? lrVar.c : lrVar.d);
            io ioVar = wr0Var.b;
            jh1 jh1Var2 = wr0Var.p;
            Paint paint2 = wr0Var.k;
            l4a l4aVar2 = wr0Var.n;
            tm2 tm2Var2 = wr0Var.o;
            gn gnVar = wr0Var.g;
            jp jpVar = wr0Var.l;
            wr0[] wr0VarArr2 = wr0VarArr;
            RectF rectF = wr0Var.a;
            float f8 = f7;
            float e = ioVar.e(xr0Var.a);
            boolean z = xr0Var.a;
            int i5 = i3;
            io ioVar2 = wr0Var.c;
            int i6 = i4;
            if (z) {
                lr lrVar2 = yr0Var2.e;
                jh1Var = jh1Var2;
                if (((xr0) lrVar2.d).a && ((xr0) lrVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                f2 = ioVar2.f(false, f);
            } else {
                f2 = ioVar2.c;
                jh1Var = jh1Var2;
            }
            boolean z2 = xr0Var.a;
            io ioVar3 = wr0Var.d;
            if (z2) {
                lr lrVar3 = yr0Var2.e;
                tm2Var = tm2Var2;
                if (((xr0) lrVar3.d).a && ((xr0) lrVar3.c).a) {
                    f3 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f3 = 0.0f;
                }
                f4 = ioVar3.f(false, f3);
            } else {
                f4 = ioVar3.c;
                tm2Var = tm2Var2;
            }
            boolean z3 = xr0Var.a;
            io ioVar4 = wr0Var.e;
            if (z3) {
                lr lrVar4 = yr0Var2.e;
                f5 = ioVar4.f(false, (((xr0) lrVar4.d).a && ((xr0) lrVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
            } else {
                f5 = ioVar4.c;
            }
            float V1 = cn.V1((getWidth() - cn.M(26.0f)) / 2.0f, getWidth() - cn.M(16.0f), f5);
            float M = cn.M(44.0f);
            float f9 = V1 / 2.0f;
            float V12 = cn.V1(cn.M(8.0f), ((getWidth() - cn.M(26.0f)) / 2.0f) + cn.M(18.0f), f2) + f9;
            float f10 = M / 2.0f;
            float Y1 = f8 + cn.Y1(f4, cn.M(7.0f), cn.M(58.0f)) + f10;
            rectF.set(V12 - f9, Y1 - f10, f9 + V12, f10 + Y1);
            float e2 = wr0Var.h.e(xr0Var.c);
            float e3 = wr0Var.i.e(xr0Var.d);
            canvas.save();
            float V13 = cn.V1(0.7f, 1.0f, e) * wr0Var.j.a(0.02f);
            canvas.scale(V13, V13, V12, Y1);
            paint2.setColor(l8c.q1(e, wr0Var.f.a(xr0Var.g, false)));
            canvas.drawRoundRect(rectF, cn.M(9.0f), cn.M(9.0f), paint2);
            if (e2 < 1.0f) {
                canvas.save();
                float f11 = 1.0f - e2;
                float V14 = cn.V1(0.75f, 1.0f, f11);
                canvas.scale(V14, V14, V12, Y1);
                canvas.translate(0.0f, cn.M(-10.0f) * e2);
                float f12 = f11 * e;
                int q1 = l8c.q1(f12, gnVar.a(xr0Var.h, false));
                if (jpVar.a0 != q1) {
                    jpVar.a0 = q1;
                    jpVar.b0 = new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN);
                }
                jpVar.u(l8c.q1(f12, gnVar.a(xr0Var.h, false)));
                jpVar.p(rectF);
                jpVar.draw(canvas);
                canvas.restore();
            }
            if (e2 > 0.0f) {
                canvas.save();
                float V15 = cn.V1(0.75f, 1.0f, e2);
                canvas.scale(V15, V15, V12, Y1);
                canvas.translate(0.0f, (1.0f - e2) * cn.M(10.0f));
                tm2 tm2Var3 = tm2Var;
                tm2Var3.b(l8c.q1(e2 * e, gnVar.a(xr0Var.h, false)));
                tm2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                tm2Var3.draw(canvas);
                canvas.restore();
                f6 = 0.0f;
            } else {
                f6 = 0.0f;
            }
            if (e3 > f6) {
                int q12 = l8c.q1(e * e3, gnVar.a(xr0Var.h, false));
                jh1 jh1Var3 = jh1Var;
                jh1Var3.b(q12, 64);
                yr0Var = this;
                jh1Var3.a(cn.M(8.0f), canvas, rectF, yr0Var);
            } else {
                yr0Var = this;
            }
            if (wr0Var.m != l8c.q1(0.15f, xr0Var.h)) {
                int q13 = l8c.q1(0.15f, xr0Var.h);
                wr0Var.m = q13;
                l4aVar = l4aVar2;
                i = 1;
                l8c.G1(l4aVar, q13, true);
            } else {
                l4aVar = l4aVar2;
                i = 1;
            }
            l4aVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            l4aVar.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            yr0Var2 = yr0Var;
            i2 = i;
            wr0VarArr = wr0VarArr2;
            f7 = f8;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        lr lrVar = this.e;
        boolean z = ((xr0) lrVar.c).a;
        int i = (z || ((xr0) lrVar.d).a) ? 1 : 0;
        if (z) {
            xr0 xr0Var = (xr0) lrVar.d;
            if (xr0Var.a && ("top".equalsIgnoreCase(xr0Var.i) || "bottom".equalsIgnoreCase(((xr0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        return i == 1 ? cn.M(58.0f) : cn.M(109.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(109.0f) + 1, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kyc kycVar;
        if (motionEvent.getAction() == 0) {
            wr0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                wr0 a2 = a(motionEvent.getX(), motionEvent.getY());
                wr0 wr0Var = this.h;
                if (a2 == wr0Var && (kycVar = this.n) != null) {
                    kycVar.a(Boolean.valueOf(wr0Var == this.f[0]));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        return this.h != null;
    }

    public void setOnButtonClickListener(kyc kycVar) {
        this.n = kycVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        wr0[] wr0VarArr = this.f;
        wr0 wr0Var = wr0VarArr[0];
        if (wr0Var.n != drawable && wr0Var.o != drawable) {
            wr0 wr0Var2 = wr0VarArr[1];
            if (wr0Var2.n != drawable && wr0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
