// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ve2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public ve2(i32 i32Var, k89 k89Var) {
        this.a = (byte) 0;
        this.b = i32Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        a aVar2;
        cr1 cr1Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                i32 i32Var = (i32) obj;
                fl4 fl4Var = i32Var.b;
                fl4Var.setAlpha(1.0f);
                k89.w0(fl4Var);
                ((nf2) i32Var.d).c.removeView(fl4Var);
                break;
            case 1:
                CheckBox checkBox = (CheckBox) obj;
                if (animator.equals(checkBox.s)) {
                    checkBox.s = null;
                }
                if (!checkBox.y) {
                    checkBox.K = null;
                    break;
                }
                break;
            case 2:
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                if (animator.equals(checkBoxBase.p)) {
                    checkBoxBase.p = null;
                }
                if (!checkBoxBase.q) {
                    checkBoxBase.E = null;
                    break;
                }
                break;
            case 3:
                uk2 uk2Var = (uk2) obj;
                uk2Var.l = 1.0f;
                vk2 vk2Var = uk2Var.p;
                if (vk2Var.n.contains(uk2Var)) {
                    uk2Var.c.J();
                    bx bxVar = uk2Var.d;
                    if (bxVar != null) {
                        bxVar.pause();
                        uk2Var.d.release(null);
                        uk2Var.d = null;
                    }
                    TextureView textureView = uk2Var.e;
                    if (textureView != null) {
                        pm.F2(textureView);
                        uk2Var.e = null;
                    }
                    uk2Var.f = false;
                    vk2Var.n.remove(uk2Var);
                }
                vk2Var.invalidate();
                break;
            case 4:
                pm2 pm2Var = (pm2) obj;
                pm2Var.h = 1.0f;
                pm2Var.invalidate();
                break;
            case 5:
                lx2 lx2Var = (lx2) obj;
                lx2Var.k = 1.0f;
                lx2Var.n = null;
                lx2Var.o = null;
                lx2Var.p = null;
                View view = lx2Var.F;
                if (view != null) {
                    if (lx2Var.g == 0 && lx2Var.E) {
                        view.setVisibility(8);
                    }
                    lx2Var.F.invalidate();
                }
                lx2Var.c = -1;
                break;
            case 6:
                ((CropAreaView) obj).g0 = null;
                break;
            case 7:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    break;
                }
                break;
            case 8:
                AnimatorSet[] animatorSetArr2 = ((v53) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    break;
                }
                break;
            case 9:
                pg3 pg3Var = (pg3) obj;
                rg3 rg3Var = pg3Var.n;
                rg3Var.h = null;
                boolean z = rg3Var.s;
                qg3[] qg3VarArr = rg3Var.f;
                if (z) {
                    qg3VarArr[1].setVisibility(8);
                } else {
                    qg3 qg3Var = qg3VarArr[0];
                    qg3VarArr[0] = qg3VarArr[1];
                    qg3VarArr[1] = qg3Var;
                    qg3Var.setVisibility(8);
                    rg3Var.x = rg3Var.f[0].f == rg3Var.e.getFirstTabId();
                    rg3Var.e.j(1.0f, rg3Var.f[0].f);
                }
                rg3Var.n = false;
                pg3Var.c = false;
                pg3Var.b = false;
                aVar = ((e) rg3Var).actionBar;
                aVar.setEnabled(true);
                rg3Var.e.setEnabled(true);
                break;
            case 10:
                super.onAnimationEnd(animator);
                ((fh3) obj).S.p = false;
                break;
            case 11:
                ji3 ji3Var = (ji3) obj;
                ji3Var.M.j5(ji3Var.L, 0.0f);
                break;
            case 12:
                dk3 dk3Var = (dk3) obj;
                boolean z2 = dk3Var.K0;
                dk3Var.L0 = z2 ? 1.0f : 0.0f;
                if (!z2) {
                    dk3Var.I0.setVisibility(8);
                }
                View view2 = dk3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 13:
                dk3 dk3Var2 = ((wj3) obj).i0;
                dk3Var2.l3 = null;
                if (!dk3Var2.p3) {
                    ck3[] ck3VarArr = dk3Var2.i0;
                    ck3 ck3Var = ck3VarArr[0];
                    ck3 ck3Var2 = ck3VarArr[1];
                    ck3VarArr[0] = ck3Var2;
                    ck3VarArr[1] = ck3Var;
                    dk3Var2.D0.j(1.0f, ck3Var2.h);
                    dk3Var2.z5(false);
                    dk3Var2.P5(-1, true);
                    dk3Var2.i0[0].d.getClass();
                    dk3Var2.i0[1].d.getClass();
                }
                dk3Var2.i0[1].setVisibility(8);
                dk3Var2.s5(true);
                dk3Var2.m3 = false;
                dk3Var2.s3 = false;
                aVar2 = ((e) dk3Var2).actionBar;
                aVar2.setEnabled(true);
                dk3Var2.D0.setEnabled(true);
                dk3Var2.T2(dk3Var2.i0[0]);
                break;
            case 14:
                super.onAnimationEnd(animator);
                ((zj3) obj).setScrollEnabled(true);
                break;
            case 15:
                gm3 gm3Var = (gm3) ((fm3) obj).b;
                int i2 = gm3.O;
                gm3Var.c();
                break;
            case 16:
                gm3 gm3Var2 = (gm3) obj;
                gm3Var2.d = null;
                gm3Var2.e();
                break;
            case 17:
                on3 on3Var = (on3) obj;
                if (on3Var.J0 <= 0.0f && (cr1Var = on3Var.I0) != null && on3Var.K0 == animator) {
                    cr1Var.v0(on3Var.L0);
                    on3Var.I0 = null;
                    break;
                }
                break;
            case 18:
                zu3 zu3Var = (zu3) obj;
                zu3Var.R = false;
                zu3Var.d.setTranslationY(0.0f);
                zu3Var.d.setAlpha(0.0f);
                zu3Var.c();
                zu3Var.b0 = 0.0f;
                zu3Var.k();
                break;
            case 19:
                ((bw3) obj).a.H1 = false;
                break;
            case 20:
                super.onAnimationEnd(animator);
                ((qy3) obj).b = null;
                break;
            case 21:
                ((d24) obj).d0 = null;
                break;
            case 22:
                super.onAnimationEnd(animator);
                ((o14) obj).h = null;
                break;
            case 23:
                w24 w24Var = (w24) obj;
                if (w24Var.w == animator) {
                    w24Var.w = null;
                    break;
                }
                break;
            case 24:
                c94 c94Var = (c94) obj;
                xm8 xm8Var = c94Var.n;
                TextView textView = c94Var.h;
                nx8 nx8Var = c94Var.f;
                if (!c94Var.x) {
                    if (c94Var.w) {
                        nx8Var.setVisibility(4);
                    } else {
                        textView.setVisibility(4);
                    }
                    xm8Var.setVisibility(8);
                    break;
                } else {
                    nx8Var.setVisibility(4);
                    textView.setVisibility(4);
                    xm8Var.setVisibility(0);
                    break;
                }
            case 25:
                f94 f94Var = (f94) obj;
                if (!f94Var.r) {
                    f94Var.e.setVisibility(4);
                    break;
                } else {
                    f94Var.d.setVisibility(4);
                    break;
                }
            case 26:
                ea4 ea4Var = (ea4) obj;
                if (ea4Var.q0 == animator) {
                    ea4Var.q0 = null;
                    ea4Var.p0 = 1.0f;
                    ea4Var.A0 = false;
                    ea4Var.D0 = false;
                    ea4Var.w();
                    ea4Var.requestLayout();
                    ea4Var.invalidate();
                    break;
                }
                break;
            case 27:
                ((yw3) obj).run();
                break;
            case 28:
                ta4 ta4Var = (ta4) ((ma4) obj).d;
                ta4Var.K = -1;
                ta4Var.L = 1.0f;
                while (i < ta4Var.getChildCount()) {
                    ta4Var.getChildAt(i).setAlpha(1.0f);
                    ta4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                ta4Var.requestLayout();
                break;
            default:
                ta4 ta4Var2 = (ta4) obj;
                ta4Var2.K = -1;
                ta4Var2.L = 1.0f;
                ArrayList arrayList = ta4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((oa4) obj2).setAlpha(1.0f);
                }
                ta4Var2.requestLayout();
                break;
        }
    }

    public /* synthetic */ ve2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
