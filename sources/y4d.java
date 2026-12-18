// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class y4d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i5d b;

    public /* synthetic */ y4d(i5d i5dVar, byte b) {
        this.a = b;
        this.b = i5dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        im imVar;
        im imVar2;
        byte b = this.a;
        i5d i5dVar = this.b;
        switch (b) {
            case 0:
                i5dVar.l1 = null;
                i5dVar.i1 = 1.0f;
                i5dVar.b1 = 0.0f;
                i5dVar.c1 = 0.0f;
                i5dVar.s.invalidate();
                break;
            case 1:
                a6d.d().a.setAlpha(1.0f);
                cm.g3(new noc(this, (byte) 25), 200L);
                break;
            case 2:
                i5dVar.O0.e();
                i5dVar.c0.setCornerRadius(-1.0f);
                i5dVar.H0 = false;
                i5dVar.c0.f0 = false;
                i5dVar.t0 = i5dVar.s0;
                i5dVar.y();
                break;
            case 3:
                for (xf0 xf0Var : i5dVar.Z) {
                    rm rmVar = xf0Var.e;
                    if (rmVar != null && (imVar = rmVar.k) != null) {
                        imVar.x0 = true;
                        imVar.v0(false);
                    }
                }
                break;
            case 4:
                i5dVar.s();
                for (xf0 xf0Var2 : i5dVar.Z) {
                    rm rmVar2 = xf0Var2.e;
                    if (rmVar2 != null && (imVar2 = rmVar2.k) != null) {
                        imVar2.x0 = false;
                        imVar2.w0();
                    }
                }
                i5dVar.V.setVisibility(8);
                break;
            case 5:
                i5dVar.I.setText(on6.M0(2131743008, null));
                i5dVar.I.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (i5dVar.d0.getTag() == null) {
                    i5dVar.d0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                i5dVar.c0.setTranslationX(0.0f);
                i5dVar.c0.setTranslationY(0.0f);
                i5dVar.c0.setScaleY(1.0f);
                i5dVar.c0.setScaleX(1.0f);
                i5dVar.c0.setVisibility(8);
                break;
            case 8:
                i5dVar.H.setVisibility(8);
                break;
            default:
                i5dVar.i0.setVisibility(8);
                break;
        }
    }
}
