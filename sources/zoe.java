// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zoe extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jpe b;

    public /* synthetic */ zoe(jpe jpeVar, byte b) {
        this.a = b;
        this.b = jpeVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        gn gnVar;
        gn gnVar2;
        byte b = this.a;
        jpe jpeVar = this.b;
        switch (b) {
            case 0:
                jpeVar.l1 = null;
                jpeVar.i1 = 1.0f;
                jpeVar.b1 = 0.0f;
                jpeVar.c1 = 0.0f;
                jpeVar.s.invalidate();
                break;
            case 1:
                dqe.d().a.setAlpha(1.0f);
                an.i3(new u6e(this, (byte) 28), 200L);
                break;
            case 2:
                jpeVar.O0.e();
                jpeVar.c0.setCornerRadius(-1.0f);
                jpeVar.H0 = false;
                jpeVar.c0.f0 = false;
                jpeVar.t0 = jpeVar.s0;
                jpeVar.y();
                break;
            case 3:
                for (vg0 vg0Var : jpeVar.Z) {
                    pn pnVar = vg0Var.e;
                    if (pnVar != null && (gnVar = pnVar.k) != null) {
                        gnVar.x0 = true;
                        gnVar.v0(false);
                    }
                }
                break;
            case 4:
                jpeVar.s();
                for (vg0 vg0Var2 : jpeVar.Z) {
                    pn pnVar2 = vg0Var2.e;
                    if (pnVar2 != null && (gnVar2 = pnVar2.k) != null) {
                        gnVar2.x0 = false;
                        gnVar2.w0();
                    }
                }
                jpeVar.V.setVisibility(8);
                break;
            case 5:
                jpeVar.I.setText(oo6.M0(2131742935, null));
                jpeVar.I.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (jpeVar.d0.getTag() == null) {
                    jpeVar.d0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                jpeVar.c0.setTranslationX(0.0f);
                jpeVar.c0.setTranslationY(0.0f);
                jpeVar.c0.setScaleY(1.0f);
                jpeVar.c0.setScaleX(1.0f);
                jpeVar.c0.setVisibility(8);
                break;
            case 8:
                jpeVar.H.setVisibility(8);
                break;
            default:
                jpeVar.i0.setVisibility(8);
                break;
        }
    }
}
