// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vq1 extends m28 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ pa7 g;
    public final /* synthetic */ ib9 h;
    public final /* synthetic */ pa7 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ wqc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ kw1 p;

    public vq1(kw1 kw1Var, int i, SparseArray sparseArray, boolean z, List list, pa7 pa7Var, ib9 ib9Var, pa7 pa7Var2, SparseIntArray sparseIntArray, int i2, wqc wqcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = kw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = pa7Var;
        this.h = ib9Var;
        this.i = pa7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = wqcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // m28
    public final void a(wqc wqcVar, Object obj) {
        wqcVar.removeView((View) obj);
    }

    @Override // m28
    public final int b() {
        return this.c;
    }

    @Override // m28
    public final Object e(wqc wqcVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            wqcVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = wqcVar.getContext();
        kw1 kw1Var = this.p;
        iw1 iw1Var = kw1Var.Da;
        i2 = ((e) kw1Var).currentAccount;
        vb9 vb9Var = new vb9(context, iw1Var, i2, this.g, reactionCount, true);
        ib9 ib9Var = this.h;
        vb9Var.d(ib9Var.getSeenUsers());
        vb9Var.H = new cf1(this, (byte) 7);
        vb9Var.F = new q11(this, this.i, (byte) 16);
        vb9Var.E = new yn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            vb9Var.setPredictiveCount(this.o);
            ib9Var.setSeenCallback(new dx(vb9Var, (byte) 3));
        }
        wqcVar.addView(vb9Var);
        sparseArray.put(i, vb9Var);
        return vb9Var;
    }

    @Override // m28
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
