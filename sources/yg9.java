// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class yg9 extends ImageView implements xue {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final ave h;
    public boolean n;
    public boolean r;
    public boolean s;

    public yg9(int i, ave aveVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = eve.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = aveVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        bai.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.xi));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.c6));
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
        ah9 ah9Var = new ah9(getContext(), this.b);
        ah9Var.d = this.f;
        ah9Var.a(this.d);
        setImageDrawable(ah9Var);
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
        ah9 ah9Var = new ah9(getContext(), i);
        ah9Var.d = this.f;
        ah9Var.a(this.d);
        pm.R3(this, ah9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        animate.alpha(z ? 1.0f : 0.5f).setDuration(320L).setInterpolator(q33.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof ah9) {
            ((ah9) getDrawable()).a(z);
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

    @Override // xue
    public final void updateColors() {
        boolean z = this.r;
        ave aveVar = this.h;
        if (!z) {
            setBackground(eve.X(eve.u0(this.f, aveVar), eve.u0(eve.c6, aveVar), pm.M(this.e), pm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(eve.u0(eve.A6, aveVar), PorterDuff.Mode.SRC_IN));
        } else {
            int v0 = eve.v0(null, this.s ? eve.xi : eve.A6, false);
            setBackground(eve.X(eve.s(eve.u0(this.f, aveVar), eve.q1(0.1f, v0)), eve.q1(0.1f, v0), pm.M(this.e), pm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
    }
}
