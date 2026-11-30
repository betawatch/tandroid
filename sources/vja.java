// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vja extends kr0 {
    public final /* synthetic */ yma H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vja(yma ymaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = ymaVar;
    }

    @Override // kr0
    public final boolean c(a77 a77Var) {
        yma ymaVar = this.H;
        return ymaVar.c1[(a77.B0(a77Var.k) > ymaVar.m1 ? 1 : (a77.B0(a77Var.k) == ymaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a77Var.e1()) >= 0;
    }

    @Override // kr0
    public final boolean e(a77 a77Var) {
        yma ymaVar = this.H;
        ArrayList arrayList = ymaVar.Q0;
        SparseArray[] sparseArrayArr = ymaVar.c1;
        if (a77Var != null) {
            char c = a77.B0(a77Var.k) == ymaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(a77Var.e1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(a77Var.e1(), a77Var);
                    if (!a77Var.s(null, false)) {
                        ymaVar.d1++;
                    }
                    if (ymaVar.F1) {
                        ymaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        hl.u1(ymaVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        ymaVar.o0.setVisibility(ymaVar.d1 == 0 ? 0 : 8);
                        r7 r7Var = ymaVar.x0;
                        if (r7Var != null) {
                            r7Var.setVisibility((ymaVar.getClosestTab() == 8 || ymaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        r7 r7Var2 = ymaVar.y0;
                        if (r7Var2 != null) {
                            r7Var2.setVisibility(8);
                        }
                        r7 r7Var3 = ymaVar.z0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = ymaVar.w0;
                        if (r7Var4 != null) {
                            if (ymaVar.getClosestTab() != 8 && ymaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            r7Var4.setVisibility(i);
                        }
                        ymaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            hl.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        ymaVar.e1 = false;
                        ymaVar.l1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kr0
    public final boolean g(a77 a77Var) {
        yma ymaVar = this.H;
        ArrayList arrayList = ymaVar.Q0;
        SparseArray[] sparseArrayArr = ymaVar.c1;
        if (a77Var != null) {
            char c = a77.B0(a77Var.k) == ymaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0) {
                sparseArrayArr[c].remove(a77Var.e1());
                if (!a77Var.s(null, false)) {
                    ymaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    hl.u1(ymaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    ymaVar.o0.setVisibility(ymaVar.d1 == 0 ? 0 : 8);
                    r7 r7Var = ymaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility((ymaVar.getClosestTab() == 8 || ymaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    r7 r7Var2 = ymaVar.y0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                    r7 r7Var3 = ymaVar.z0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = ymaVar.w0;
                    if (r7Var4 != null) {
                        if (ymaVar.getClosestTab() != 8 && ymaVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        r7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        hl.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    ymaVar.e1 = false;
                    hl.e3(new q0a(this, (byte) 22), 20L);
                } else {
                    ymaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // kr0
    public final int getStartedTrackingX() {
        return this.H.C1;
    }
}
