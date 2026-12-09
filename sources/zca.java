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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zca extends FrameLayout implements fwb {
    public final va7 E;
    public final gn F;
    public final gn G;
    public final gn H;
    public final ho I;
    public final pg0 a;
    public final int b;
    public int c;
    public final int d;
    public final qua e;
    public final qua f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final iwb x;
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
    public zca(iwb iwbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = njc.t0;
        va7 va7Var = new va7(this, (byte) 28);
        this.E = va7Var;
        t63 t63Var = t63.h;
        this.F = new gn(350L, this, t63Var);
        this.G = new gn(350L, this, t63Var);
        this.H = new gn(350L, this, t63Var);
        ho hoVar = new ho(false, true, false);
        this.I = hoVar;
        hoVar.n(0.3f, 320L, t63Var);
        hoVar.w(bm.M(12.0f));
        hoVar.x(Typeface.DEFAULT_BOLD);
        hoVar.b = 17;
        hoVar.setCallback(this);
        this.x = iwbVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = kh6.a0;
        addView(imageView, k1f.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        qua quaVar = new qua(context);
        this.f = quaVar;
        quaVar.setTextSize(16);
        quaVar.setGravity(kh6.a0 ? 5 : 3);
        quaVar.setTypeface(bm.o());
        boolean z4 = kh6.a0;
        addView(quaVar, k1f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        qua quaVar2 = new qua(context);
        this.e = quaVar2;
        quaVar2.setTextSize(14);
        lxb.W(quaVar2, nwb.A6, iwbVar);
        quaVar2.setGravity(kh6.a0 ? 5 : 3);
        boolean z5 = kh6.a0;
        addView(quaVar2, k1f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        quaVar.setTag(Integer.valueOf(z ? z2 ? nwb.q7 : nwb.gj : nwb.dj));
        lxb.W(quaVar, z ? z2 ? nwb.q7 : nwb.gj : nwb.dj, iwbVar);
        if (!z) {
            i = nwb.bj;
            i2 = nwb.cj;
        } else {
            if (z2) {
                i3 = nwb.lk;
                imageView.setTag(Integer.valueOf(i3));
                pg0 h0 = nwb.h0(bm.M(46.0f), nwb.w0(!z ? z2 ? nwb.lk : nwb.ej : nwb.bj, iwbVar), nwb.w0(!z ? z2 ? nwb.lk : nwb.ej : nwb.bj, iwbVar));
                this.a = h0;
                this.c = 0;
                this.b = !z ? z2 ? nwb.lk : nwb.ej : nwb.bj;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    lxb.x(this, mutate, nwb.cj, iwbVar, PorterDuff.Mode.MULTIPLY);
                    zo2 zo2Var = new zo2(h0, mutate);
                    int M = bm.M(46.0f);
                    int M2 = bm.M(46.0f);
                    zo2Var.h = M;
                    zo2Var.n = M2;
                    int M3 = bm.M(24.0f);
                    int M4 = bm.M(24.0f);
                    zo2Var.e = M3;
                    zo2Var.f = M4;
                    imageView.setBackgroundDrawable(zo2Var);
                } else {
                    this.r = new RectF();
                    rma rmaVar = new rma(getContext(), z2 ? 5 : 4);
                    lxb.x(this, rmaVar, nwb.fj, iwbVar, PorterDuff.Mode.MULTIPLY);
                    zo2 zo2Var2 = new zo2(h0, rmaVar);
                    int M5 = bm.M(46.0f);
                    int M6 = bm.M(46.0f);
                    zo2Var2.h = M5;
                    zo2Var2.n = M6;
                    imageView.setBackgroundDrawable(zo2Var2);
                    if (!z2) {
                        bm.r(va7Var);
                        bm.g3(va7Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = nwb.ej;
            i2 = nwb.fj;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        pg0 h02 = nwb.h0(bm.M(46.0f), nwb.w0(!z ? z2 ? nwb.lk : nwb.ej : nwb.bj, iwbVar), nwb.w0(!z ? z2 ? nwb.lk : nwb.ej : nwb.bj, iwbVar));
        this.a = h02;
        this.c = 0;
        this.b = !z ? z2 ? nwb.lk : nwb.ej : nwb.bj;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        dj6 h = ej6.f(this.d).h(this.n);
        if (h == null) {
            b(kh6.M0(2131745282, null), kh6.M0(2131745277, null));
            return;
        }
        if (!this.w) {
            b(kh6.M0(2131745058, null), kh6.M0(2131745057, null));
            return;
        }
        String M0 = kh6.M0(2131744428, null);
        int i = h.h.k.edit_date;
        b(M0, kh6.D(i != 0 ? i : r0.date));
    }

    @Override // fwb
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
            va7 va7Var = this.E;
            bm.r(va7Var);
            bm.g3(va7Var, 1000L);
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
        float e;
        int i;
        Paint V0;
        boolean z = this.y;
        iwb iwbVar = this.x;
        if (!z || (V0 = nwb.V0("paintDivider", iwbVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(kh6.a0 ? 0.0f : bm.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(73.0f) : 0), getMeasuredHeight(), V0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        dj6 h = ej6.f(i2).h(this.n);
        gn gnVar = this.F;
        float f = gnVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        gn gnVar2 = this.G;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            gnVar2.getClass();
            e = gnVar2.e(false, 0.0f);
        } else {
            f = Math.abs(i - currentTime) / h.d;
            e = gnVar2.d(true);
        }
        float f2 = e;
        float f3 = f;
        if (f2 <= 0.0f) {
            return;
        }
        boolean z2 = kh6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(bm.M(13.0f), (getMeasuredHeight() / 2.0f) - bm.M(15.0f), bm.M(43.0f), (getMeasuredHeight() / 2.0f) + bm.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - bm.M(43.0f), (getMeasuredHeight() / 2.0f) - bm.M(15.0f), getMeasuredWidth() - bm.M(13.0f), (getMeasuredHeight() / 2.0f) + bm.M(15.0f));
        }
        canvas2.save();
        float U1 = bm.U1(0.6f, 1.0f, f2);
        canvas2.scale(U1, U1, rectF.centerX(), rectF.centerY());
        int w0 = nwb.w0(nwb.hj, iwbVar);
        nwb.l2.setColor(w0);
        int alpha = nwb.l2.getAlpha();
        float f4 = alpha;
        nwb.l2.setAlpha((int) (0.2f * f4 * f2));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, nwb.l2);
        nwb.l2.setAlpha((int) (f4 * f2));
        canvas.drawArc(this.r, -90.0f, gnVar.e(false, f3) * (-360.0f), false, nwb.l2);
        nwb.l2.setAlpha(alpha);
        ho hoVar = this.I;
        if (h != null) {
            hoVar.t(kh6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = hoVar.i.length();
        float e2 = this.H.e(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
        hoVar.u(w0);
        hoVar.C = (int) (f2 * 255.0f);
        hoVar.setBounds((int) rectF.left, (int) (rectF.centerY() - bm.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + bm.M(12.0f)));
        hoVar.draw(canvas);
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
        if (ej6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // fwb
    public final void updateColors() {
        int w0;
        pg0 pg0Var = this.a;
        if (pg0Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (w0 = nwb.w0(i, this.x)) == this.c) {
                    return;
                }
                this.c = w0;
                nwb.H1(pg0Var, w0, false);
                nwb.H1(pg0Var, w0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }
}
