// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zma extends is0 {
    public final /* synthetic */ bqa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zma(bqa bqaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = bqaVar;
    }

    @Override // is0
    public final boolean c(e97 e97Var) {
        bqa bqaVar = this.H;
        return bqaVar.c1[(e97.B0(e97Var.k) > bqaVar.m1 ? 1 : (e97.B0(e97Var.k) == bqaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(e97Var.f1()) >= 0;
    }

    @Override // is0
    public final boolean e(e97 e97Var) {
        bqa bqaVar = this.H;
        ArrayList arrayList = bqaVar.Q0;
        SparseArray[] sparseArrayArr = bqaVar.c1;
        if (e97Var != null) {
            char c = e97.B0(e97Var.k) == bqaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(e97Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(e97Var.f1(), e97Var);
                    if (!e97Var.s(null, false)) {
                        bqaVar.d1++;
                    }
                    if (bqaVar.F1) {
                        bqaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        pl.v1(bqaVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        bqaVar.o0.setVisibility(bqaVar.d1 == 0 ? 0 : 8);
                        s7 s7Var = bqaVar.x0;
                        if (s7Var != null) {
                            s7Var.setVisibility((bqaVar.getClosestTab() == 8 || bqaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        s7 s7Var2 = bqaVar.y0;
                        if (s7Var2 != null) {
                            s7Var2.setVisibility(8);
                        }
                        s7 s7Var3 = bqaVar.z0;
                        if (s7Var3 != null) {
                            s7Var3.setVisibility(8);
                        }
                        s7 s7Var4 = bqaVar.w0;
                        if (s7Var4 != null) {
                            if (bqaVar.getClosestTab() != 8 && bqaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            s7Var4.setVisibility(i);
                        }
                        bqaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            pl.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        bqaVar.e1 = false;
                        bqaVar.p1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // is0
    public final boolean g(e97 e97Var) {
        bqa bqaVar = this.H;
        ArrayList arrayList = bqaVar.Q0;
        SparseArray[] sparseArrayArr = bqaVar.c1;
        byte b = 0;
        if (e97Var != null) {
            char c = e97.B0(e97Var.k) == bqaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0) {
                sparseArrayArr[c].remove(e97Var.f1());
                if (!e97Var.s(null, false)) {
                    bqaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    pl.v1(bqaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    bqaVar.o0.setVisibility(bqaVar.d1 == 0 ? 0 : 8);
                    s7 s7Var = bqaVar.x0;
                    if (s7Var != null) {
                        s7Var.setVisibility((bqaVar.getClosestTab() == 8 || bqaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    s7 s7Var2 = bqaVar.y0;
                    if (s7Var2 != null) {
                        s7Var2.setVisibility(8);
                    }
                    s7 s7Var3 = bqaVar.z0;
                    if (s7Var3 != null) {
                        s7Var3.setVisibility(8);
                    }
                    s7 s7Var4 = bqaVar.w0;
                    if (s7Var4 != null) {
                        if (bqaVar.getClosestTab() != 8 && bqaVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        s7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        pl.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    bqaVar.e1 = false;
                    pl.f3(new yma(this, b), 20L);
                } else {
                    bqaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // is0
    public final int getStartedTrackingX() {
        return this.H.C1;
    }
}
