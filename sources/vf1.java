// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vf1 extends r99 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ yf1 n;

    public vf1(yf1 yf1Var, Context context) {
        this.n = yf1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        yf1 yf1Var = this.n;
        ArrayList arrayList = yf1Var.q0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (yf1Var.s0) {
            this.e = -1;
        } else {
            int i = this.d;
            this.d = i + 1;
            this.e = i;
        }
        int i2 = this.d;
        this.f = i2;
        int size = arrayList.size() + i2;
        this.d = size;
        this.h = size;
    }

    @Override // r99
    public final int b() {
        return this.d;
    }

    @Override // r99
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.q0;
        return ((y57) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // r99
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            return 4;
        }
        return ((y57) this.n.q0.get((r0.size() - (i - this.f)) - 1)).U;
    }

    @Override // r99
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // r99
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // r99
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // r99
    public final void l(int i, int i2) {
        D(false);
        try {
            super.l(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // r99
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // r99
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r13 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        ec2 ec2Var;
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        long j2;
        int i2;
        int i3;
        long j3;
        long j4;
        int i4;
        int i5;
        View view = na9Var.a;
        yf1 yf1Var = this.n;
        ArrayList arrayList = yf1Var.q0;
        if (i == this.e) {
            ((jb2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        y57 y57Var = (y57) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof ec2)) {
            if (view instanceof fl1) {
                fl1 fl1Var = (fl1) view;
                fl1Var.setMessageObject(y57Var);
                fl1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        ec2 ec2Var2 = (ec2) view;
        ec2Var2.f6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(y57Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == na9Var.f) {
            y57 y57Var2 = (y57) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = y57Var2.O3() == y57Var.O3() && y57Var2.Z0() == y57Var.Z0() && Math.abs(y57Var2.k.date - y57Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = y57Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) yf1Var).currentAccount;
                    j3 = y57.b2(i5, y57Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = y57Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) yf1Var).currentAccount;
                    ec2Var = ec2Var2;
                    j4 = y57.b2(i4, y57Var2.k, true, false);
                } else {
                    ec2Var = ec2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                ec2Var = ec2Var2;
            }
            if (d2 != na9Var.f) {
                y57 y57Var3 = (y57) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(y57Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && y57Var3.O3() == y57Var.O3() && y57Var3.Z0() == y57Var.Z0() && Math.abs(y57Var3.k.date - y57Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = y57Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) yf1Var).currentAccount;
                        z3 = true;
                        j = y57.b2(i3, y57Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = y57Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) yf1Var).currentAccount;
                        j2 = y57.b2(i2, y57Var3.k, z3, false);
                    } else {
                        j2 = tL_forumTopic4.id;
                    }
                    if (j != j2) {
                        z4 = false;
                    }
                }
                z2 = z4;
            } else {
                z2 = false;
            }
            ec2 ec2Var3 = ec2Var;
            ec2Var3.z3(y57Var, null, z, z2, false, false);
            ec2Var3.setHighlighted(false);
            ec2Var3.v3(yf1Var.x0);
        }
        ec2Var = ec2Var2;
        z = false;
        if (d2 != na9Var.f) {
        }
        ec2 ec2Var32 = ec2Var;
        ec2Var32.z3(y57Var, null, z, z2, false, false);
        ec2Var32.setHighlighted(false);
        ec2Var32.v3(yf1Var.x0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v2, types: [mc2] */
    /* JADX WARN: Type inference failed for: r5v4, types: [fl1] */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        kqb kqbVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup viewGroup3;
        yf1 yf1Var = this.n;
        ArrayList arrayList = yf1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) yf1Var).currentAccount;
                viewGroup3 = new ec2(context, i2);
            } else {
                ?? r5 = (View) arrayList.get(0);
                arrayList.remove(0);
                viewGroup3 = r5;
            }
            ec2 ec2Var = (ec2) viewGroup3;
            ec2Var.setDelegate(new qf1(this));
            ec2Var.setAllowAssistant(true);
            viewGroup2 = viewGroup3;
        } else if (i == 1) {
            ?? rf1Var = new rf1(context);
            rf1Var.setDelegate(new tf1(this));
            viewGroup2 = rf1Var;
        } else if (i == 2) {
            viewGroup2 = new kf2(context, null);
        } else if (i == 10) {
            kqbVar = ((e) yf1Var).resourceProvider;
            ?? mc2Var = new mc2(context, kqbVar);
            mc2Var.setDelegate(new wbd((Object) this, (byte) 17));
            viewGroup2 = mc2Var;
        } else {
            viewGroup2 = new jb2(context, null);
        }
        return uv6.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        View view = na9Var.a;
        if ((view instanceof ec2) || (view instanceof fl1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new uf1(this, view, na9Var));
        }
        if (view instanceof ec2) {
            ec2 ec2Var = (ec2) view;
            ec2Var.getMessageObject();
            ec2Var.setBackgroundDrawable(null);
            ec2Var.n3(true, false);
            ec2Var.setHighlighted(false);
        }
    }
}
