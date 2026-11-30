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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class z67 extends FrameLayout {
    public final i04 E;
    public final ArrayList F;
    public final v67 G;
    public final ll0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final cv1 c;
    public final c67 d;
    public final x67 e;
    public final e67 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public z67(Context context, cv1 cv1Var, ll0 ll0Var, c67 c67Var, TLRPC.User user, TLRPC.Chat chat, int i, v67 v67Var, int i2, final boolean z) {
        super(context);
        this.E = new i04(this, (byte) 28);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = cv1Var;
        this.x = i;
        this.H = ll0Var;
        this.n = user;
        this.r = chat;
        this.d = c67Var;
        this.G = v67Var;
        this.f = new e67(this, context, v67Var);
        x67 x67Var = new x67(context, v67Var);
        this.e = x67Var;
        jl0 c = ll0Var.c(x67Var, null, false);
        c.q(awd.k(v67Var));
        c.S.e = true;
        c.r(gl.M(8.0f));
        c.s(gl.M(16.0f));
        x67Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && c67Var.a != null) {
                this.e.a(0, sc6.M0(2131748293, null));
            } else if (i4 != 1 || c67Var.b == null || z) {
                if (i4 == 2 && c67Var.c != null && !z) {
                    this.e.a(2, sc6.M0(2131748296, null));
                }
            } else {
                this.e.a(1, sc6.M0(2131748297, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new f67(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, que.e(-1, 66, 87));
        addView(this.f, que.d(-1, -1.0f, ep7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new ik3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() { // from class: d67
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    z67.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(ib2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(ib2.V).setListener(new dg4((byte) 13, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof t67) {
                    t67 t67Var = (t67) view;
                    if (t67Var.a == 0) {
                        t67Var.k();
                        break;
                    }
                }
                i2++;
            }
            ms1 ms1Var = (ms1) this;
            cv1 cv1Var = ms1Var.I;
            ru1 ru1Var = null;
            cv1Var.db = null;
            cv1Var.o5();
            c67 c67Var = cv1Var.x5;
            if (c67Var != null) {
                ru1 ru1Var2 = cv1Var.D5;
                if (ru1Var2 == null) {
                    ru1Var2 = c67Var.d;
                    cv1Var.D5 = ru1Var2;
                }
                ru1 ru1Var3 = c67Var.d;
                if (ru1Var3 == null) {
                    cv1Var.D5 = null;
                } else {
                    ru1Var = ru1Var2;
                }
                if (ru1Var != null && ru1Var.m && ru1Var3 != null && ru1Var3.m) {
                    boolean z2 = true;
                    if (!ru1Var3.g) {
                        if (!ru1Var3.h) {
                            z2 = true ^ TextUtils.isEmpty(ru1Var3.i);
                        }
                        if (z2) {
                            ru1 ru1Var4 = cv1Var.x5.d;
                            cv1Var.D5 = ru1Var4;
                            ru1Var4.f = false;
                            if (cv1Var.ec == 2) {
                                cv1Var.dc(cv1Var.F5, ru1Var4);
                            }
                        }
                    }
                }
                ru1 ru1Var5 = cv1Var.D5;
                if (ru1Var5 != null) {
                    ru1Var5.f = false;
                    c67 c67Var2 = cv1Var.x5;
                    ru1Var5.b = c67Var2.e;
                    ru1Var5.c = c67Var2.f;
                    ru1Var5.f();
                    if (cv1Var.ec == 2) {
                        cv1Var.dc(cv1Var.F5, cv1Var.D5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    a67 a67Var = cv1Var.x5.b;
                    if (a67Var != null) {
                        a67Var.b(arrayList);
                    }
                    cv1Var.C6();
                }
            }
            if (cv1Var.Qb && z) {
                gl.e3(new ls1(ms1Var, b), 50L);
                cv1Var.Qb = false;
            }
            Activity parentActivity = cv1Var.getParentActivity();
            i = ((e) cv1Var).classGuid;
            gl.W2(parentActivity, i);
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
                t67 t67Var = (t67) view;
                if (t67Var.a == 1) {
                    t67Var.i();
                }
            }
            i++;
        }
    }
}
