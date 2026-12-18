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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xla extends FrameLayout implements c6c {
    public final zi7 H;
    public final hn I;
    public final hn J;
    public final hn K;
    public final jo L;
    public final w2a a;
    public final int b;
    public int c;
    public final int d;
    public final t3b e;
    public final t3b f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final f6c x;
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
    public xla(f6c f6cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = ztc.w0;
        zi7 zi7Var = new zi7(this, (byte) 27);
        this.H = zi7Var;
        i83 i83Var = i83.h;
        this.I = new hn(350L, this, i83Var);
        this.J = new hn(350L, this, i83Var);
        this.K = new hn(350L, this, i83Var);
        jo joVar = new jo(false, true, false);
        this.L = joVar;
        joVar.n(0.3f, 320L, i83Var);
        joVar.w(cm.M(12.0f));
        joVar.x(Typeface.DEFAULT_BOLD);
        joVar.b = 17;
        joVar.setCallback(this);
        this.x = f6cVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = on6.a0;
        addView(imageView, zdf.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        this.f = t3bVar;
        t3bVar.setTextSize(16);
        t3bVar.setGravity(on6.a0 ? 5 : 3);
        t3bVar.setTypeface(cm.o());
        boolean z4 = on6.a0;
        addView(t3bVar, zdf.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        t3b t3bVar2 = new t3b(context);
        this.e = t3bVar2;
        t3bVar2.setTextSize(14);
        m7c.W(t3bVar2, j6c.u6, f6cVar);
        t3bVar2.setGravity(on6.a0 ? 5 : 3);
        boolean z5 = on6.a0;
        addView(t3bVar2, zdf.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        t3bVar.setTag(Integer.valueOf(z ? z2 ? j6c.k7 : j6c.aj : j6c.Xi));
        m7c.W(t3bVar, z ? z2 ? j6c.k7 : j6c.aj : j6c.Xi, f6cVar);
        if (!z) {
            i = j6c.Vi;
            i2 = j6c.Wi;
        } else {
            if (z2) {
                i3 = j6c.fk;
                imageView.setTag(Integer.valueOf(i3));
                w2a f0 = j6c.f0(cm.M(46.0f), j6c.u0(!z ? z2 ? j6c.fk : j6c.Yi : j6c.Vi, f6cVar), j6c.u0(!z ? z2 ? j6c.fk : j6c.Yi : j6c.Vi, f6cVar));
                this.a = f0;
                this.c = 0;
                this.b = !z ? z2 ? j6c.fk : j6c.Yi : j6c.Vi;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    m7c.x(this, mutate, j6c.Wi, f6cVar, PorterDuff.Mode.MULTIPLY);
                    pq2 pq2Var = new pq2(f0, mutate);
                    int M = cm.M(46.0f);
                    int M2 = cm.M(46.0f);
                    pq2Var.h = M;
                    pq2Var.n = M2;
                    int M3 = cm.M(24.0f);
                    int M4 = cm.M(24.0f);
                    pq2Var.e = M3;
                    pq2Var.f = M4;
                    imageView.setBackgroundDrawable(pq2Var);
                } else {
                    this.r = new RectF();
                    yva yvaVar = new yva(getContext(), z2 ? 5 : 4);
                    m7c.x(this, yvaVar, j6c.Zi, f6cVar, PorterDuff.Mode.MULTIPLY);
                    pq2 pq2Var2 = new pq2(f0, yvaVar);
                    int M5 = cm.M(46.0f);
                    int M6 = cm.M(46.0f);
                    pq2Var2.h = M5;
                    pq2Var2.n = M6;
                    imageView.setBackgroundDrawable(pq2Var2);
                    if (!z2) {
                        cm.r(zi7Var);
                        cm.g3(zi7Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = j6c.Yi;
            i2 = j6c.Zi;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        w2a f02 = j6c.f0(cm.M(46.0f), j6c.u0(!z ? z2 ? j6c.fk : j6c.Yi : j6c.Vi, f6cVar), j6c.u0(!z ? z2 ? j6c.fk : j6c.Yi : j6c.Vi, f6cVar));
        this.a = f02;
        this.c = 0;
        this.b = !z ? z2 ? j6c.fk : j6c.Yi : j6c.Vi;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        ip6 h = jp6.f(this.d).h(this.n);
        if (h == null) {
            b(on6.M0(2131745216, null), on6.M0(2131745211, null));
            return;
        }
        if (!this.w) {
            b(on6.M0(2131744992, null), on6.M0(2131744991, null));
            return;
        }
        String M0 = on6.M0(2131744362, null);
        int i = h.h.k.edit_date;
        b(M0, on6.D(i != 0 ? i : r0.date));
    }

    @Override // c6c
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
            zi7 zi7Var = this.H;
            cm.r(zi7Var);
            cm.g3(zi7Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cm.r(this.H);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        int i;
        Paint T0;
        boolean z = this.y;
        f6c f6cVar = this.x;
        if (!z || (T0 = j6c.T0(f6cVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(on6.a0 ? 0.0f : cm.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(73.0f) : 0), getMeasuredHeight(), T0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        ip6 h = jp6.f(i2).h(this.n);
        hn hnVar = this.I;
        float f = hnVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        hn hnVar2 = this.J;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            hnVar2.getClass();
            e = hnVar2.e(false, 0.0f);
        } else {
            f = Math.abs(i - currentTime) / h.d;
            e = hnVar2.d(true);
        }
        float f2 = e;
        float f3 = f;
        if (f2 <= 0.0f) {
            return;
        }
        boolean z2 = on6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(cm.M(13.0f), (getMeasuredHeight() / 2.0f) - cm.M(15.0f), cm.M(43.0f), (getMeasuredHeight() / 2.0f) + cm.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - cm.M(43.0f), (getMeasuredHeight() / 2.0f) - cm.M(15.0f), getMeasuredWidth() - cm.M(13.0f), (getMeasuredHeight() / 2.0f) + cm.M(15.0f));
        }
        canvas2.save();
        float U1 = cm.U1(0.6f, 1.0f, f2);
        canvas2.scale(U1, U1, rectF.centerX(), rectF.centerY());
        int u0 = j6c.u0(j6c.bj, f6cVar);
        j6c.f2.setColor(u0);
        int alpha = j6c.f2.getAlpha();
        float f4 = alpha;
        j6c.f2.setAlpha((int) (0.2f * f4 * f2));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, j6c.f2);
        j6c.f2.setAlpha((int) (f4 * f2));
        canvas.drawArc(this.r, -90.0f, hnVar.e(false, f3) * (-360.0f), false, j6c.f2);
        j6c.f2.setAlpha(alpha);
        jo joVar = this.L;
        if (h != null) {
            joVar.t(on6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = joVar.i.length();
        float e2 = this.K.e(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
        joVar.u(u0);
        joVar.C = (int) (f2 * 255.0f);
        joVar.setBounds((int) rectF.left, (int) (rectF.centerY() - cm.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + cm.M(12.0f)));
        joVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (jp6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // c6c
    public final void updateColors() {
        int u0;
        w2a w2aVar = this.a;
        if (w2aVar != null) {
            try {
                int i = this.b;
                if (i < 0 || (u0 = j6c.u0(i, this.x)) == this.c) {
                    return;
                }
                this.c = u0;
                j6c.F1(w2aVar, u0, false);
                j6c.F1(w2aVar, u0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.L || super.verifyDrawable(drawable);
    }
}
