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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        yu1 yu1Var;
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
                    checkBoxBase.C = null;
                    break;
                }
                break;
            case 1:
                vn2 vn2Var = (vn2) obj;
                vn2Var.l = 1.0f;
                wn2 wn2Var = vn2Var.p;
                if (wn2Var.n.contains(vn2Var)) {
                    vn2Var.c.K();
                    un2 un2Var = vn2Var.d;
                    if (un2Var != null) {
                        un2Var.pause();
                        vn2Var.d.release(null);
                        vn2Var.d = null;
                    }
                    TextureView textureView = vn2Var.e;
                    if (textureView != null) {
                        bm.E2(textureView);
                        vn2Var.e = null;
                    }
                    vn2Var.f = false;
                    wn2Var.n.remove(vn2Var);
                }
                wn2Var.invalidate();
                break;
            case 2:
                op2 op2Var = (op2) obj;
                op2Var.h = 1.0f;
                op2Var.invalidate();
                break;
            case 3:
                u03 u03Var = (u03) obj;
                u03Var.k = 1.0f;
                u03Var.n = null;
                u03Var.o = null;
                u03Var.p = null;
                View view = u03Var.F;
                if (view != null) {
                    if (u03Var.g == 0 && u03Var.E) {
                        view.setVisibility(8);
                    }
                    u03Var.F.invalidate();
                }
                u03Var.c = -1;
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
                AnimatorSet[] animatorSetArr2 = ((i93) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    break;
                }
                break;
            case 7:
                vi3 vi3Var = (vi3) obj;
                xi3 xi3Var = vi3Var.n;
                xi3Var.h = null;
                boolean z = xi3Var.s;
                wi3[] wi3VarArr = xi3Var.f;
                if (z) {
                    wi3VarArr[1].setVisibility(8);
                } else {
                    wi3 wi3Var = wi3VarArr[0];
                    wi3VarArr[0] = wi3VarArr[1];
                    wi3VarArr[1] = wi3Var;
                    wi3Var.setVisibility(8);
                    xi3Var.x = xi3Var.f[0].f == xi3Var.e.getFirstTabId();
                    xi3Var.e.j(1.0f, xi3Var.f[0].f);
                }
                xi3Var.n = false;
                vi3Var.c = false;
                vi3Var.b = false;
                aVar = ((e) xi3Var).actionBar;
                aVar.setEnabled(true);
                xi3Var.e.setEnabled(true);
                break;
            case 8:
                super.onAnimationEnd(animator);
                ((kj3) obj).P.p = false;
                break;
            case 9:
                pk3 pk3Var = (pk3) obj;
                pk3Var.M.b5(pk3Var.L, 0.0f);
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
                ro3 ro3Var = (ro3) ((qo3) obj).b;
                int i2 = ro3.L;
                ro3Var.c();
                break;
            case 14:
                ro3 ro3Var2 = (ro3) obj;
                ro3Var2.d = null;
                ro3Var2.e();
                break;
            case 15:
                zp3 zp3Var = (zp3) obj;
                if (zp3Var.G0 <= 0.0f && (yu1Var = zp3Var.F0) != null && zp3Var.H0 == animator) {
                    yu1Var.u0(zp3Var.I0);
                    zp3Var.F0 = null;
                    break;
                }
                break;
            case 16:
                mx3 mx3Var = (mx3) obj;
                mx3Var.O = false;
                mx3Var.d.setTranslationY(0.0f);
                mx3Var.d.setAlpha(0.0f);
                mx3Var.c();
                mx3Var.V = 0.0f;
                mx3Var.k();
                break;
            case 17:
                ((hy3) obj).a.E1 = false;
                break;
            case 18:
                super.onAnimationEnd(animator);
                ((f14) obj).d = null;
                break;
            case 19:
                ((p54) obj).a0 = null;
                break;
            case 20:
                super.onAnimationEnd(animator);
                ((y44) obj).n = null;
                break;
            case 21:
                h64 h64Var = (h64) obj;
                if (h64Var.w == animator) {
                    h64Var.w = null;
                    break;
                }
                break;
            case 22:
                fd4 fd4Var = (fd4) obj;
                if (fd4Var.m0 == animator) {
                    fd4Var.m0 = null;
                    fd4Var.l0 = 1.0f;
                    fd4Var.w0 = false;
                    fd4Var.z0 = false;
                    fd4Var.w();
                    fd4Var.requestLayout();
                    fd4Var.invalidate();
                    break;
                }
                break;
            case 23:
                ((a34) obj).run();
                break;
            case 24:
                vd4 vd4Var = (vd4) ((od4) obj).d;
                vd4Var.H = -1;
                vd4Var.I = 1.0f;
                while (i < vd4Var.getChildCount()) {
                    vd4Var.getChildAt(i).setAlpha(1.0f);
                    vd4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                vd4Var.requestLayout();
                break;
            case 25:
                vd4 vd4Var2 = (vd4) obj;
                vd4Var2.H = -1;
                vd4Var2.I = 1.0f;
                ArrayList arrayList = vd4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((qd4) obj2).setAlpha(1.0f);
                }
                vd4Var2.requestLayout();
                break;
            case 26:
                ai4 ai4Var = (ai4) obj;
                FrameLayout frameLayout = ai4Var.b;
                n91 n91Var = (n91) ai4Var.c;
                if (n91Var.getParent() != null) {
                    frameLayout.removeView(n91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) ai4Var.d);
                break;
            case 27:
                ((ek4) obj).a();
                break;
            case 28:
                jr4 jr4Var = (jr4) obj;
                jr4Var.w = 1.0f;
                jr4Var.invalidate();
                break;
            default:
                super.onAnimationEnd(animator);
                jx4 jx4Var = ((ex4) obj).b;
                jx4Var.b.d = 0.0f;
                jx4Var.e0 = null;
                jx4Var.j(jx4Var.M);
                break;
        }
    }
}
