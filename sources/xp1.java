// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xp1 extends dz7 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ z77 g;
    public final /* synthetic */ t79 h;
    public final /* synthetic */ z77 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ lnc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ ov1 p;

    public xp1(ov1 ov1Var, int i, SparseArray sparseArray, boolean z, List list, z77 z77Var, t79 t79Var, z77 z77Var2, SparseIntArray sparseIntArray, int i2, lnc lncVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = ov1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = z77Var;
        this.h = t79Var;
        this.i = z77Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = lncVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // dz7
    public final void a(lnc lncVar, Object obj) {
        lncVar.removeView((View) obj);
    }

    @Override // dz7
    public final int b() {
        return this.c;
    }

    @Override // dz7
    public final Object e(lnc lncVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            lncVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = lncVar.getContext();
        ov1 ov1Var = this.p;
        mv1 mv1Var = ov1Var.Da;
        i2 = ((e) ov1Var).currentAccount;
        g89 g89Var = new g89(context, mv1Var, i2, this.g, reactionCount, true);
        t79 t79Var = this.h;
        g89Var.d(t79Var.getSeenUsers());
        g89Var.H = new fe1(this, (byte) 7);
        g89Var.F = new t01(this, this.i, (byte) 16);
        g89Var.E = new bn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            g89Var.setPredictiveCount(this.o);
            t79Var.setSeenCallback(new fw(g89Var, (byte) 3));
        }
        lncVar.addView(g89Var);
        sparseArray.put(i, g89Var);
        return g89Var;
    }

    @Override // dz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
