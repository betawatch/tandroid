// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xq1 extends p38 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ xa7 g;
    public final /* synthetic */ qb9 h;
    public final /* synthetic */ xa7 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ dff l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ yv1 p;

    public xq1(yv1 yv1Var, int i, SparseArray sparseArray, boolean z, List list, xa7 xa7Var, qb9 qb9Var, xa7 xa7Var2, SparseIntArray sparseIntArray, int i2, dff dffVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = yv1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = xa7Var;
        this.h = qb9Var;
        this.i = xa7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = dffVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // p38
    public final void a(dff dffVar, Object obj) {
        dffVar.removeView((View) obj);
    }

    @Override // p38
    public final int b() {
        return this.c;
    }

    @Override // p38
    public final Object e(dff dffVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            dffVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = dffVar.getContext();
        yv1 yv1Var = this.p;
        wv1 wv1Var = yv1Var.Na;
        i2 = ((e) yv1Var).currentAccount;
        dc9 dc9Var = new dc9(context, wv1Var, i2, this.g, reactionCount, true);
        qb9 qb9Var = this.h;
        dc9Var.d(qb9Var.getSeenUsers());
        dc9Var.K = new ld1(this, (byte) 8);
        dc9Var.I = new y11(this, this.i, (byte) 16);
        dc9Var.H = new qo0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            dc9Var.setPredictiveCount(this.o);
            qb9Var.setSeenCallback(new px(dc9Var, (byte) 3));
        }
        dffVar.addView(dc9Var);
        sparseArray.put(i, dc9Var);
        return dc9Var;
    }

    @Override // p38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
