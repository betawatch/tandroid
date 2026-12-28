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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class vq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final sn c;
    public final rm d;
    public wq e;
    public final tq0[] f;
    public tq0 h;
    public d8f n;
    public Runnable r;

    public vq0(Context context, wie wieVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        h63 h63Var = h63.h;
        this.c = new sn(this, 0L, 320L, h63Var);
        this.d = new rm(this, 320L, h63Var, 0);
        wq wqVar = new wq((byte) 2, false);
        wqVar.c = new uq0();
        wqVar.d = new uq0();
        this.e = wqVar;
        this.f = new tq0[]{new tq0(this), new tq0(this)};
        setWillNotDraw(false);
        paint2.setColor(aje.q1(0.1f, -16777216));
        wq wqVar2 = this.e;
        int u0 = aje.u0(aje.X5, wieVar);
        wqVar2.b = u0;
        paint.setColor(u0);
    }

    public static void b(uo uoVar, uq0 uq0Var, boolean z) {
        uoVar.a();
        if (uq0Var.f == 0) {
            uoVar.t(uq0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) uq0Var.e);
        spannableStringBuilder.setSpan(new nn(uq0Var.f, 1.4f, uoVar.a.getFontMetricsInt()), 0, 1, 33);
        uoVar.t(spannableStringBuilder, z, true);
    }

    public final tq0 a(float f, float f2) {
        int i = 0;
        while (true) {
            tq0[] tq0VarArr = this.f;
            if (i >= tq0VarArr.length) {
                return null;
            }
            wq wqVar = this.e;
            uq0 uq0Var = (uq0) (i == 0 ? wqVar.c : wqVar.d);
            if (tq0VarArr[i].a.contains(f, f2) && uq0Var.a && uq0Var.b) {
                return tq0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        uf1 uf1Var;
        float f;
        float f2;
        xj2 xj2Var;
        float f3;
        float f4;
        float f5;
        float f6;
        vq0 vq0Var;
        wu9 wu9Var;
        int i;
        vq0 vq0Var2 = this;
        float height = vq0Var2.getHeight() - vq0Var2.c.f(false, vq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, vq0Var2.getWidth(), height, vq0Var2.b);
        int a = vq0Var2.d.a(vq0Var2.e.b, false);
        Paint paint = vq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, vq0Var2.getWidth(), vq0Var2.getHeight(), paint);
        float f7 = height;
        String str = ((uq0) vq0Var2.e.d).i;
        tq0[] tq0VarArr = vq0Var2.f;
        int i2 = 1;
        int i3 = tq0VarArr[1].b.c < tq0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            tq0 tq0Var = tq0VarArr[i4];
            wq wqVar = vq0Var2.e;
            uq0 uq0Var = (uq0) (i4 == 0 ? wqVar.c : wqVar.d);
            sn snVar = tq0Var.b;
            uf1 uf1Var2 = tq0Var.p;
            Paint paint2 = tq0Var.k;
            wu9 wu9Var2 = tq0Var.n;
            xj2 xj2Var2 = tq0Var.o;
            rm rmVar = tq0Var.g;
            uo uoVar = tq0Var.l;
            tq0[] tq0VarArr2 = tq0VarArr;
            RectF rectF = tq0Var.a;
            float f8 = f7;
            float e = snVar.e(uq0Var.a);
            boolean z = uq0Var.a;
            int i5 = i3;
            sn snVar2 = tq0Var.c;
            int i6 = i4;
            if (z) {
                wq wqVar2 = vq0Var2.e;
                uf1Var = uf1Var2;
                if (((uq0) wqVar2.d).a && ((uq0) wqVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                f2 = snVar2.f(false, f);
            } else {
                f2 = snVar2.c;
                uf1Var = uf1Var2;
            }
            boolean z2 = uq0Var.a;
            sn snVar3 = tq0Var.d;
            if (z2) {
                wq wqVar3 = vq0Var2.e;
                xj2Var = xj2Var2;
                if (((uq0) wqVar3.d).a && ((uq0) wqVar3.c).a) {
                    f3 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f3 = 0.0f;
                }
                f4 = snVar3.f(false, f3);
            } else {
                f4 = snVar3.c;
                xj2Var = xj2Var2;
            }
            boolean z3 = uq0Var.a;
            sn snVar4 = tq0Var.e;
            if (z3) {
                wq wqVar4 = vq0Var2.e;
                f5 = snVar4.f(false, (((uq0) wqVar4.d).a && ((uq0) wqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
            } else {
                f5 = snVar4.c;
            }
            float V1 = nm.V1((getWidth() - nm.M(26.0f)) / 2.0f, getWidth() - nm.M(16.0f), f5);
            float M = nm.M(44.0f);
            float f9 = V1 / 2.0f;
            float V12 = nm.V1(nm.M(8.0f), ((getWidth() - nm.M(26.0f)) / 2.0f) + nm.M(18.0f), f2) + f9;
            float f10 = M / 2.0f;
            float Y1 = f8 + nm.Y1(f4, nm.M(7.0f), nm.M(58.0f)) + f10;
            rectF.set(V12 - f9, Y1 - f10, f9 + V12, f10 + Y1);
            float e2 = tq0Var.h.e(uq0Var.c);
            float e3 = tq0Var.i.e(uq0Var.d);
            canvas.save();
            float V13 = nm.V1(0.7f, 1.0f, e) * tq0Var.j.a(0.02f);
            canvas.scale(V13, V13, V12, Y1);
            paint2.setColor(aje.q1(e, tq0Var.f.a(uq0Var.g, false)));
            canvas.drawRoundRect(rectF, nm.M(9.0f), nm.M(9.0f), paint2);
            if (e2 < 1.0f) {
                canvas.save();
                float f11 = 1.0f - e2;
                float V14 = nm.V1(0.75f, 1.0f, f11);
                canvas.scale(V14, V14, V12, Y1);
                canvas.translate(0.0f, nm.M(-10.0f) * e2);
                float f12 = f11 * e;
                int q1 = aje.q1(f12, rmVar.a(uq0Var.h, false));
                if (uoVar.a0 != q1) {
                    uoVar.a0 = q1;
                    uoVar.b0 = new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN);
                }
                uoVar.u(aje.q1(f12, rmVar.a(uq0Var.h, false)));
                uoVar.p(rectF);
                uoVar.draw(canvas);
                canvas.restore();
            }
            if (e2 > 0.0f) {
                canvas.save();
                float V15 = nm.V1(0.75f, 1.0f, e2);
                canvas.scale(V15, V15, V12, Y1);
                canvas.translate(0.0f, (1.0f - e2) * nm.M(10.0f));
                xj2 xj2Var3 = xj2Var;
                xj2Var3.b(aje.q1(e2 * e, rmVar.a(uq0Var.h, false)));
                xj2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                xj2Var3.draw(canvas);
                canvas.restore();
                f6 = 0.0f;
            } else {
                f6 = 0.0f;
            }
            if (e3 > f6) {
                int q12 = aje.q1(e * e3, rmVar.a(uq0Var.h, false));
                uf1 uf1Var3 = uf1Var;
                uf1Var3.b(q12, 64);
                vq0Var = this;
                uf1Var3.a(nm.M(8.0f), canvas, rectF, vq0Var);
            } else {
                vq0Var = this;
            }
            if (tq0Var.m != aje.q1(0.15f, uq0Var.h)) {
                int q13 = aje.q1(0.15f, uq0Var.h);
                tq0Var.m = q13;
                wu9Var = wu9Var2;
                i = 1;
                aje.G1(wu9Var, q13, true);
            } else {
                wu9Var = wu9Var2;
                i = 1;
            }
            wu9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            wu9Var.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            vq0Var2 = vq0Var;
            i2 = i;
            tq0VarArr = tq0VarArr2;
            f7 = f8;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        wq wqVar = this.e;
        boolean z = ((uq0) wqVar.c).a;
        int i = (z || ((uq0) wqVar.d).a) ? 1 : 0;
        if (z) {
            uq0 uq0Var = (uq0) wqVar.d;
            if (uq0Var.a && ("top".equalsIgnoreCase(uq0Var.i) || "bottom".equalsIgnoreCase(((uq0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        return i == 1 ? nm.M(58.0f) : nm.M(109.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(109.0f) + 1, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d8f d8fVar;
        if (motionEvent.getAction() == 0) {
            tq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                tq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                tq0 tq0Var = this.h;
                if (a2 == tq0Var && (d8fVar = this.n) != null) {
                    d8fVar.a(Boolean.valueOf(tq0Var == this.f[0]));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        return this.h != null;
    }

    public void setOnButtonClickListener(d8f d8fVar) {
        this.n = d8fVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        tq0[] tq0VarArr = this.f;
        tq0 tq0Var = tq0VarArr[0];
        if (tq0Var.n != drawable && tq0Var.o != drawable) {
            tq0 tq0Var2 = tq0VarArr[1];
            if (tq0Var2.n != drawable && tq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
