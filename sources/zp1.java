// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zp1 extends iy7 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ n57 g;
    public final /* synthetic */ n49 h;
    public final /* synthetic */ n57 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ drf l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ ku1 p;

    public zp1(ku1 ku1Var, int i, SparseArray sparseArray, boolean z, List list, n57 n57Var, n49 n49Var, n57 n57Var2, SparseIntArray sparseIntArray, int i2, drf drfVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = ku1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = n57Var;
        this.h = n49Var;
        this.i = n57Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = drfVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // iy7
    public final int b() {
        return this.c;
    }

    @Override // iy7
    public final Object e(drf drfVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            drfVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        aqc aqcVar = i3 >= 0 ? (aqc) this.f.get(i3) : null;
        Context context = drfVar.getContext();
        ku1 ku1Var = this.p;
        iu1 iu1Var = ku1Var.Na;
        i2 = ((e) ku1Var).currentAccount;
        w49 w49Var = new w49(context, iu1Var, i2, this.g, aqcVar, true);
        n49 n49Var = this.h;
        w49Var.d(n49Var.getSeenUsers());
        w49Var.K = new rc1(this, (byte) 8);
        w49Var.I = new j11(this, this.i, (byte) 16);
        w49Var.H = new ho0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            w49Var.setPredictiveCount(this.o);
            n49Var.setSeenCallback(new lx(w49Var, (byte) 3));
        }
        drfVar.addView(w49Var);
        sparseArray.put(i, w49Var);
        return w49Var;
    }
}
