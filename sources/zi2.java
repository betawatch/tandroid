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
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zi2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public zi2(d72 d72Var, gp9 gp9Var) {
        this.a = (byte) 1;
        this.b = d72Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        a aVar2;
        pw1 pw1Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                nbc nbcVar = (nbc) obj;
                nbcVar.c = null;
                nbcVar.a.setShader(null);
                nbcVar.n = null;
                nbcVar.r = null;
                nbcVar.setImageDrawable(null);
                cn.F2(nbcVar);
                break;
            case 1:
                d72 d72Var = (d72) obj;
                pt4 pt4Var = d72Var.b;
                pt4Var.setAlpha(1.0f);
                gp9.w0(pt4Var);
                ((qk2) d72Var.d).c.removeView(pt4Var);
                break;
            case 2:
                CheckBox checkBox = (CheckBox) obj;
                if (animator.equals(checkBox.s)) {
                    checkBox.s = null;
                }
                if (!checkBox.y) {
                    checkBox.K = null;
                    break;
                }
                break;
            case 3:
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                if (animator.equals(checkBoxBase.p)) {
                    checkBoxBase.p = null;
                }
                if (!checkBoxBase.q) {
                    checkBoxBase.E = null;
                    break;
                }
                break;
            case 4:
                aq2 aq2Var = (aq2) obj;
                aq2Var.l = 1.0f;
                bq2 bq2Var = aq2Var.p;
                if (bq2Var.n.contains(aq2Var)) {
                    aq2Var.c.J();
                    zp2 zp2Var = aq2Var.d;
                    if (zp2Var != null) {
                        zp2Var.pause();
                        aq2Var.d.release(null);
                        aq2Var.d = null;
                    }
                    TextureView textureView = aq2Var.e;
                    if (textureView != null) {
                        cn.F2(textureView);
                        aq2Var.e = null;
                    }
                    aq2Var.f = false;
                    bq2Var.n.remove(aq2Var);
                }
                bq2Var.invalidate();
                break;
            case 5:
                vr2 vr2Var = (vr2) obj;
                vr2Var.h = 1.0f;
                vr2Var.invalidate();
                break;
            case 6:
                b33 b33Var = (b33) obj;
                b33Var.k = 1.0f;
                b33Var.n = null;
                b33Var.o = null;
                b33Var.p = null;
                View view = b33Var.F;
                if (view != null) {
                    if (b33Var.g == 0 && b33Var.E) {
                        view.setVisibility(8);
                    }
                    b33Var.F.invalidate();
                }
                b33Var.c = -1;
                break;
            case 7:
                ((CropAreaView) obj).g0 = null;
                break;
            case 8:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    break;
                }
                break;
            case 9:
                AnimatorSet[] animatorSetArr2 = ((sb3) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    break;
                }
                break;
            case 10:
                nm3 nm3Var = (nm3) obj;
                pm3 pm3Var = nm3Var.n;
                pm3Var.h = null;
                boolean z = pm3Var.s;
                om3[] om3VarArr = pm3Var.f;
                if (z) {
                    om3VarArr[1].setVisibility(8);
                } else {
                    om3 om3Var = om3VarArr[0];
                    om3VarArr[0] = om3VarArr[1];
                    om3VarArr[1] = om3Var;
                    om3Var.setVisibility(8);
                    pm3Var.x = pm3Var.f[0].f == pm3Var.e.getFirstTabId();
                    pm3Var.e.j(1.0f, pm3Var.f[0].f);
                }
                pm3Var.n = false;
                nm3Var.c = false;
                nm3Var.b = false;
                aVar = ((e) pm3Var).actionBar;
                aVar.setEnabled(true);
                pm3Var.e.setEnabled(true);
                break;
            case 11:
                super.onAnimationEnd(animator);
                ((dn3) obj).S.p = false;
                break;
            case 12:
                ho3 ho3Var = (ho3) obj;
                ho3Var.M.i5(ho3Var.L, 0.0f);
                break;
            case 13:
                gq3 gq3Var = (gq3) obj;
                boolean z2 = gq3Var.K0;
                gq3Var.L0 = z2 ? 1.0f : 0.0f;
                if (!z2) {
                    gq3Var.I0.setVisibility(8);
                }
                View view2 = gq3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 14:
                gq3 gq3Var2 = ((zp3) obj).i0;
                gq3Var2.l3 = null;
                if (!gq3Var2.p3) {
                    fq3[] fq3VarArr = gq3Var2.i0;
                    fq3 fq3Var = fq3VarArr[0];
                    fq3 fq3Var2 = fq3VarArr[1];
                    fq3VarArr[0] = fq3Var2;
                    fq3VarArr[1] = fq3Var;
                    gq3Var2.D0.j(1.0f, fq3Var2.h);
                    gq3Var2.x5(false);
                    gq3Var2.N5(-1, true);
                    gq3Var2.i0[0].d.getClass();
                    gq3Var2.i0[1].d.getClass();
                }
                gq3Var2.i0[1].setVisibility(8);
                gq3Var2.r5(true);
                gq3Var2.m3 = false;
                gq3Var2.s3 = false;
                aVar2 = ((e) gq3Var2).actionBar;
                aVar2.setEnabled(true);
                gq3Var2.D0.setEnabled(true);
                gq3Var2.T2(gq3Var2.i0[0]);
                break;
            case 15:
                super.onAnimationEnd(animator);
                ((cq3) obj).setScrollEnabled(true);
                break;
            case 16:
                ks3 ks3Var = (ks3) ((js3) obj).b;
                int i2 = ks3.O;
                ks3Var.c();
                break;
            case 17:
                ks3 ks3Var2 = (ks3) obj;
                ks3Var2.d = null;
                ks3Var2.e();
                break;
            case 18:
                ut3 ut3Var = (ut3) obj;
                if (ut3Var.J0 <= 0.0f && (pw1Var = ut3Var.I0) != null && ut3Var.K0 == animator) {
                    pw1Var.v0(ut3Var.L0);
                    ut3Var.I0 = null;
                    break;
                }
                break;
            case 19:
                g14 g14Var = (g14) obj;
                g14Var.R = false;
                g14Var.d.setTranslationY(0.0f);
                g14Var.d.setAlpha(0.0f);
                g14Var.c();
                g14Var.b0 = 0.0f;
                g14Var.k();
                break;
            case 20:
                ((k24) obj).a.H1 = false;
                break;
            case 21:
                super.onAnimationEnd(animator);
                ((h54) obj).b = null;
                break;
            case 22:
                ((p94) obj).d0 = null;
                break;
            case 23:
                super.onAnimationEnd(animator);
                ((y84) obj).h = null;
                break;
            case 24:
                ha4 ha4Var = (ha4) obj;
                if (ha4Var.w == animator) {
                    ha4Var.w = null;
                    break;
                }
                break;
            case 25:
                xh4 xh4Var = (xh4) obj;
                if (xh4Var.q0 == animator) {
                    xh4Var.q0 = null;
                    xh4Var.p0 = 1.0f;
                    xh4Var.A0 = false;
                    xh4Var.D0 = false;
                    xh4Var.w();
                    xh4Var.requestLayout();
                    xh4Var.invalidate();
                    break;
                }
                break;
            case 26:
                ((j34) obj).run();
                break;
            case 27:
                mi4 mi4Var = (mi4) ((fi4) obj).d;
                mi4Var.K = -1;
                mi4Var.L = 1.0f;
                while (i < mi4Var.getChildCount()) {
                    mi4Var.getChildAt(i).setAlpha(1.0f);
                    mi4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                mi4Var.requestLayout();
                break;
            case 28:
                mi4 mi4Var2 = (mi4) obj;
                mi4Var2.K = -1;
                mi4Var2.L = 1.0f;
                ArrayList arrayList = mi4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((hi4) obj2).setAlpha(1.0f);
                }
                mi4Var2.requestLayout();
                break;
            default:
                tm4 tm4Var = (tm4) obj;
                FrameLayout frameLayout = tm4Var.b;
                eb1 eb1Var = (eb1) tm4Var.c;
                if (eb1Var.getParent() != null) {
                    frameLayout.removeView(eb1Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) tm4Var.d);
                break;
        }
    }

    public /* synthetic */ zi2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
