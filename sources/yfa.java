// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yfa extends FrameLayout implements h0c {
    public final ke7 E;
    public final gn F;
    public final gn G;
    public final gn H;
    public final io I;
    public final tx9 a;
    public final int b;
    public int c;
    public final int d;
    public final xxa e;
    public final xxa f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final k0c x;
    public boolean y;

    /* JADX WARN: Removed duplicated region for block: B:45:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yfa(k0c k0cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = znc.t0;
        ke7 ke7Var = new ke7(this, (byte) 27);
        this.E = ke7Var;
        a73 a73Var = a73.h;
        this.F = new gn(350L, this, a73Var);
        this.G = new gn(350L, this, a73Var);
        this.H = new gn(350L, this, a73Var);
        io ioVar = new io(false, true, false);
        this.I = ioVar;
        ioVar.n(0.3f, 320L, a73Var);
        ioVar.w(bm.M(12.0f));
        ioVar.x(Typeface.DEFAULT_BOLD);
        ioVar.b = 17;
        ioVar.setCallback(this);
        this.x = k0cVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = wi6.a0;
        addView(imageView, n6f.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.f = xxaVar;
        xxaVar.setTextSize(16);
        xxaVar.setGravity(wi6.a0 ? 5 : 3);
        xxaVar.setTypeface(bm.o());
        boolean z4 = wi6.a0;
        addView(xxaVar, n6f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        xxa xxaVar2 = new xxa(context);
        this.e = xxaVar2;
        xxaVar2.setTextSize(14);
        r1c.W(xxaVar2, p0c.u6, k0cVar);
        xxaVar2.setGravity(wi6.a0 ? 5 : 3);
        boolean z5 = wi6.a0;
        addView(xxaVar2, n6f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        xxaVar.setTag(Integer.valueOf(z ? z2 ? p0c.k7 : p0c.aj : p0c.Xi));
        r1c.W(xxaVar, z ? z2 ? p0c.k7 : p0c.aj : p0c.Xi, k0cVar);
        if (!z) {
            i = p0c.Vi;
            i2 = p0c.Wi;
        } else {
            if (z2) {
                i3 = p0c.fk;
                imageView.setTag(Integer.valueOf(i3));
                tx9 g0 = p0c.g0(bm.M(46.0f), p0c.u0(!z ? z2 ? p0c.fk : p0c.Yi : p0c.Vi, k0cVar), p0c.u0(!z ? z2 ? p0c.fk : p0c.Yi : p0c.Vi, k0cVar));
                this.a = g0;
                this.c = 0;
                this.b = !z ? z2 ? p0c.fk : p0c.Yi : p0c.Vi;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    r1c.x(this, mutate, p0c.Wi, k0cVar, PorterDuff.Mode.MULTIPLY);
                    jp2 jp2Var = new jp2(g0, mutate);
                    int M = bm.M(46.0f);
                    int M2 = bm.M(46.0f);
                    jp2Var.h = M;
                    jp2Var.n = M2;
                    int M3 = bm.M(24.0f);
                    int M4 = bm.M(24.0f);
                    jp2Var.e = M3;
                    jp2Var.f = M4;
                    imageView.setBackgroundDrawable(jp2Var);
                } else {
                    this.r = new RectF();
                    xpa xpaVar = new xpa(getContext(), z2 ? 5 : 4);
                    r1c.x(this, xpaVar, p0c.Zi, k0cVar, PorterDuff.Mode.MULTIPLY);
                    jp2 jp2Var2 = new jp2(g0, xpaVar);
                    int M5 = bm.M(46.0f);
                    int M6 = bm.M(46.0f);
                    jp2Var2.h = M5;
                    jp2Var2.n = M6;
                    imageView.setBackgroundDrawable(jp2Var2);
                    if (!z2) {
                        bm.r(ke7Var);
                        bm.h3(ke7Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = p0c.Yi;
            i2 = p0c.Zi;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        tx9 g02 = p0c.g0(bm.M(46.0f), p0c.u0(!z ? z2 ? p0c.fk : p0c.Yi : p0c.Vi, k0cVar), p0c.u0(!z ? z2 ? p0c.fk : p0c.Yi : p0c.Vi, k0cVar));
        this.a = g02;
        this.c = 0;
        this.b = !z ? z2 ? p0c.fk : p0c.Yi : p0c.Vi;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        pk6 h = qk6.f(this.d).h(this.n);
        if (h == null) {
            b(wi6.M0(2131745202, null), wi6.M0(2131745197, null));
            return;
        }
        if (!this.w) {
            b(wi6.M0(2131744978, null), wi6.M0(2131744977, null));
            return;
        }
        String M0 = wi6.M0(2131744319, null);
        int i = h.h.k.edit_date;
        b(M0, wi6.D(i != 0 ? i : r0.date));
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        int i = this.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public final void b(String str, String str2) {
        this.f.l(str, false);
        this.e.l(str2, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.r != null) {
            ke7 ke7Var = this.E;
            bm.r(ke7Var);
            bm.h3(ke7Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.E);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        int i;
        Paint U0;
        boolean z = this.y;
        k0c k0cVar = this.x;
        if (!z || (U0 = p0c.U0(k0cVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(wi6.a0 ? 0.0f : bm.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(73.0f) : 0), getMeasuredHeight(), U0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        pk6 h = qk6.f(i2).h(this.n);
        gn gnVar = this.F;
        float f2 = gnVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        gn gnVar2 = this.G;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            gnVar2.getClass();
            f = gnVar2.f(false, 0.0f);
        } else {
            f2 = Math.abs(i - currentTime) / h.d;
            f = gnVar2.e(true);
        }
        float f3 = f;
        float f4 = f2;
        if (f3 <= 0.0f) {
            return;
        }
        boolean z2 = wi6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(bm.M(13.0f), (getMeasuredHeight() / 2.0f) - bm.M(15.0f), bm.M(43.0f), (getMeasuredHeight() / 2.0f) + bm.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - bm.M(43.0f), (getMeasuredHeight() / 2.0f) - bm.M(15.0f), getMeasuredWidth() - bm.M(13.0f), (getMeasuredHeight() / 2.0f) + bm.M(15.0f));
        }
        canvas2.save();
        float V1 = bm.V1(0.6f, 1.0f, f3);
        canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
        int u0 = p0c.u0(p0c.bj, k0cVar);
        p0c.f2.setColor(u0);
        int alpha = p0c.f2.getAlpha();
        float f5 = alpha;
        p0c.f2.setAlpha((int) (0.2f * f5 * f3));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, p0c.f2);
        p0c.f2.setAlpha((int) (f5 * f3));
        canvas.drawArc(this.r, -90.0f, gnVar.f(false, f4) * (-360.0f), false, p0c.f2);
        p0c.f2.setAlpha(alpha);
        io ioVar = this.I;
        if (h != null) {
            ioVar.t(wi6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = ioVar.i.length();
        float f6 = this.H.f(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(f6, f6, rectF.centerX(), rectF.centerY());
        ioVar.u(u0);
        ioVar.C = (int) (f3 * 255.0f);
        ioVar.setBounds((int) rectF.left, (int) (rectF.centerY() - bm.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + bm.M(12.0f)));
        ioVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (qk6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // h0c
    public final void updateColors() {
        int u0;
        tx9 tx9Var = this.a;
        if (tx9Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (u0 = p0c.u0(i, this.x)) == this.c) {
                    return;
                }
                this.c = u0;
                p0c.F1(tx9Var, u0, false);
                p0c.F1(tx9Var, u0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }
}
