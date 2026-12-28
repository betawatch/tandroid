// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ws9 extends vs9 {
    public bl2 i0;
    public l61 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public float o0;
    public int p0;
    public final Drawable q0;
    public int r0;

    public ws9(ft9 ft9Var, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(ft9Var, rect, i, spannableStringBuilder);
        this.q0 = h50.e(a.b, R.drawable.arrow_more);
        boolean z = pageblockblockquote.collapsed;
        this.m0 = z;
        this.n0 = z;
    }

    @Override // bs9
    public final float A() {
        l61 l61Var = this.j0;
        if (l61Var != null) {
            return l61Var.a(0.01f);
        }
        return 1.0f;
    }

    @Override // vs9, bs9
    public final int J() {
        if (!this.m0) {
            return super.J();
        }
        Rect rect = this.b;
        return (int) Math.min((this.c0.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.f0 + rect.bottom, super.J());
    }

    @Override // vs9, bs9
    public final void X(Canvas canvas) {
        l61 l61Var = this.j0;
        float a = l61Var != null ? l61Var.a(0.01f) : 1.0f;
        int i = this.c;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, i / 2.0f, J() / 2.0f);
        }
        boolean z = this.o0 > 0.0f;
        int i2 = (this.p0 - this.b.bottom) - this.g0;
        canvas.save();
        canvas.clipRect(0, 0, i, i2);
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, i, i2, null);
        }
        super.X(canvas);
        if (z) {
            if (this.i0 == null) {
                this.i0 = new bl2((byte) 17);
            }
            RectF rectF = nm.P;
            rectF.set(0.0f, i2 - nm.M(24.0f), i, i2 + 1);
            this.i0.l(canvas, rectF, 3, this.o0);
            canvas.restore();
        }
        canvas.restore();
        ft9 ft9Var = this.a;
        int h = ft9Var.y.h();
        int i3 = this.r0;
        Drawable drawable = this.q0;
        if (h != i3) {
            int h2 = ft9Var.y.h();
            this.r0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        ru3.e(this.q0, ft9Var.C - nm.M(24.0f), nm.M(8.0f) + ((i2 - nm.M(16.0f)) - nm.M(2.0f)), nm.M(16.0f), nm.M(16.0f), 17);
        canvas.save();
        canvas.rotate(nm.Y1(this.o0, yv7.J2, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
    }

    @Override // vs9, bs9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.l0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.l0 = false;
            }
            return super.Z(motionEvent);
        }
        ft9 ft9Var = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.l0 = Z;
            if (!Z) {
                this.k0 = true;
                l61 l61Var = this.j0;
                if (l61Var == null && (view = ft9Var.Q) != null) {
                    l61Var = new l61(view);
                    this.j0 = l61Var;
                }
                if (l61Var != null) {
                    l61Var.c(true);
                    return true;
                }
            }
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    this.k0 = false;
                    l61 l61Var2 = this.j0;
                    if (l61Var2 != null) {
                        l61Var2.c(false);
                    }
                }
                return this.k0;
            }
            if (!this.k0) {
                return false;
            }
            this.k0 = false;
            l61 l61Var3 = this.j0;
            if (l61Var3 != null) {
                l61Var3.c(false);
            }
            View view2 = ft9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            ft9Var.W();
            this.m0 = !this.m0;
            ft9Var.u = true;
            ft9Var.P();
            View view3 = ft9Var.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            od2 od2Var = ft9Var.E;
            hd2 hd2Var = ft9Var.F;
            if (od2Var != null && hd2Var != null) {
                hd2Var.y1(od2Var, true, true);
            }
        }
        return true;
    }

    @Override // bs9
    public final void e0() {
        super.e0();
        this.n0 = this.m0;
    }
}
