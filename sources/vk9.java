// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class vk9 extends ImageView implements tue {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final wue h;
    public boolean n;
    public boolean r;
    public boolean s;

    public vk9(int i, wue wueVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = ave.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = wueVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        u8i.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.xi));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(this.f));
    }

    public final void b() {
        if (this.s) {
            this.s = false;
            updateColors();
        }
    }

    public final void c(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        updateColors();
    }

    public final void d() {
        this.c = true;
        xk9 xk9Var = new xk9(getContext(), this.b);
        xk9Var.d = this.f;
        xk9Var.a(this.d);
        setImageDrawable(xk9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (!this.c) {
            pm.Q3(this, i);
            return;
        }
        xk9 xk9Var = new xk9(getContext(), i);
        xk9Var.d = this.f;
        xk9Var.a(this.d);
        pm.R3(this, xk9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        animate.alpha(z ? 1.0f : 0.5f).setDuration(320L).setInterpolator(t43.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof xk9) {
            ((xk9) getDrawable()).a(z);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setSelected(boolean z) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        updateColors();
    }

    @Override // tue
    public final void updateColors() {
        boolean z = this.r;
        wue wueVar = this.h;
        if (!z) {
            setBackground(ave.X(ave.u0(this.f, wueVar), ave.u0(ave.c6, wueVar), pm.M(this.e), pm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(ave.u0(ave.A6, wueVar), PorterDuff.Mode.SRC_IN));
        } else {
            int v0 = ave.v0(null, this.s ? ave.xi : ave.A6, false);
            setBackground(ave.X(ave.s(ave.u0(this.f, wueVar), ave.q1(0.1f, v0)), ave.q1(0.1f, v0), pm.M(this.e), pm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
    }
}
