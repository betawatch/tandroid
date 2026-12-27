// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class xt0 extends xm9 {
    public final Context c;
    public aob e;
    public hv2 f;
    public boolean n;
    public final /* synthetic */ yt0 r;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public xt0(yt0 yt0Var, Context context) {
        this.r = yt0Var;
        this.c = context;
        M();
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    @Override // xm9
    public final String F(int i) {
        hh7 hh7Var;
        TL_stories.StoryItem storyItem;
        aob aobVar = this.e;
        if (aobVar == null || i < 0 || i >= aobVar.i.size() || (hh7Var = (hh7) this.e.i.get(i)) == null || (storyItem = hh7Var.l) == null) {
            return null;
        }
        return oo6.e0(storyItem.date, true);
    }

    @Override // xm9
    public final void G(pn9 pn9Var, float f, int[] iArr) {
        int measuredHeight = pn9Var.getChildAt(0).getMeasuredHeight();
        yt0 yt0Var = this.r;
        int i = measuredHeight + yt0Var.f.b;
        int i2 = yt0Var.b;
        int ceil = (int) (Math.ceil(b() / i2) * i);
        int measuredHeight2 = pn9Var.getMeasuredHeight() - pn9Var.getPaddingTop();
        if (i == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / i)) * i2;
            iArr[1] = ((int) f2) % i;
        }
    }

    public final boolean L(int i) {
        TLRPC.User b2;
        uxa uxaVar = this.r.J;
        return this.e != null && (b2 = wp7.w1(uxaVar.b).b2(Long.valueOf(uxaVar.d))) != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit;
    }

    public final void M() {
        if (this.e != null) {
            yt0 yt0Var = this.r;
            if ((!yt0Var.H || (yt0Var.y && b() > 1)) && b() > 0) {
                if (b() < 5) {
                    int max = Math.max(1, b());
                    yt0Var.b = max;
                    yt0Var.y = max == 1;
                } else if (yt0Var.y || yt0Var.b == 1) {
                    yt0Var.y = false;
                    yt0Var.b = Utilities.j(pwa.q1, 6, 2);
                }
                vh5 vh5Var = yt0Var.h;
                if (vh5Var != null) {
                    vh5Var.c();
                }
                yt0Var.d.x1(yt0Var.b);
                yt0Var.H = true;
            }
        }
    }

    @Override // un9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // un9
    public final int d(int i) {
        return 19;
    }

    @Override // un9
    public final int e() {
        return b();
    }

    @Override // un9
    public void f() {
        aob aobVar = this.e;
        boolean B = g09.B(aobVar);
        yt0 yt0Var = this.r;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = wp7.w1(this.e.c).S1().E(yt0Var.J.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    mob mobVar = (mob) E.get(i);
                    vqb vqbVar = mobVar.c;
                    if (vqbVar != null && !vqbVar.g && TextUtils.equals(vqbVar.K0, aobVar.E)) {
                        arrayList.add(mobVar);
                    }
                }
            }
        }
        super.f();
        M();
        int i2 = yt0.K;
        yt0Var.c();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        if (this.e != null) {
            View view = qo9Var.a;
            if (view instanceof w0b) {
                w0b w0bVar = (w0b) view;
                w0bVar.h0 = true;
                ArrayList arrayList = this.d;
                yt0 yt0Var = this.r;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        w0bVar.j0 = false;
                        w0bVar.k(yt0Var.b, null, false);
                        w0bVar.h0 = true;
                        return;
                    }
                    hh7 hh7Var = (hh7) this.e.i.get(size);
                    w0bVar.j0 = hh7Var != null && this.e.m(hh7Var.i1());
                    w0bVar.setReorder(true);
                    w0bVar.k(yt0Var.b, hh7Var, false);
                    uxa uxaVar = yt0Var.J;
                    if (!uxaVar.L.r1 || hh7Var == null) {
                        w0bVar.j(false, false);
                        return;
                    } else {
                        w0bVar.j(uxaVar.c(hh7Var), true);
                        return;
                    }
                }
                mob mobVar = (mob) arrayList.get(i);
                w0bVar.j0 = false;
                hh7 hh7Var2 = mobVar.O;
                if (hh7Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = mobVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = mobVar.f;
                    wt0 wt0Var = new wt0(this.e.c, tL_storyItem);
                    mobVar.O = wt0Var;
                    wt0Var.m = mobVar;
                    hh7Var2 = wt0Var;
                }
                w0bVar.k(yt0Var.b, hh7Var2, false);
                w0bVar.h0 = true;
                w0bVar.setReorder(false);
                w0bVar.j(false, false);
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        uxa uxaVar = this.r.J;
        if (this.f == null) {
            this.f = new hv2(viewGroup.getContext(), uxaVar.c);
        }
        w0b w0bVar = new w0b(this.c, this.f, uxaVar.b);
        w0bVar.setSpaced(true);
        w0bVar.A0 = true;
        w0bVar.setGradientView(null);
        w0bVar.h0 = true;
        return new zm9(w0bVar);
    }

    @Override // xm9
    public final void I() {
    }
}
