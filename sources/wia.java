// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wia extends ks0 {
    public final /* synthetic */ zla H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wia(zla zlaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = zlaVar;
    }

    @Override // ks0
    public final boolean c(s67 s67Var) {
        zla zlaVar = this.H;
        return zlaVar.c1[(s67.B0(s67Var.k) > zlaVar.m1 ? 1 : (s67.B0(s67Var.k) == zlaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(s67Var.e1()) >= 0;
    }

    @Override // ks0
    public final boolean e(s67 s67Var) {
        zla zlaVar = this.H;
        ArrayList arrayList = zlaVar.Q0;
        SparseArray[] sparseArrayArr = zlaVar.c1;
        if (s67Var != null) {
            char c = s67.B0(s67Var.k) == zlaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(s67Var.e1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(s67Var.e1(), s67Var);
                    if (!s67Var.s(null, false)) {
                        zlaVar.d1++;
                    }
                    if (zlaVar.F1) {
                        zlaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        hm.t1(zlaVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        zlaVar.o0.setVisibility(zlaVar.d1 == 0 ? 0 : 8);
                        r7 r7Var = zlaVar.x0;
                        if (r7Var != null) {
                            r7Var.setVisibility((zlaVar.getClosestTab() == 8 || zlaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        r7 r7Var2 = zlaVar.y0;
                        if (r7Var2 != null) {
                            r7Var2.setVisibility(8);
                        }
                        r7 r7Var3 = zlaVar.z0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = zlaVar.w0;
                        if (r7Var4 != null) {
                            if (zlaVar.getClosestTab() != 8 && zlaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            r7Var4.setVisibility(i);
                        }
                        zlaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            hm.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        zlaVar.e1 = false;
                        zlaVar.l1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ks0
    public final boolean g(s67 s67Var) {
        zla zlaVar = this.H;
        ArrayList arrayList = zlaVar.Q0;
        SparseArray[] sparseArrayArr = zlaVar.c1;
        if (s67Var != null) {
            char c = s67.B0(s67Var.k) == zlaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0) {
                sparseArrayArr[c].remove(s67Var.e1());
                if (!s67Var.s(null, false)) {
                    zlaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    hm.t1(zlaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    zlaVar.o0.setVisibility(zlaVar.d1 == 0 ? 0 : 8);
                    r7 r7Var = zlaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility((zlaVar.getClosestTab() == 8 || zlaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    r7 r7Var2 = zlaVar.y0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                    r7 r7Var3 = zlaVar.z0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = zlaVar.w0;
                    if (r7Var4 != null) {
                        if (zlaVar.getClosestTab() != 8 && zlaVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        r7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        hm.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    zlaVar.e1 = false;
                    hm.d3(new xy9(this, (byte) 23), 20L);
                } else {
                    zlaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // ks0
    public final int getStartedTrackingX() {
        return this.H.C1;
    }
}
