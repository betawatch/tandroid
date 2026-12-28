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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class wb7 extends FrameLayout {
    public final bv6 H;
    public final ArrayList I;
    public final sb7 J;
    public final kn0 K;
    public cic a;
    public final boolean b;
    public final yv1 c;
    public final bb7 d;
    public final ub7 e;
    public final ms1 f;
    public ValueAnimator h;
    public final qzc n;
    public final tub r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public wb7(Context context, yv1 yv1Var, kn0 kn0Var, bb7 bb7Var, qzc qzcVar, tub tubVar, int i, sb7 sb7Var, int i2, final boolean z) {
        super(context);
        byte b = 3;
        this.H = new bv6(this, b);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = yv1Var;
        this.x = i;
        this.K = kn0Var;
        this.n = qzcVar;
        this.r = tubVar;
        this.d = bb7Var;
        this.J = sb7Var;
        this.f = new ms1(this, context, sb7Var, b);
        ub7 ub7Var = new ub7(context, sb7Var);
        this.e = ub7Var;
        in0 c = kn0Var.c(ub7Var, null, false);
        c.q(ksg.k(sb7Var));
        c.V.e = true;
        c.r(nm.M(8.0f));
        c.s(nm.M(16.0f));
        ub7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && bb7Var.a != null) {
                this.e.a(0, ki6.M0(2131748186, null));
            } else if (i4 != 1 || bb7Var.b == null || z) {
                if (i4 == 2 && bb7Var.c != null && !z) {
                    this.e.a(2, ki6.M0(2131748189, null));
                }
            } else {
                this.e.a(1, ki6.M0(2131748190, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new ap0(b, context, this));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, nqh.e(-1, 66, 87));
        addView(this.f, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new en3(this, (byte) 29));
        setOnTouchListener(new View.OnTouchListener() { // from class: cb7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    wb7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(qc2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(qc2.V).setListener(new vl4(this, z, (byte) 12));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof qb7) {
                    qb7 qb7Var = (qb7) view;
                    if (qb7Var.a == 0) {
                        qb7Var.k();
                        break;
                    }
                }
                i2++;
            }
            mt1 mt1Var = (mt1) this;
            yv1 yv1Var = mt1Var.L;
            pv1 pv1Var = null;
            yv1Var.ob = null;
            yv1Var.w5();
            bb7 bb7Var = yv1Var.C5;
            byte b = 1;
            if (bb7Var != null) {
                pv1 pv1Var2 = yv1Var.I5;
                if (pv1Var2 == null) {
                    pv1Var2 = bb7Var.d;
                    yv1Var.I5 = pv1Var2;
                }
                pv1 pv1Var3 = bb7Var.d;
                if (pv1Var3 == null) {
                    yv1Var.I5 = null;
                } else {
                    pv1Var = pv1Var2;
                }
                if (pv1Var != null && pv1Var.m && pv1Var3 != null && pv1Var3.m) {
                    if (!pv1Var3.g) {
                        if (!pv1Var3.h) {
                            z2 = !TextUtils.isEmpty(pv1Var3.i);
                        }
                    }
                    if (z2) {
                        pv1 pv1Var4 = yv1Var.C5.d;
                        yv1Var.I5 = pv1Var4;
                        pv1Var4.f = false;
                        if (yv1Var.wc == 2) {
                            yv1Var.tc(yv1Var.K5, pv1Var4);
                        }
                    }
                }
                pv1 pv1Var5 = yv1Var.I5;
                if (pv1Var5 != null) {
                    pv1Var5.f = false;
                    bb7 bb7Var2 = yv1Var.C5;
                    pv1Var5.b = bb7Var2.e;
                    pv1Var5.c = bb7Var2.f;
                    pv1Var5.f();
                    if (yv1Var.wc == 2) {
                        yv1Var.tc(yv1Var.K5, yv1Var.I5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    za7 za7Var = yv1Var.C5.b;
                    if (za7Var != null) {
                        za7Var.b(arrayList);
                    }
                    yv1Var.L6();
                }
            }
            if (yv1Var.ic && z) {
                nm.i3(new lt1(mt1Var, b), 50L);
                yv1Var.ic = false;
            }
            Activity parentActivity = yv1Var.getParentActivity();
            i = ((e) yv1Var).classGuid;
            nm.a3(parentActivity, i);
        }
    }

    public abstract void b();

    public abstract void c(boolean z);

    public void setSendAsPeer(cic cicVar) {
        this.a = cicVar;
        int i = 0;
        while (true) {
            View[] viewArr = this.f.e;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                qb7 qb7Var = (qb7) view;
                if (qb7Var.a == 1) {
                    qb7Var.i();
                }
            }
            i++;
        }
    }
}
