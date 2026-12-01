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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w9a extends FrameLayout implements vsb {
    public final g87 E;
    public final lm F;
    public final lm G;
    public final lm H;
    public final gn I;
    public final rf0 a;
    public final int b;
    public int c;
    public final int d;
    public final dra e;
    public final dra f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final ysb x;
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
    public w9a(ysb ysbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = bgc.t0;
        g87 g87Var = new g87(this, (byte) 28);
        this.E = g87Var;
        q53 q53Var = q53.h;
        this.F = new lm(350L, this, q53Var);
        this.G = new lm(350L, this, q53Var);
        this.H = new lm(350L, this, q53Var);
        gn gnVar = new gn(false, true, false);
        this.I = gnVar;
        gnVar.n(0.3f, 320L, q53Var);
        gnVar.w(gl.M(12.0f));
        gnVar.x(Typeface.DEFAULT_BOLD);
        gnVar.b = 17;
        gnVar.setCallback(this);
        this.x = ysbVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = ve6.a0;
        addView(imageView, uxe.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        dra draVar = new dra(context);
        this.f = draVar;
        draVar.setTextSize(16);
        draVar.setGravity(ve6.a0 ? 5 : 3);
        draVar.setTypeface(gl.o());
        boolean z4 = ve6.a0;
        addView(draVar, uxe.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        dra draVar2 = new dra(context);
        this.e = draVar2;
        draVar2.setTextSize(14);
        aub.W(draVar2, ctb.A6, ysbVar);
        draVar2.setGravity(ve6.a0 ? 5 : 3);
        boolean z5 = ve6.a0;
        addView(draVar2, uxe.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        draVar.setTag(Integer.valueOf(z ? z2 ? ctb.q7 : ctb.ij : ctb.fj));
        aub.W(draVar, z ? z2 ? ctb.q7 : ctb.ij : ctb.fj, ysbVar);
        if (!z) {
            i = ctb.dj;
            i2 = ctb.ej;
        } else {
            if (z2) {
                i3 = ctb.nk;
                imageView.setTag(Integer.valueOf(i3));
                rf0 h0 = ctb.h0(gl.M(46.0f), ctb.v0(!z ? z2 ? ctb.nk : ctb.gj : ctb.dj, ysbVar), ctb.v0(!z ? z2 ? ctb.nk : ctb.gj : ctb.dj, ysbVar));
                this.a = h0;
                this.c = 0;
                this.b = !z ? z2 ? ctb.nk : ctb.gj : ctb.dj;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    aub.x(this, mutate, ctb.ej, ysbVar, PorterDuff.Mode.MULTIPLY);
                    co2 co2Var = new co2(h0, mutate);
                    int M = gl.M(46.0f);
                    int M2 = gl.M(46.0f);
                    co2Var.h = M;
                    co2Var.n = M2;
                    int M3 = gl.M(24.0f);
                    int M4 = gl.M(24.0f);
                    co2Var.e = M3;
                    co2Var.f = M4;
                    imageView.setBackgroundDrawable(co2Var);
                } else {
                    this.r = new RectF();
                    mja mjaVar = new mja(getContext(), z2 ? 5 : 4);
                    aub.x(this, mjaVar, ctb.hj, ysbVar, PorterDuff.Mode.MULTIPLY);
                    co2 co2Var2 = new co2(h0, mjaVar);
                    int M5 = gl.M(46.0f);
                    int M6 = gl.M(46.0f);
                    co2Var2.h = M5;
                    co2Var2.n = M6;
                    imageView.setBackgroundDrawable(co2Var2);
                    if (!z2) {
                        gl.r(g87Var);
                        gl.e3(g87Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = ctb.gj;
            i2 = ctb.hj;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        rf0 h02 = ctb.h0(gl.M(46.0f), ctb.v0(!z ? z2 ? ctb.nk : ctb.gj : ctb.dj, ysbVar), ctb.v0(!z ? z2 ? ctb.nk : ctb.gj : ctb.dj, ysbVar));
        this.a = h02;
        this.c = 0;
        this.b = !z ? z2 ? ctb.nk : ctb.gj : ctb.dj;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        og6 h = pg6.f(this.d).h(this.n);
        if (h == null) {
            b(ve6.M0(2131745338, null), ve6.M0(2131745333, null));
            return;
        }
        if (!this.w) {
            b(ve6.M0(2131745114, null), ve6.M0(2131745113, null));
            return;
        }
        String M0 = ve6.M0(2131744487, null);
        int i = h.h.k.edit_date;
        b(M0, ve6.D(i != 0 ? i : r0.date));
    }

    @Override // vsb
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
            g87 g87Var = this.E;
            gl.r(g87Var);
            gl.e3(g87Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gl.r(this.E);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        int i;
        Paint U0;
        boolean z = this.y;
        ysb ysbVar = this.x;
        if (!z || (U0 = ctb.U0("paintDivider", ysbVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(ve6.a0 ? 0.0f : gl.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(73.0f) : 0), getMeasuredHeight(), U0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        og6 h = pg6.f(i2).h(this.n);
        lm lmVar = this.F;
        float f = lmVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        lm lmVar2 = this.G;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            lmVar2.getClass();
            e = lmVar2.e(false, 0.0f);
        } else {
            f = Math.abs(i - currentTime) / h.d;
            e = lmVar2.d(true);
        }
        float f2 = e;
        float f3 = f;
        if (f2 <= 0.0f) {
            return;
        }
        boolean z2 = ve6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(gl.M(13.0f), (getMeasuredHeight() / 2.0f) - gl.M(15.0f), gl.M(43.0f), (getMeasuredHeight() / 2.0f) + gl.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - gl.M(43.0f), (getMeasuredHeight() / 2.0f) - gl.M(15.0f), getMeasuredWidth() - gl.M(13.0f), (getMeasuredHeight() / 2.0f) + gl.M(15.0f));
        }
        canvas2.save();
        float S1 = gl.S1(0.6f, 1.0f, f2);
        canvas2.scale(S1, S1, rectF.centerX(), rectF.centerY());
        int v0 = ctb.v0(ctb.jj, ysbVar);
        ctb.l2.setColor(v0);
        int alpha = ctb.l2.getAlpha();
        float f4 = alpha;
        ctb.l2.setAlpha((int) (0.2f * f4 * f2));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, ctb.l2);
        ctb.l2.setAlpha((int) (f4 * f2));
        canvas.drawArc(this.r, -90.0f, lmVar.e(false, f3) * (-360.0f), false, ctb.l2);
        ctb.l2.setAlpha(alpha);
        gn gnVar = this.I;
        if (h != null) {
            gnVar.t(ve6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = gnVar.i.length();
        float e2 = this.H.e(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
        gnVar.u(v0);
        gnVar.C = (int) (f2 * 255.0f);
        gnVar.setBounds((int) rectF.left, (int) (rectF.centerY() - gl.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + gl.M(12.0f)));
        gnVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (pg6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // vsb
    public final void updateColors() {
        int v0;
        rf0 rf0Var = this.a;
        if (rf0Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (v0 = ctb.v0(i, this.x)) == this.c) {
                    return;
                }
                this.c = v0;
                ctb.F1(rf0Var, v0, false);
                ctb.F1(rf0Var, v0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }
}
