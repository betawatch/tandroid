// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class zx9 extends ImageView implements hrd {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final krd h;
    public boolean n;
    public boolean r;
    public boolean s;

    public zx9(int i, krd krdVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = ord.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = krdVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        m6h.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.xi));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.c6));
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
        cy9 cy9Var = new cy9(getContext(), this.b);
        cy9Var.d = this.f;
        cy9Var.a(this.d);
        setImageDrawable(cy9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (!this.c) {
            an.Q3(this, i);
            return;
        }
        cy9 cy9Var = new cy9(getContext(), i);
        cy9Var.d = this.f;
        cy9Var.a(this.d);
        an.R3(this, cy9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        animate.alpha(z ? 1.0f : 0.5f).setDuration(320L).setInterpolator(d93.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof cy9) {
            ((cy9) getDrawable()).a(z);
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

    @Override // hrd
    public final void updateColors() {
        boolean z = this.r;
        krd krdVar = this.h;
        if (!z) {
            setBackground(ord.X(ord.u0(this.f, krdVar), ord.u0(ord.c6, krdVar), an.M(this.e), an.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(ord.u0(ord.A6, krdVar), PorterDuff.Mode.SRC_IN));
        } else {
            int v0 = ord.v0(null, this.s ? ord.xi : ord.A6, false);
            setBackground(ord.X(ord.s(ord.u0(this.f, krdVar), ord.q1(0.1f, v0)), ord.q1(0.1f, v0), an.M(this.e), an.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
    }
}
