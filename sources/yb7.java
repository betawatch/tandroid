// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class yb7 extends FrameLayout {
    public final bx3 E;
    public final ArrayList F;
    public final ub7 G;
    public final tm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final gw1 c;
    public final bb7 d;
    public final wb7 e;
    public final db7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public yb7(Context context, gw1 gw1Var, tm0 tm0Var, bb7 bb7Var, TLRPC.User user, TLRPC.Chat chat, int i, ub7 ub7Var, int i2, final boolean z) {
        super(context);
        this.E = new bx3(this, (byte) 29);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = gw1Var;
        this.x = i;
        this.H = tm0Var;
        this.n = user;
        this.r = chat;
        this.d = bb7Var;
        this.G = ub7Var;
        this.f = new db7(this, context, ub7Var);
        wb7 wb7Var = new wb7(context, ub7Var);
        this.e = wb7Var;
        rm0 c = tm0Var.c(wb7Var, null, false);
        c.q(g4e.k(ub7Var));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        wb7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && bb7Var.a != null) {
                this.e.a(0, fi6.M0(2131748265, null));
            } else if (i4 != 1 || bb7Var.b == null || z) {
                if (i4 == 2 && bb7Var.c != null && !z) {
                    this.e.a(2, fi6.M0(2131748268, null));
                }
            } else {
                this.e.a(1, fi6.M0(2131748269, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new eb7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, x2f.e(-1, 66, 87));
        addView(this.f, x2f.d(-1, -1.0f, ov7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new sm3(this, (byte) 28));
        setOnTouchListener(new View.OnTouchListener() { // from class: cb7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    yb7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(cd2.V).scaleY(1.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        if (r3.k != null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0087, code lost:
    
        if (r3.l == null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        int i;
        if (this.s) {
            byte b = 0;
            this.s = false;
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(cd2.V).setListener(new dj4((byte) 13, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof sb7) {
                    sb7 sb7Var = (sb7) view;
                    if (sb7Var.a == 0) {
                        sb7Var.k();
                        break;
                    }
                }
                i2++;
            }
            rt1 rt1Var = (rt1) this;
            gw1 gw1Var = rt1Var.I;
            vv1 vv1Var = null;
            gw1Var.hb = null;
            gw1Var.o5();
            bb7 bb7Var = gw1Var.x5;
            if (bb7Var != null) {
                vv1 vv1Var2 = gw1Var.D5;
                if (vv1Var2 == null) {
                    vv1Var2 = bb7Var.d;
                    gw1Var.D5 = vv1Var2;
                }
                vv1 vv1Var3 = bb7Var.d;
                if (vv1Var3 == null) {
                    gw1Var.D5 = null;
                } else {
                    vv1Var = vv1Var2;
                }
                if (vv1Var != null && vv1Var.m && vv1Var3 != null && vv1Var3.m) {
                    boolean z2 = true;
                    if (!vv1Var3.g) {
                        if (!vv1Var3.h) {
                            z2 = true ^ TextUtils.isEmpty(vv1Var3.i);
                        }
                        if (z2) {
                            vv1 vv1Var4 = gw1Var.x5.d;
                            gw1Var.D5 = vv1Var4;
                            vv1Var4.f = false;
                            if (gw1Var.pc == 2) {
                                gw1Var.dc(gw1Var.F5, vv1Var4);
                            }
                        }
                    }
                }
                vv1 vv1Var5 = gw1Var.D5;
                if (vv1Var5 != null) {
                    vv1Var5.f = false;
                    bb7 bb7Var2 = gw1Var.x5;
                    vv1Var5.b = bb7Var2.e;
                    vv1Var5.c = bb7Var2.f;
                    vv1Var5.f();
                    if (gw1Var.pc == 2) {
                        gw1Var.dc(gw1Var.F5, gw1Var.D5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    za7 za7Var = gw1Var.x5.b;
                    if (za7Var != null) {
                        za7Var.b(arrayList);
                    }
                    gw1Var.C6();
                }
            }
            if (gw1Var.bc && z) {
                bm.g3(new qt1(rt1Var, b), 50L);
                gw1Var.bc = false;
            }
            Activity parentActivity = gw1Var.getParentActivity();
            i = ((e) gw1Var).classGuid;
            bm.Y2(parentActivity, i);
        }
    }

    public abstract void b();

    public abstract void c(boolean z);

    public void setSendAsPeer(TLRPC.Peer peer) {
        this.a = peer;
        int i = 0;
        while (true) {
            View[] viewArr = this.f.e;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                sb7 sb7Var = (sb7) view;
                if (sb7Var.a == 1) {
                    sb7Var.i();
                }
            }
            i++;
        }
    }
}
