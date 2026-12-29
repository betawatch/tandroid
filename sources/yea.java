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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yea extends FrameLayout implements rle {
    public final oca H;
    public final sn I;
    public final sn J;
    public final sn K;
    public final uo L;
    public final qw9 a;
    public final int b;
    public int c;
    public final int d;
    public final bwa e;
    public final bwa f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final ule x;
    public boolean y;

    /* JADX WARN: Removed duplicated region for block: B:45:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yea(ule uleVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = t9f.w0;
        oca ocaVar = new oca(this, (byte) 1);
        this.H = ocaVar;
        i63 i63Var = i63.h;
        this.I = new sn(350L, this, i63Var);
        this.J = new sn(350L, this, i63Var);
        this.K = new sn(350L, this, i63Var);
        uo uoVar = new uo(false, true, false);
        this.L = uoVar;
        uoVar.n(0.3f, 320L, i63Var);
        uoVar.w(nm.M(12.0f));
        uoVar.x(Typeface.DEFAULT_BOLD);
        uoVar.b = 17;
        uoVar.setCallback(this);
        this.x = uleVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = fj6.a0;
        addView(imageView, euh.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        this.f = bwaVar;
        bwaVar.setTextSize(16);
        bwaVar.setGravity(fj6.a0 ? 5 : 3);
        bwaVar.setTypeface(nm.o());
        boolean z4 = fj6.a0;
        addView(bwaVar, euh.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        bwa bwaVar2 = new bwa(context);
        this.e = bwaVar2;
        bwaVar2.setTextSize(14);
        ane.W(bwaVar2, yle.u6, uleVar);
        bwaVar2.setGravity(fj6.a0 ? 5 : 3);
        boolean z5 = fj6.a0;
        addView(bwaVar2, euh.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        bwaVar.setTag(Integer.valueOf(z ? z2 ? yle.k7 : yle.aj : yle.Xi));
        ane.W(bwaVar, z ? z2 ? yle.k7 : yle.aj : yle.Xi, uleVar);
        if (!z) {
            i = yle.Vi;
            i2 = yle.Wi;
        } else {
            if (z2) {
                i3 = yle.fk;
                imageView.setTag(Integer.valueOf(i3));
                qw9 g0 = yle.g0(nm.M(46.0f), yle.u0(!z ? z2 ? yle.fk : yle.Yi : yle.Vi, uleVar), yle.u0(!z ? z2 ? yle.fk : yle.Yi : yle.Vi, uleVar));
                this.a = g0;
                this.c = 0;
                this.b = !z ? z2 ? yle.fk : yle.Yi : yle.Vi;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    ane.x(this, mutate, yle.Wi, uleVar, PorterDuff.Mode.MULTIPLY);
                    wo2 wo2Var = new wo2(g0, mutate);
                    int M = nm.M(46.0f);
                    int M2 = nm.M(46.0f);
                    wo2Var.h = M;
                    wo2Var.n = M2;
                    int M3 = nm.M(24.0f);
                    int M4 = nm.M(24.0f);
                    wo2Var.e = M3;
                    wo2Var.f = M4;
                    imageView.setBackgroundDrawable(wo2Var);
                } else {
                    this.r = new RectF();
                    roa roaVar = new roa(getContext(), z2 ? 5 : 4);
                    ane.x(this, roaVar, yle.Zi, uleVar, PorterDuff.Mode.MULTIPLY);
                    wo2 wo2Var2 = new wo2(g0, roaVar);
                    int M5 = nm.M(46.0f);
                    int M6 = nm.M(46.0f);
                    wo2Var2.h = M5;
                    wo2Var2.n = M6;
                    imageView.setBackgroundDrawable(wo2Var2);
                    if (!z2) {
                        nm.r(ocaVar);
                        nm.i3(ocaVar, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = yle.Yi;
            i2 = yle.Zi;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        qw9 g02 = yle.g0(nm.M(46.0f), yle.u0(!z ? z2 ? yle.fk : yle.Yi : yle.Vi, uleVar), yle.u0(!z ? z2 ? yle.fk : yle.Yi : yle.Vi, uleVar));
        this.a = g02;
        this.c = 0;
        this.b = !z ? z2 ? yle.fk : yle.Yi : yle.Vi;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        yk6 h = zk6.f(this.d).h(this.n);
        if (h == null) {
            b(fj6.M0(2131745141, null), fj6.M0(2131745136, null));
            return;
        }
        if (!this.w) {
            b(fj6.M0(2131744917, null), fj6.M0(2131744916, null));
            return;
        }
        String M0 = fj6.M0(2131744258, null);
        int i = h.h.k.edit_date;
        b(M0, fj6.D(i != 0 ? i : r0.date));
    }

    @Override // rle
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
            oca ocaVar = this.H;
            nm.r(ocaVar);
            nm.i3(ocaVar, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nm.r(this.H);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        int i;
        Paint V0;
        boolean z = this.y;
        ule uleVar = this.x;
        if (!z || (V0 = yle.V0(uleVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(fj6.a0 ? 0.0f : nm.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(73.0f) : 0), getMeasuredHeight(), V0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        yk6 h = zk6.f(i2).h(this.n);
        sn snVar = this.I;
        float f2 = snVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        sn snVar2 = this.J;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            snVar2.getClass();
            f = snVar2.f(false, 0.0f);
        } else {
            f2 = Math.abs(i - currentTime) / h.d;
            f = snVar2.e(true);
        }
        float f3 = f;
        float f4 = f2;
        if (f3 <= 0.0f) {
            return;
        }
        boolean z2 = fj6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(nm.M(13.0f), (getMeasuredHeight() / 2.0f) - nm.M(15.0f), nm.M(43.0f), (getMeasuredHeight() / 2.0f) + nm.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - nm.M(43.0f), (getMeasuredHeight() / 2.0f) - nm.M(15.0f), getMeasuredWidth() - nm.M(13.0f), (getMeasuredHeight() / 2.0f) + nm.M(15.0f));
        }
        canvas2.save();
        float V1 = nm.V1(0.6f, 1.0f, f3);
        canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
        int u0 = yle.u0(yle.bj, uleVar);
        yle.f2.setColor(u0);
        int alpha = yle.f2.getAlpha();
        float f5 = alpha;
        yle.f2.setAlpha((int) (0.2f * f5 * f3));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, yle.f2);
        yle.f2.setAlpha((int) (f5 * f3));
        canvas.drawArc(this.r, -90.0f, snVar.f(false, f4) * (-360.0f), false, yle.f2);
        yle.f2.setAlpha(alpha);
        uo uoVar = this.L;
        if (h != null) {
            uoVar.t(fj6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = uoVar.i.length();
        float f6 = this.K.f(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(f6, f6, rectF.centerX(), rectF.centerY());
        uoVar.u(u0);
        uoVar.C = (int) (f3 * 255.0f);
        uoVar.setBounds((int) rectF.left, (int) (rectF.centerY() - nm.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + nm.M(12.0f)));
        uoVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (zk6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // rle
    public final void updateColors() {
        int u0;
        qw9 qw9Var = this.a;
        if (qw9Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (u0 = yle.u0(i, this.x)) == this.c) {
                    return;
                }
                this.c = u0;
                yle.G1(qw9Var, u0, false);
                yle.G1(qw9Var, u0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.L || super.verifyDrawable(drawable);
    }
}
