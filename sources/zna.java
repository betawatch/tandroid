// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zna extends ts0 {
    public final /* synthetic */ era H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zna(era eraVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = eraVar;
    }

    @Override // ts0
    public final boolean c(ca7 ca7Var) {
        era eraVar = this.H;
        return eraVar.c1[(ca7.B0(ca7Var.k) > eraVar.m1 ? 1 : (ca7.B0(ca7Var.k) == eraVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ca7Var.f1()) >= 0;
    }

    @Override // ts0
    public final boolean e(ca7 ca7Var) {
        era eraVar = this.H;
        ArrayList arrayList = eraVar.Q0;
        SparseArray[] sparseArrayArr = eraVar.c1;
        if (ca7Var != null) {
            char c = ca7.B0(ca7Var.k) == eraVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(ca7Var.f1(), ca7Var);
                    if (!ca7Var.s(null, false)) {
                        eraVar.d1++;
                    }
                    if (eraVar.F1) {
                        eraVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        am.w1(eraVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        eraVar.o0.setVisibility(eraVar.d1 == 0 ? 0 : 8);
                        t7 t7Var = eraVar.x0;
                        if (t7Var != null) {
                            t7Var.setVisibility((eraVar.getClosestTab() == 8 || eraVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = eraVar.y0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = eraVar.z0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = eraVar.w0;
                        if (t7Var4 != null) {
                            if (eraVar.getClosestTab() != 8 && eraVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        eraVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            am.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        eraVar.e1 = false;
                        eraVar.p1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ts0
    public final boolean g(ca7 ca7Var) {
        era eraVar = this.H;
        ArrayList arrayList = eraVar.Q0;
        SparseArray[] sparseArrayArr = eraVar.c1;
        if (ca7Var != null) {
            char c = ca7.B0(ca7Var.k) == eraVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(ca7Var.f1());
                if (!ca7Var.s(null, false)) {
                    eraVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    am.w1(eraVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    eraVar.o0.setVisibility(eraVar.d1 == 0 ? 0 : 8);
                    t7 t7Var = eraVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility((eraVar.getClosestTab() == 8 || eraVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = eraVar.y0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = eraVar.z0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = eraVar.w0;
                    if (t7Var4 != null) {
                        if (eraVar.getClosestTab() != 8 && eraVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        t7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        am.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    eraVar.e1 = false;
                    am.g3(new jia(this, (byte) 4), 20L);
                } else {
                    eraVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // ts0
    public final int getStartedTrackingX() {
        return this.H.C1;
    }
}
