// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class xt0 extends wn9 {
    public final Context c;
    public zob e;
    public iv2 f;
    public boolean n;
    public final /* synthetic */ yt0 r;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public xt0(yt0 yt0Var, Context context) {
        this.r = yt0Var;
        this.c = context;
        M();
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override // wn9
    public final String F(int i) {
        vh7 vh7Var;
        TL_stories.StoryItem storyItem;
        zob zobVar = this.e;
        if (zobVar == null || i < 0 || i >= zobVar.i.size() || (vh7Var = (vh7) this.e.i.get(i)) == null || (storyItem = vh7Var.l) == null) {
            return null;
        }
        return qo6.e0(storyItem.date, true);
    }

    @Override // wn9
    public final void G(oo9 oo9Var, float f, int[] iArr) {
        int measuredHeight = oo9Var.getChildAt(0).getMeasuredHeight();
        yt0 yt0Var = this.r;
        int i = measuredHeight + yt0Var.f.b;
        int i2 = yt0Var.b;
        int ceil = (int) (Math.ceil(b() / i2) * i);
        int measuredHeight2 = oo9Var.getMeasuredHeight() - oo9Var.getPaddingTop();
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
        tya tyaVar = this.r.J;
        return this.e != null && (b2 = kq7.w1(tyaVar.b).b2(Long.valueOf(tyaVar.d))) != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit;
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
                    yt0Var.b = Utilities.j(pxa.q1, 6, 2);
                }
                xh5 xh5Var = yt0Var.h;
                if (xh5Var != null) {
                    xh5Var.c();
                }
                yt0Var.d.x1(yt0Var.b);
                yt0Var.H = true;
            }
        }
    }

    @Override // to9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // to9
    public final int d(int i) {
        return 19;
    }

    @Override // to9
    public final int e() {
        return b();
    }

    @Override // to9
    public void f() {
        zob zobVar = this.e;
        boolean B = g19.B(zobVar);
        yt0 yt0Var = this.r;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = kq7.w1(this.e.c).S1().E(yt0Var.J.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    mpb mpbVar = (mpb) E.get(i);
                    urb urbVar = mpbVar.c;
                    if (urbVar != null && !urbVar.g && TextUtils.equals(urbVar.K0, zobVar.E)) {
                        arrayList.add(mpbVar);
                    }
                }
            }
        }
        super.f();
        M();
        int i2 = yt0.K;
        yt0Var.c();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        if (this.e != null) {
            View view = pp9Var.a;
            if (view instanceof v1b) {
                v1b v1bVar = (v1b) view;
                v1bVar.h0 = true;
                ArrayList arrayList = this.d;
                yt0 yt0Var = this.r;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        v1bVar.j0 = false;
                        v1bVar.k(yt0Var.b, null, false);
                        v1bVar.h0 = true;
                        return;
                    }
                    vh7 vh7Var = (vh7) this.e.i.get(size);
                    v1bVar.j0 = vh7Var != null && this.e.m(vh7Var.i1());
                    v1bVar.setReorder(true);
                    v1bVar.k(yt0Var.b, vh7Var, false);
                    tya tyaVar = yt0Var.J;
                    if (!tyaVar.L.r1 || vh7Var == null) {
                        v1bVar.j(false, false);
                        return;
                    } else {
                        v1bVar.j(tyaVar.c(vh7Var), true);
                        return;
                    }
                }
                mpb mpbVar = (mpb) arrayList.get(i);
                v1bVar.j0 = false;
                vh7 vh7Var2 = mpbVar.O;
                if (vh7Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = mpbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = mpbVar.f;
                    wt0 wt0Var = new wt0(this.e.c, tL_storyItem);
                    mpbVar.O = wt0Var;
                    wt0Var.m = mpbVar;
                    vh7Var2 = wt0Var;
                }
                v1bVar.k(yt0Var.b, vh7Var2, false);
                v1bVar.h0 = true;
                v1bVar.setReorder(false);
                v1bVar.j(false, false);
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        tya tyaVar = this.r.J;
        if (this.f == null) {
            this.f = new iv2(viewGroup.getContext(), tyaVar.c);
        }
        v1b v1bVar = new v1b(this.c, this.f, tyaVar.b);
        v1bVar.setSpaced(true);
        v1bVar.A0 = true;
        v1bVar.setGradientView(null);
        v1bVar.h0 = true;
        return new yn9(v1bVar);
    }

    @Override // wn9
    public final void I() {
    }
}
