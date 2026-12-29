// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zq1 extends i58 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ dc7 g;
    public final /* synthetic */ jd9 h;
    public final /* synthetic */ dc7 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ ajf l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ yv1 p;

    public zq1(yv1 yv1Var, int i, SparseArray sparseArray, boolean z, List list, dc7 dc7Var, jd9 jd9Var, dc7 dc7Var2, SparseIntArray sparseIntArray, int i2, ajf ajfVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = yv1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = dc7Var;
        this.h = jd9Var;
        this.i = dc7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = ajfVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // i58
    public final void a(ajf ajfVar, Object obj) {
        ajfVar.removeView((View) obj);
    }

    @Override // i58
    public final int b() {
        return this.c;
    }

    @Override // i58
    public final Object e(ajf ajfVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            ajfVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = ajfVar.getContext();
        yv1 yv1Var = this.p;
        wv1 wv1Var = yv1Var.Na;
        i2 = ((e) yv1Var).currentAccount;
        vd9 vd9Var = new vd9(context, wv1Var, i2, this.g, reactionCount, true);
        jd9 jd9Var = this.h;
        vd9Var.d(jd9Var.getSeenUsers());
        vd9Var.K = new md1(this, (byte) 8);
        vd9Var.I = new z11(this, this.i, (byte) 16);
        vd9Var.H = new qo0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            vd9Var.setPredictiveCount(this.o);
            jd9Var.setSeenCallback(new px(vd9Var, (byte) 3));
        }
        ajfVar.addView(vd9Var);
        sparseArray.put(i, vd9Var);
        return vd9Var;
    }

    @Override // i58
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
