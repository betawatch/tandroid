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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class v97 extends FrameLayout {
    public final z87 E;
    public final ArrayList F;
    public final r97 G;
    public final im0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final bw1 c;
    public final x87 d;
    public final t97 e;
    public final a97 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public v97(Context context, bw1 bw1Var, im0 im0Var, x87 x87Var, TLRPC.User user, TLRPC.Chat chat, int i, r97 r97Var, int i2, final boolean z) {
        super(context);
        this.E = new z87(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = bw1Var;
        this.x = i;
        this.H = im0Var;
        this.n = user;
        this.r = chat;
        this.d = x87Var;
        this.G = r97Var;
        this.f = new a97(this, context, r97Var);
        t97 t97Var = new t97(context, r97Var);
        this.e = t97Var;
        gm0 c = im0Var.c(t97Var, null, false);
        c.q(i0e.k(r97Var));
        c.S.e = true;
        c.r(ol.M(8.0f));
        c.s(ol.M(16.0f));
        t97Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && x87Var.a != null) {
                this.e.a(0, pf6.M0(2131748290, null));
            } else if (i4 != 1 || x87Var.b == null || z) {
                if (i4 == 2 && x87Var.c != null && !z) {
                    this.e.a(2, pf6.M0(2131748293, null));
                }
            } else {
                this.e.a(1, pf6.M0(2131748294, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new b97(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, tye.e(-1, 66, 87));
        addView(this.f, tye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new wl3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() { // from class: y87
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    v97.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(pc2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(pc2.V).setListener(new ai4((byte) 13, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof p97) {
                    p97 p97Var = (p97) view;
                    if (p97Var.a == 0) {
                        p97Var.k();
                        break;
                    }
                }
                i2++;
            }
            lt1 lt1Var = (lt1) this;
            bw1 bw1Var = lt1Var.I;
            qv1 qv1Var = null;
            bw1Var.eb = null;
            bw1Var.p5();
            x87 x87Var = bw1Var.x5;
            if (x87Var != null) {
                qv1 qv1Var2 = bw1Var.D5;
                if (qv1Var2 == null) {
                    qv1Var2 = x87Var.d;
                    bw1Var.D5 = qv1Var2;
                }
                qv1 qv1Var3 = x87Var.d;
                if (qv1Var3 == null) {
                    bw1Var.D5 = null;
                } else {
                    qv1Var = qv1Var2;
                }
                if (qv1Var != null && qv1Var.m && qv1Var3 != null && qv1Var3.m) {
                    boolean z2 = true;
                    if (!qv1Var3.g) {
                        if (!qv1Var3.h) {
                            z2 = true ^ TextUtils.isEmpty(qv1Var3.i);
                        }
                        if (z2) {
                            qv1 qv1Var4 = bw1Var.x5.d;
                            bw1Var.D5 = qv1Var4;
                            qv1Var4.f = false;
                            if (bw1Var.hc == 2) {
                                bw1Var.ec(bw1Var.F5, qv1Var4);
                            }
                        }
                    }
                }
                qv1 qv1Var5 = bw1Var.D5;
                if (qv1Var5 != null) {
                    qv1Var5.f = false;
                    x87 x87Var2 = bw1Var.x5;
                    qv1Var5.b = x87Var2.e;
                    qv1Var5.c = x87Var2.f;
                    qv1Var5.f();
                    if (bw1Var.hc == 2) {
                        bw1Var.ec(bw1Var.F5, bw1Var.D5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    v87 v87Var = bw1Var.x5.b;
                    if (v87Var != null) {
                        v87Var.b(arrayList);
                    }
                    bw1Var.D6();
                }
            }
            if (bw1Var.Tb && z) {
                ol.e3(new kt1(lt1Var, b), 50L);
                bw1Var.Tb = false;
            }
            Activity parentActivity = bw1Var.getParentActivity();
            i = ((e) bw1Var).classGuid;
            ol.W2(parentActivity, i);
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
                p97 p97Var = (p97) view;
                if (p97Var.a == 1) {
                    p97Var.i();
                }
            }
            i++;
        }
    }
}
