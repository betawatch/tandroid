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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class w97 extends FrameLayout {
    public final a97 E;
    public final ArrayList F;
    public final s97 G;
    public final jm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final cw1 c;
    public final y87 d;
    public final u97 e;
    public final b97 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public w97(Context context, cw1 cw1Var, jm0 jm0Var, y87 y87Var, TLRPC.User user, TLRPC.Chat chat, int i, s97 s97Var, int i2, final boolean z) {
        super(context);
        this.E = new a97(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = cw1Var;
        this.x = i;
        this.H = jm0Var;
        this.n = user;
        this.r = chat;
        this.d = y87Var;
        this.G = s97Var;
        this.f = new b97(this, context, s97Var);
        u97 u97Var = new u97(context, s97Var);
        this.e = u97Var;
        hm0 c = jm0Var.c(u97Var, null, false);
        c.q(h0e.k(s97Var));
        c.S.e = true;
        c.r(pl.M(8.0f));
        c.s(pl.M(16.0f));
        u97Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && y87Var.a != null) {
                this.e.a(0, qf6.M0(2131748290, null));
            } else if (i4 != 1 || y87Var.b == null || z) {
                if (i4 == 2 && y87Var.c != null && !z) {
                    this.e.a(2, qf6.M0(2131748293, null));
                }
            } else {
                this.e.a(1, qf6.M0(2131748294, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new c97(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, sye.e(-1, 66, 87));
        addView(this.f, sye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new xl3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() { // from class: z87
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    w97.this.a(true);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(qc2.V).setListener(new ai4((byte) 13, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof q97) {
                    q97 q97Var = (q97) view;
                    if (q97Var.a == 0) {
                        q97Var.k();
                        break;
                    }
                }
                i2++;
            }
            mt1 mt1Var = (mt1) this;
            cw1 cw1Var = mt1Var.I;
            rv1 rv1Var = null;
            cw1Var.eb = null;
            cw1Var.p5();
            y87 y87Var = cw1Var.x5;
            if (y87Var != null) {
                rv1 rv1Var2 = cw1Var.D5;
                if (rv1Var2 == null) {
                    rv1Var2 = y87Var.d;
                    cw1Var.D5 = rv1Var2;
                }
                rv1 rv1Var3 = y87Var.d;
                if (rv1Var3 == null) {
                    cw1Var.D5 = null;
                } else {
                    rv1Var = rv1Var2;
                }
                if (rv1Var != null && rv1Var.m && rv1Var3 != null && rv1Var3.m) {
                    boolean z2 = true;
                    if (!rv1Var3.g) {
                        if (!rv1Var3.h) {
                            z2 = true ^ TextUtils.isEmpty(rv1Var3.i);
                        }
                        if (z2) {
                            rv1 rv1Var4 = cw1Var.x5.d;
                            cw1Var.D5 = rv1Var4;
                            rv1Var4.f = false;
                            if (cw1Var.hc == 2) {
                                cw1Var.dc(cw1Var.F5, rv1Var4);
                            }
                        }
                    }
                }
                rv1 rv1Var5 = cw1Var.D5;
                if (rv1Var5 != null) {
                    rv1Var5.f = false;
                    y87 y87Var2 = cw1Var.x5;
                    rv1Var5.b = y87Var2.e;
                    rv1Var5.c = y87Var2.f;
                    rv1Var5.f();
                    if (cw1Var.hc == 2) {
                        cw1Var.dc(cw1Var.F5, cw1Var.D5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    w87 w87Var = cw1Var.x5.b;
                    if (w87Var != null) {
                        w87Var.b(arrayList);
                    }
                    cw1Var.D6();
                }
            }
            if (cw1Var.Tb && z) {
                pl.f3(new lt1(mt1Var, b), 50L);
                cw1Var.Tb = false;
            }
            Activity parentActivity = cw1Var.getParentActivity();
            i = ((e) cw1Var).classGuid;
            pl.X2(parentActivity, i);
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
                q97 q97Var = (q97) view;
                if (q97Var.a == 1) {
                    q97Var.i();
                }
            }
            i++;
        }
    }
}
