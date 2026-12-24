// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zi2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zi2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        a aVar2;
        ru1 ru1Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                if (animator.equals(checkBoxBase.p)) {
                    checkBoxBase.p = null;
                }
                if (!checkBoxBase.q) {
                    checkBoxBase.E = null;
                    break;
                }
                break;
            case 1:
                tn2 tn2Var = (tn2) obj;
                tn2Var.l = 1.0f;
                un2 un2Var = tn2Var.p;
                if (un2Var.n.contains(tn2Var)) {
                    tn2Var.c.J();
                    sn2 sn2Var = tn2Var.d;
                    if (sn2Var != null) {
                        sn2Var.pause();
                        tn2Var.d.release(null);
                        tn2Var.d = null;
                    }
                    TextureView textureView = tn2Var.e;
                    if (textureView != null) {
                        bm.F2(textureView);
                        tn2Var.e = null;
                    }
                    tn2Var.f = false;
                    un2Var.n.remove(tn2Var);
                }
                un2Var.invalidate();
                break;
            case 2:
                mp2 mp2Var = (mp2) obj;
                mp2Var.h = 1.0f;
                mp2Var.invalidate();
                break;
            case 3:
                r03 r03Var = (r03) obj;
                r03Var.k = 1.0f;
                r03Var.n = null;
                r03Var.o = null;
                r03Var.p = null;
                View view = r03Var.F;
                if (view != null) {
                    if (r03Var.g == 0 && r03Var.E) {
                        view.setVisibility(8);
                    }
                    r03Var.F.invalidate();
                }
                r03Var.c = -1;
                break;
            case 4:
                ((CropAreaView) obj).d0 = null;
                break;
            case 5:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    break;
                }
                break;
            case 6:
                AnimatorSet[] animatorSetArr2 = ((d93) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    break;
                }
                break;
            case 7:
                ti3 ti3Var = (ti3) obj;
                vi3 vi3Var = ti3Var.n;
                vi3Var.h = null;
                boolean z = vi3Var.s;
                ui3[] ui3VarArr = vi3Var.f;
                if (z) {
                    ui3VarArr[1].setVisibility(8);
                } else {
                    ui3 ui3Var = ui3VarArr[0];
                    ui3VarArr[0] = ui3VarArr[1];
                    ui3VarArr[1] = ui3Var;
                    ui3Var.setVisibility(8);
                    vi3Var.x = vi3Var.f[0].f == vi3Var.e.getFirstTabId();
                    vi3Var.e.j(1.0f, vi3Var.f[0].f);
                }
                vi3Var.n = false;
                ti3Var.c = false;
                ti3Var.b = false;
                aVar = ((e) vi3Var).actionBar;
                aVar.setEnabled(true);
                vi3Var.e.setEnabled(true);
                break;
            case 8:
                super.onAnimationEnd(animator);
                ((jj3) obj).P.p = false;
                break;
            case 9:
                ok3 ok3Var = (ok3) obj;
                ok3Var.M.b5(ok3Var.L, 0.0f);
                break;
            case 10:
                om3 om3Var = (om3) obj;
                boolean z2 = om3Var.H0;
                om3Var.I0 = z2 ? 1.0f : 0.0f;
                if (!z2) {
                    om3Var.F0.setVisibility(8);
                }
                View view2 = om3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 11:
                om3 om3Var2 = ((hm3) obj).f0;
                om3Var2.i3 = null;
                if (!om3Var2.m3) {
                    nm3[] nm3VarArr = om3Var2.f0;
                    nm3 nm3Var = nm3VarArr[0];
                    nm3 nm3Var2 = nm3VarArr[1];
                    nm3VarArr[0] = nm3Var2;
                    nm3VarArr[1] = nm3Var;
                    om3Var2.A0.j(1.0f, nm3Var2.h);
                    om3Var2.q5(false);
                    om3Var2.G5(-1, true);
                    om3Var2.f0[0].d.getClass();
                    om3Var2.f0[1].d.getClass();
                }
                om3Var2.f0[1].setVisibility(8);
                om3Var2.k5(true);
                om3Var2.j3 = false;
                om3Var2.p3 = false;
                aVar2 = ((e) om3Var2).actionBar;
                aVar2.setEnabled(true);
                om3Var2.A0.setEnabled(true);
                om3Var2.M2(om3Var2.f0[0]);
                break;
            case 12:
                super.onAnimationEnd(animator);
                ((km3) obj).setScrollEnabled(true);
                break;
            case 13:
                so3 so3Var = (so3) ((ro3) obj).b;
                int i2 = so3.L;
                so3Var.c();
                break;
            case 14:
                so3 so3Var2 = (so3) obj;
                so3Var2.d = null;
                so3Var2.e();
                break;
            case 15:
                cq3 cq3Var = (cq3) obj;
                if (cq3Var.G0 <= 0.0f && (ru1Var = cq3Var.F0) != null && cq3Var.H0 == animator) {
                    ru1Var.v0(cq3Var.I0);
                    cq3Var.F0 = null;
                    break;
                }
                break;
            case 16:
                nx3 nx3Var = (nx3) obj;
                nx3Var.O = false;
                nx3Var.d.setTranslationY(0.0f);
                nx3Var.d.setAlpha(0.0f);
                nx3Var.c();
                nx3Var.V = 0.0f;
                nx3Var.k();
                break;
            case 17:
                ((iy3) obj).a.E1 = false;
                break;
            case 18:
                super.onAnimationEnd(animator);
                ((e14) obj).b = null;
                break;
            case 19:
                ((n54) obj).a0 = null;
                break;
            case 20:
                super.onAnimationEnd(animator);
                ((w44) obj).h = null;
                break;
            case 21:
                f64 f64Var = (f64) obj;
                if (f64Var.w == animator) {
                    f64Var.w = null;
                    break;
                }
                break;
            case 22:
                cd4 cd4Var = (cd4) obj;
                if (cd4Var.n0 == animator) {
                    cd4Var.n0 = null;
                    cd4Var.m0 = 1.0f;
                    cd4Var.x0 = false;
                    cd4Var.A0 = false;
                    cd4Var.w();
                    cd4Var.requestLayout();
                    cd4Var.invalidate();
                    break;
                }
                break;
            case 23:
                ((z24) obj).run();
                break;
            case 24:
                sd4 sd4Var = (sd4) ((ld4) obj).d;
                sd4Var.H = -1;
                sd4Var.I = 1.0f;
                while (i < sd4Var.getChildCount()) {
                    sd4Var.getChildAt(i).setAlpha(1.0f);
                    sd4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                sd4Var.requestLayout();
                break;
            case 25:
                sd4 sd4Var2 = (sd4) obj;
                sd4Var2.H = -1;
                sd4Var2.I = 1.0f;
                ArrayList arrayList = sd4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((nd4) obj2).setAlpha(1.0f);
                }
                sd4Var2.requestLayout();
                break;
            case 26:
                xh4 xh4Var = (xh4) obj;
                FrameLayout frameLayout = xh4Var.b;
                k91 k91Var = (k91) xh4Var.c;
                if (k91Var.getParent() != null) {
                    frameLayout.removeView(k91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) xh4Var.d);
                break;
            case 27:
                ((ak4) obj).a();
                break;
            case 28:
                ir4 ir4Var = (ir4) obj;
                ir4Var.w = 1.0f;
                ir4Var.invalidate();
                break;
            default:
                super.onAnimationEnd(animator);
                ox4 ox4Var = ((jx4) obj).b;
                ox4Var.b.d = 0.0f;
                ox4Var.e0 = null;
                ox4Var.j(ox4Var.M);
                break;
        }
    }
}
