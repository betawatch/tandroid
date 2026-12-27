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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class xi7 extends FrameLayout {
    public final u04 H;
    public final ArrayList I;
    public final ti7 J;
    public final go0 K;
    public TLRPC.Peer a;
    public final boolean b;
    public final rx1 c;
    public final zh7 d;
    public final vi7 e;
    public final bi7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public xi7(Context context, rx1 rx1Var, go0 go0Var, zh7 zh7Var, TLRPC.User user, TLRPC.Chat chat, int i, ti7 ti7Var, int i2, final boolean z) {
        super(context);
        byte b = 29;
        this.H = new u04(this, b);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = rx1Var;
        this.x = i;
        this.K = go0Var;
        this.n = user;
        this.r = chat;
        this.d = zh7Var;
        this.J = ti7Var;
        this.f = new bi7(this, context, ti7Var);
        vi7 vi7Var = new vi7(context, ti7Var);
        this.e = vi7Var;
        eo0 c = go0Var.c(vi7Var, null, false);
        c.q(r1g.k(ti7Var));
        c.V.e = true;
        c.r(an.M(8.0f));
        c.s(an.M(16.0f));
        vi7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && zh7Var.a != null) {
                this.e.a(0, qo6.M0(2131748186, null));
            } else if (i4 != 1 || zh7Var.b == null || z) {
                if (i4 == 2 && zh7Var.c != null && !z) {
                    this.e.a(2, qo6.M0(2131748189, null));
                }
            } else {
                this.e.a(1, qo6.M0(2131748190, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new ci7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, tzg.e(-1, 66, 87));
        addView(this.f, tzg.d(-1, -1.0f, e38.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new eq3(this, b));
        setOnTouchListener(new View.OnTouchListener() { // from class: ai7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    xi7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(ye2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(ye2.V).setListener(new pp4((byte) 12, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof ri7) {
                    ri7 ri7Var = (ri7) view;
                    if (ri7Var.a == 0) {
                        ri7Var.k();
                        break;
                    }
                }
                i2++;
            }
            av1 av1Var = (av1) this;
            rx1 rx1Var = av1Var.L;
            gx1 gx1Var = null;
            rx1Var.ob = null;
            rx1Var.w5();
            zh7 zh7Var = rx1Var.C5;
            byte b = 1;
            if (zh7Var != null) {
                gx1 gx1Var2 = rx1Var.I5;
                if (gx1Var2 == null) {
                    gx1Var2 = zh7Var.d;
                    rx1Var.I5 = gx1Var2;
                }
                gx1 gx1Var3 = zh7Var.d;
                if (gx1Var3 == null) {
                    rx1Var.I5 = null;
                } else {
                    gx1Var = gx1Var2;
                }
                if (gx1Var != null && gx1Var.m && gx1Var3 != null && gx1Var3.m) {
                    if (!gx1Var3.g) {
                        if (!gx1Var3.h) {
                            z2 = !TextUtils.isEmpty(gx1Var3.i);
                        }
                    }
                    if (z2) {
                        gx1 gx1Var4 = rx1Var.C5.d;
                        rx1Var.I5 = gx1Var4;
                        gx1Var4.f = false;
                        if (rx1Var.wc == 2) {
                            rx1Var.tc(rx1Var.K5, gx1Var4);
                        }
                    }
                }
                gx1 gx1Var5 = rx1Var.I5;
                if (gx1Var5 != null) {
                    gx1Var5.f = false;
                    zh7 zh7Var2 = rx1Var.C5;
                    gx1Var5.b = zh7Var2.e;
                    gx1Var5.c = zh7Var2.f;
                    gx1Var5.f();
                    if (rx1Var.wc == 2) {
                        rx1Var.tc(rx1Var.K5, rx1Var.I5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    xh7 xh7Var = rx1Var.C5.b;
                    if (xh7Var != null) {
                        xh7Var.b(arrayList);
                    }
                    rx1Var.L6();
                }
            }
            if (rx1Var.ic && z) {
                an.i3(new zu1(av1Var, b), 50L);
                rx1Var.ic = false;
            }
            Activity parentActivity = rx1Var.getParentActivity();
            i = ((e) rx1Var).classGuid;
            an.a3(parentActivity, i);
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
                ri7 ri7Var = (ri7) view;
                if (ri7Var.a == 1) {
                    ri7Var.i();
                }
            }
            i++;
        }
    }
}
