// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wsa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xsa b;

    public /* synthetic */ wsa(xsa xsaVar, byte b) {
        this.a = b;
        this.b = xsaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xsa xsaVar = this.b;
        switch (b) {
            case 0:
                xsaVar.o0 = false;
                break;
            case 1:
                xsaVar.o0 = false;
                break;
            case 2:
                xsaVar.T.setVisibility(4);
                break;
            case 3:
                xsaVar.D0 = xsaVar.C0;
                xsaVar.d(xsaVar.f0);
                break;
            case 4:
                kqa kqaVar = xsaVar.t0;
                xsaVar.D0 = xsaVar.C0;
                xsaVar.d(xsaVar.f0);
                swc[] swcVarArr = xsaVar.e;
                int i = 2 - xsaVar.C0;
                swcVarArr[i] = (swc) xsaVar.h0.f;
                oxa.m1(xsaVar.d[i].getImageReceiver(), swcVarArr[2 - xsaVar.C0].document, jq7.p2);
                wwc wwcVar = (wwc) xsaVar.i0.f;
                if (wwcVar != null) {
                    en l = en.l(yhf.w0, 7, wwcVar.document);
                    l.m = true;
                    l.t();
                }
                pm.r(kqaVar);
                pm.i3(kqaVar, 2500L);
                break;
            default:
                xsaVar.E0 = 1.0f;
                FrameLayout frameLayout = xsaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(xsaVar.E0);
                xsaVar.invalidate();
                break;
        }
    }
}
