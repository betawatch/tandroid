// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class y87 extends FrameLayout {
    public final js6 H;
    public final ArrayList I;
    public final u87 J;
    public final en0 K;
    public bnc a;
    public final boolean b;
    public final wu1 c;
    public final d87 d;
    public final w87 e;
    public final tr1 f;
    public ValueAnimator h;
    public final s8d n;
    public final iqb r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public y87(Context context, wu1 wu1Var, en0 en0Var, d87 d87Var, s8d s8dVar, iqb iqbVar, int i, u87 u87Var, int i2, final boolean z) {
        super(context);
        byte b = 3;
        this.H = new js6(this, b);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = wu1Var;
        this.x = i;
        this.K = en0Var;
        this.n = s8dVar;
        this.r = iqbVar;
        this.d = d87Var;
        this.J = u87Var;
        this.f = new tr1(this, context, u87Var, b);
        w87 w87Var = new w87(context, u87Var);
        this.e = w87Var;
        cn0 c = en0Var.c(w87Var, null, false);
        c.q(u3h.k(u87Var));
        c.V.e = true;
        c.r(pm.M(8.0f));
        c.s(pm.M(16.0f));
        w87Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && d87Var.a != null) {
                this.e.a(0, rf6.M0(2131748153, null));
            } else if (i4 != 1 || d87Var.b == null || z) {
                if (i4 == 2 && d87Var.c != null && !z) {
                    this.e.a(2, rf6.M0(2131748156, null));
                }
            } else {
                this.e.a(1, rf6.M0(2131748157, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new to0(b, context, this));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, g2i.e(-1, 66, 87));
        addView(this.f, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new ol3(this, (byte) 29));
        setOnTouchListener(new View.OnTouchListener() { // from class: e87
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    y87.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(jb2.V).scaleY(1.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        if (r3.k != null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0087, code lost:
    
        if (r3.l != null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        int i;
        boolean z2;
        if (this.s) {
            this.s = false;
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(jb2.V).setListener(new ij4(this, z, (byte) 12));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof s87) {
                    s87 s87Var = (s87) view;
                    if (s87Var.a == 0) {
                        s87Var.k();
                        break;
                    }
                }
                i2++;
            }
            qs1 qs1Var = (qs1) this;
            wu1 wu1Var = qs1Var.L;
            nu1 nu1Var = null;
            wu1Var.ob = null;
            wu1Var.w5();
            d87 d87Var = wu1Var.C5;
            byte b = 1;
            if (d87Var != null) {
                nu1 nu1Var2 = wu1Var.I5;
                if (nu1Var2 == null) {
                    nu1Var2 = d87Var.d;
                    wu1Var.I5 = nu1Var2;
                }
                nu1 nu1Var3 = d87Var.d;
                if (nu1Var3 == null) {
                    wu1Var.I5 = null;
                } else {
                    nu1Var = nu1Var2;
                }
                if (nu1Var != null && nu1Var.m && nu1Var3 != null && nu1Var3.m) {
                    if (!nu1Var3.g) {
                        if (!nu1Var3.h) {
                            z2 = !TextUtils.isEmpty(nu1Var3.i);
                        }
                    }
                    if (z2) {
                        nu1 nu1Var4 = wu1Var.C5.d;
                        wu1Var.I5 = nu1Var4;
                        nu1Var4.f = false;
                        if (wu1Var.wc == 2) {
                            wu1Var.vc(wu1Var.K5, nu1Var4);
                        }
                    }
                }
                nu1 nu1Var5 = wu1Var.I5;
                if (nu1Var5 != null) {
                    nu1Var5.f = false;
                    d87 d87Var2 = wu1Var.C5;
                    nu1Var5.b = d87Var2.e;
                    nu1Var5.c = d87Var2.f;
                    nu1Var5.f();
                    if (wu1Var.wc == 2) {
                        wu1Var.vc(wu1Var.K5, wu1Var.I5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    b87 b87Var = wu1Var.C5.b;
                    if (b87Var != null) {
                        b87Var.b(arrayList);
                    }
                    wu1Var.L6();
                }
            }
            if (wu1Var.ic && z) {
                pm.i3(new ps1(qs1Var, b), 50L);
                wu1Var.ic = false;
            }
            Activity parentActivity = wu1Var.getParentActivity();
            i = ((e) wu1Var).classGuid;
            pm.a3(parentActivity, i);
        }
    }

    public abstract void b();

    public abstract void c(boolean z);

    public void setSendAsPeer(bnc bncVar) {
        this.a = bncVar;
        int i = 0;
        while (true) {
            View[] viewArr = this.f.e;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                s87 s87Var = (s87) view;
                if (s87Var.a == 1) {
                    s87Var.i();
                }
            }
            i++;
        }
    }
}
