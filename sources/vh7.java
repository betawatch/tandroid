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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class vh7 extends FrameLayout {
    public final rz3 H;
    public final ArrayList I;
    public final rh7 J;
    public final jn0 K;
    public TLRPC.Peer a;
    public final boolean b;
    public final zw1 c;
    public final yg7 d;
    public final th7 e;
    public final ah7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public vh7(Context context, zw1 zw1Var, jn0 jn0Var, yg7 yg7Var, TLRPC.User user, TLRPC.Chat chat, int i, rh7 rh7Var, int i2, final boolean z) {
        super(context);
        this.H = new rz3(this, (byte) 29);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = zw1Var;
        this.x = i;
        this.K = jn0Var;
        this.n = user;
        this.r = chat;
        this.d = yg7Var;
        this.J = rh7Var;
        this.f = new ah7(this, context, rh7Var);
        th7 th7Var = new th7(context, rh7Var);
        this.e = th7Var;
        hn0 c = jn0Var.c(th7Var, null, false);
        c.q(pfe.k(rh7Var));
        c.W.e = true;
        c.r(cm.M(8.0f));
        c.s(cm.M(16.0f));
        th7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && yg7Var.a != null) {
                this.e.a(0, on6.M0(2131748229, null));
            } else if (i4 != 1 || yg7Var.b == null || z) {
                if (i4 == 2 && yg7Var.c != null && !z) {
                    this.e.a(2, on6.M0(2131748232, null));
                }
            } else {
                this.e.a(1, on6.M0(2131748233, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new bh7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, zdf.e(-1, 66, 87));
        addView(this.f, zdf.d(-1, -1.0f, v18.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new gp3(this, (byte) 28));
        setOnTouchListener(new View.OnTouchListener() { // from class: zg7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    vh7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(fe2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(fe2.V).setListener(new ro4((byte) 12, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof ph7) {
                    ph7 ph7Var = (ph7) view;
                    if (ph7Var.a == 0) {
                        ph7Var.k();
                        break;
                    }
                }
                i2++;
            }
            ju1 ju1Var = (ju1) this;
            zw1 zw1Var = ju1Var.L;
            ow1 ow1Var = null;
            zw1Var.lb = null;
            zw1Var.v5();
            yg7 yg7Var = zw1Var.A5;
            if (yg7Var != null) {
                ow1 ow1Var2 = zw1Var.G5;
                if (ow1Var2 == null) {
                    ow1Var2 = yg7Var.d;
                    zw1Var.G5 = ow1Var2;
                }
                ow1 ow1Var3 = yg7Var.d;
                if (ow1Var3 == null) {
                    zw1Var.G5 = null;
                } else {
                    ow1Var = ow1Var2;
                }
                if (ow1Var != null && ow1Var.m && ow1Var3 != null && ow1Var3.m) {
                    boolean z2 = true;
                    if (!ow1Var3.g) {
                        if (!ow1Var3.h) {
                            z2 = true ^ TextUtils.isEmpty(ow1Var3.i);
                        }
                        if (z2) {
                            ow1 ow1Var4 = zw1Var.A5.d;
                            zw1Var.G5 = ow1Var4;
                            ow1Var4.f = false;
                            if (zw1Var.tc == 2) {
                                zw1Var.kc(zw1Var.I5, ow1Var4);
                            }
                        }
                    }
                }
                ow1 ow1Var5 = zw1Var.G5;
                if (ow1Var5 != null) {
                    ow1Var5.f = false;
                    yg7 yg7Var2 = zw1Var.A5;
                    ow1Var5.b = yg7Var2.e;
                    ow1Var5.c = yg7Var2.f;
                    ow1Var5.f();
                    if (zw1Var.tc == 2) {
                        zw1Var.kc(zw1Var.I5, zw1Var.G5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    wg7 wg7Var = zw1Var.A5.b;
                    if (wg7Var != null) {
                        wg7Var.b(arrayList);
                    }
                    zw1Var.J6();
                }
            }
            if (zw1Var.fc && z) {
                cm.g3(new iu1(ju1Var, b), 50L);
                zw1Var.fc = false;
            }
            Activity parentActivity = zw1Var.getParentActivity();
            i = ((e) zw1Var).classGuid;
            cm.Y2(parentActivity, i);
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
                ph7 ph7Var = (ph7) view;
                if (ph7Var.a == 1) {
                    ph7Var.i();
                }
            }
            i++;
        }
    }
}
