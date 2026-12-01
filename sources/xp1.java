// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xp1 extends cz7 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ a87 g;
    public final /* synthetic */ s79 h;
    public final /* synthetic */ a87 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ hnc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ ov1 p;

    public xp1(ov1 ov1Var, int i, SparseArray sparseArray, boolean z, List list, a87 a87Var, s79 s79Var, a87 a87Var2, SparseIntArray sparseIntArray, int i2, hnc hncVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = ov1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = a87Var;
        this.h = s79Var;
        this.i = a87Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = hncVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // cz7
    public final void a(hnc hncVar, Object obj) {
        hncVar.removeView((View) obj);
    }

    @Override // cz7
    public final int b() {
        return this.c;
    }

    @Override // cz7
    public final Object e(hnc hncVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            hncVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = hncVar.getContext();
        ov1 ov1Var = this.p;
        mv1 mv1Var = ov1Var.Da;
        i2 = ((e) ov1Var).currentAccount;
        f89 f89Var = new f89(context, mv1Var, i2, this.g, reactionCount, true);
        s79 s79Var = this.h;
        f89Var.d(s79Var.getSeenUsers());
        f89Var.H = new fe1(this, (byte) 7);
        f89Var.F = new t01(this, this.i, (byte) 16);
        f89Var.E = new bn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            f89Var.setPredictiveCount(this.o);
            s79Var.setSeenCallback(new fw(f89Var, (byte) 3));
        }
        hncVar.addView(f89Var);
        sparseArray.put(i, f89Var);
        return f89Var;
    }

    @Override // cz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
