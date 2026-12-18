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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class yq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final hn c;
    public final gm d;
    public lq e;
    public final wq0[] f;
    public wq0 h;
    public yvc n;
    public Runnable r;

    public yq0(Context context, f6c f6cVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        i83 i83Var = i83.h;
        this.c = new hn(this, 0L, 320L, i83Var);
        this.d = new gm(this, 320L, i83Var, 0);
        lq lqVar = new lq((byte) 2, false);
        lqVar.c = new xq0();
        lqVar.d = new xq0();
        this.e = lqVar;
        this.f = new wq0[]{new wq0(this), new wq0(this)};
        setWillNotDraw(false);
        paint2.setColor(j6c.p1(0.1f, -16777216));
        lq lqVar2 = this.e;
        int u0 = j6c.u0(j6c.X5, f6cVar);
        lqVar2.b = u0;
        paint.setColor(u0);
    }

    public static void b(jo joVar, xq0 xq0Var, boolean z) {
        joVar.a();
        if (xq0Var.f == 0) {
            joVar.t(xq0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) xq0Var.e);
        spannableStringBuilder.setSpan(new cn(xq0Var.f, 1.4f, joVar.a.getFontMetricsInt()), 0, 1, 33);
        joVar.t(spannableStringBuilder, z, true);
    }

    public final wq0 a(float f, float f2) {
        int i = 0;
        while (true) {
            wq0[] wq0VarArr = this.f;
            if (i >= wq0VarArr.length) {
                return null;
            }
            lq lqVar = this.e;
            xq0 xq0Var = (xq0) (i == 0 ? lqVar.c : lqVar.d);
            if (wq0VarArr[i].a.contains(f, f2) && xq0Var.a && xq0Var.b) {
                return wq0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lg1 lg1Var;
        float f;
        float e;
        ql2 ql2Var;
        float f2;
        float e2;
        float e3;
        float f3;
        yq0 yq0Var;
        w2a w2aVar;
        int i;
        yq0 yq0Var2 = this;
        float height = yq0Var2.getHeight() - yq0Var2.c.e(false, yq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, yq0Var2.getWidth(), height, yq0Var2.b);
        int a = yq0Var2.d.a(yq0Var2.e.b, false);
        Paint paint = yq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, yq0Var2.getWidth(), yq0Var2.getHeight(), paint);
        float f4 = height;
        String str = ((xq0) yq0Var2.e.d).i;
        wq0[] wq0VarArr = yq0Var2.f;
        int i2 = 1;
        int i3 = wq0VarArr[1].b.c < wq0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            wq0 wq0Var = wq0VarArr[i4];
            lq lqVar = yq0Var2.e;
            xq0 xq0Var = (xq0) (i4 == 0 ? lqVar.c : lqVar.d);
            hn hnVar = wq0Var.b;
            lg1 lg1Var2 = wq0Var.p;
            Paint paint2 = wq0Var.k;
            w2a w2aVar2 = wq0Var.n;
            ql2 ql2Var2 = wq0Var.o;
            gm gmVar = wq0Var.g;
            jo joVar = wq0Var.l;
            wq0[] wq0VarArr2 = wq0VarArr;
            RectF rectF = wq0Var.a;
            float f5 = f4;
            float d = hnVar.d(xq0Var.a);
            boolean z = xq0Var.a;
            int i5 = i3;
            hn hnVar2 = wq0Var.c;
            int i6 = i4;
            if (z) {
                lq lqVar2 = yq0Var2.e;
                lg1Var = lg1Var2;
                if (((xq0) lqVar2.d).a && ((xq0) lqVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                e = hnVar2.e(false, f);
            } else {
                e = hnVar2.c;
                lg1Var = lg1Var2;
            }
            boolean z2 = xq0Var.a;
            hn hnVar3 = wq0Var.d;
            if (z2) {
                lq lqVar3 = yq0Var2.e;
                ql2Var = ql2Var2;
                if (((xq0) lqVar3.d).a && ((xq0) lqVar3.c).a) {
                    f2 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f2 = 0.0f;
                }
                e2 = hnVar3.e(false, f2);
            } else {
                e2 = hnVar3.c;
                ql2Var = ql2Var2;
            }
            boolean z3 = xq0Var.a;
            hn hnVar4 = wq0Var.e;
            if (z3) {
                lq lqVar4 = yq0Var2.e;
                e3 = hnVar4.e(false, (((xq0) lqVar4.d).a && ((xq0) lqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
            } else {
                e3 = hnVar4.c;
            }
            float U1 = cm.U1((getWidth() - cm.M(26.0f)) / 2.0f, getWidth() - cm.M(16.0f), e3);
            float M = cm.M(44.0f);
            float f6 = U1 / 2.0f;
            float U12 = cm.U1(cm.M(8.0f), ((getWidth() - cm.M(26.0f)) / 2.0f) + cm.M(18.0f), e) + f6;
            float f7 = M / 2.0f;
            float X1 = f5 + cm.X1(e2, cm.M(7.0f), cm.M(58.0f)) + f7;
            rectF.set(U12 - f6, X1 - f7, f6 + U12, f7 + X1);
            float d2 = wq0Var.h.d(xq0Var.c);
            float d3 = wq0Var.i.d(xq0Var.d);
            canvas.save();
            float U13 = cm.U1(0.7f, 1.0f, d) * wq0Var.j.a(0.02f);
            canvas.scale(U13, U13, U12, X1);
            paint2.setColor(j6c.p1(d, wq0Var.f.a(xq0Var.g, false)));
            canvas.drawRoundRect(rectF, cm.M(9.0f), cm.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f8 = 1.0f - d2;
                float U14 = cm.U1(0.75f, 1.0f, f8);
                canvas.scale(U14, U14, U12, X1);
                canvas.translate(0.0f, cm.M(-10.0f) * d2);
                float f9 = f8 * d;
                int p1 = j6c.p1(f9, gmVar.a(xq0Var.h, false));
                if (joVar.a0 != p1) {
                    joVar.a0 = p1;
                    joVar.b0 = new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN);
                }
                joVar.u(j6c.p1(f9, gmVar.a(xq0Var.h, false)));
                joVar.p(rectF);
                joVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float U15 = cm.U1(0.75f, 1.0f, d2);
                canvas.scale(U15, U15, U12, X1);
                canvas.translate(0.0f, (1.0f - d2) * cm.M(10.0f));
                ql2 ql2Var3 = ql2Var;
                ql2Var3.b(j6c.p1(d2 * d, gmVar.a(xq0Var.h, false)));
                ql2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                ql2Var3.draw(canvas);
                canvas.restore();
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
            if (d3 > f3) {
                int p12 = j6c.p1(d * d3, gmVar.a(xq0Var.h, false));
                lg1 lg1Var3 = lg1Var;
                lg1Var3.b(p12, 64);
                yq0Var = this;
                lg1Var3.a(cm.M(8.0f), canvas, rectF, yq0Var);
            } else {
                yq0Var = this;
            }
            if (wq0Var.m != j6c.p1(0.15f, xq0Var.h)) {
                int p13 = j6c.p1(0.15f, xq0Var.h);
                wq0Var.m = p13;
                w2aVar = w2aVar2;
                i = 1;
                j6c.F1(w2aVar, p13, true);
            } else {
                w2aVar = w2aVar2;
                i = 1;
            }
            w2aVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            w2aVar.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            yq0Var2 = yq0Var;
            i2 = i;
            wq0VarArr = wq0VarArr2;
            f4 = f5;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        lq lqVar = this.e;
        boolean z = ((xq0) lqVar.c).a;
        int i = (z || ((xq0) lqVar.d).a) ? 1 : 0;
        if (z) {
            xq0 xq0Var = (xq0) lqVar.d;
            if (xq0Var.a && ("top".equalsIgnoreCase(xq0Var.i) || "bottom".equalsIgnoreCase(((xq0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        return i == 1 ? cm.M(58.0f) : cm.M(109.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(109.0f) + 1, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yvc yvcVar;
        if (motionEvent.getAction() == 0) {
            wq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                wq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                wq0 wq0Var = this.h;
                if (a2 == wq0Var && (yvcVar = this.n) != null) {
                    yvcVar.a(Boolean.valueOf(wq0Var == this.f[0]));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        return this.h != null;
    }

    public void setOnButtonClickListener(yvc yvcVar) {
        this.n = yvcVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        wq0[] wq0VarArr = this.f;
        wq0 wq0Var = wq0VarArr[0];
        if (wq0Var.n != drawable && wq0Var.o != drawable) {
            wq0 wq0Var2 = wq0VarArr[1];
            if (wq0Var2.n != drawable && wq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
