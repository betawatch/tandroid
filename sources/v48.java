// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.t;
import org.telegram.ui.u;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v48 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v48(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                ((PhotoViewer) ((qj8) obj).c).B2 = null;
                break;
            case 21:
                ((wq8) obj).m1 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        switch (this.a) {
            case 0:
                super.onAnimationEnd(animator);
                w48 w48Var = (w48) this.b;
                ImageView imageView = w48Var.c;
                w48Var.c = w48Var.d;
                w48Var.d = imageView;
                imageView.bringToFront();
                w48Var.d.setVisibility(8);
                w48Var.h = null;
                break;
            case 1:
                b78 b78Var = (b78) this.b;
                b78Var.T = null;
                b78Var.r.setText("");
                w68 w68Var = b78Var.s;
                int i = w68.n;
                w68Var.b(false);
                b78Var.setVisibility(8);
                b78Var.b0 = 0.0f;
                b78Var.h(0.0f);
                b78Var.setAlpha(0.0f);
                b78Var.j();
                break;
            case 2:
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.start();
                    break;
                }
                break;
            case 3:
                w68 w68Var2 = (w68) ((og0) this.b).c;
                AnimatorSet animatorSet2 = (AnimatorSet) w68Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    w68Var2.e = null;
                    break;
                }
                break;
            case 4:
                bc8 bc8Var = (bc8) this.b;
                ri1 ri1Var = bc8Var.Y;
                if (ri1Var != null) {
                    if (ri1Var.getParent() != null) {
                        ((ViewGroup) bc8Var.Y.getParent()).removeView(bc8Var.Y);
                    }
                    bc8Var.Y = null;
                }
                bc8Var.a0 = null;
                super.onAnimationEnd(animator);
                break;
            case 5:
                bd8 bd8Var = (bd8) this.b;
                ie8 ie8Var = bd8Var.b8;
                ie8Var.invalidate();
                bd8Var.setAnimatedTop(0);
                ie8Var.v2 = true;
                View view = bd8Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    bd8Var.v2.setTranslationY(((1.0f - bd8Var.getTopViewEnterProgress()) * bd8Var.v2.getLayoutParams().height) + bd8Var.I2);
                }
                ie8Var.E1 = null;
                break;
            case 6:
                TextView[] textViewArr = ((fe8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                break;
            case 7:
                xf8 xf8Var = (xf8) this.b;
                if (animator.equals(xf8Var.n)) {
                    xf8Var.n = null;
                    break;
                }
                break;
            case 8:
                hg8 hg8Var = (hg8) ((va7) this.b).b;
                if (animator.equals(hg8Var.d)) {
                    hg8Var.d = null;
                    break;
                }
                break;
            case 9:
                bm.g3(((hg8) this.b).e, 1000L);
                break;
            case 10:
                kh8 kh8Var = (kh8) this.b;
                mh8 mh8Var = kh8Var.d0;
                mh8Var.r = null;
                boolean z = mh8Var.x;
                lh8[] lh8VarArr = mh8Var.n;
                if (z) {
                    lh8VarArr[1].setVisibility(8);
                } else {
                    lh8 lh8Var = lh8VarArr[0];
                    lh8VarArr[0] = lh8VarArr[1];
                    lh8VarArr[1] = lh8Var;
                    lh8Var.setVisibility(8);
                    mh8Var.e = mh8Var.n[0].e == mh8Var.h.getFirstTabId();
                    mh8Var.h.i(1.0f, mh8Var.n[0].e);
                }
                mh8Var.s = false;
                kh8Var.V = false;
                kh8Var.U = false;
                aVar = ((e) mh8Var).actionBar;
                aVar.setEnabled(true);
                mh8Var.h.setEnabled(true);
                break;
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) ((qj8) this.b).c;
                if (photoViewer.B2 != null) {
                    o28 o28Var = new o28(this, (byte) 27);
                    photoViewer.I2 = o28Var;
                    bm.g3(o28Var, 860L);
                    break;
                }
                break;
            case 12:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                k63 k63Var = photoViewer2.D1.b;
                k63Var.q();
                CropAreaView cropAreaView = k63Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                photoViewer2.d0().M.b(photoViewer2.t4 != 0);
                h36 h36Var = photoViewer2.L1;
                if (h36Var != null) {
                    h36Var.b(photoViewer2.t4 != 3);
                }
                if (photoViewer2.t4 != 3) {
                    photoViewer2.Y5 = 0.0f;
                }
                photoViewer2.n6 = -1;
                photoViewer2.d6 = 1.0f;
                photoViewer2.Z5 = 1.0f;
                photoViewer2.b6 = 0.0f;
                photoViewer2.c6 = 0.0f;
                photoViewer2.I2(1.0f);
                photoViewer2.u2 = true;
                photoViewer2.f0.invalidate();
                break;
            case 13:
                u uVar = (u) this.b;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.J1.j0.setVisibility(0);
                photoViewer3.o6 = null;
                photoViewer3.t4 = uVar.a;
                photoViewer3.d0().M.b(photoViewer3.t4 != 0);
                h36 h36Var2 = photoViewer3.L1;
                if (h36Var2 != null) {
                    h36Var2.b(photoViewer3.t4 != 3);
                }
                if (photoViewer3.t4 != 3) {
                    photoViewer3.Y5 = 0.0f;
                }
                photoViewer3.n6 = -1;
                photoViewer3.d6 = 1.0f;
                photoViewer3.Z5 = 1.0f;
                photoViewer3.b6 = 0.0f;
                photoViewer3.c6 = 0.0f;
                photoViewer3.I2(1.0f);
                photoViewer3.u2 = true;
                photoViewer3.f0.invalidate();
                break;
            case 14:
                ((PhotoViewer) ((fk8) this.b).q0).y3[0].setTag(null);
                break;
            case 15:
                ((gk8) this.b).d.U1.k0 = 1.0f;
                break;
            case 16:
                PhotoViewer photoViewer4 = ((gk8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                break;
            case 17:
                bm.f3(new o28(this, (byte) 29));
                break;
            case 18:
                PhotoViewer photoViewer5 = ((bk8) this.b).c;
                if (animator.equals(photoViewer5.b8)) {
                    photoViewer5.b8 = null;
                    break;
                }
                break;
            case 19:
                cl8 cl8Var = (cl8) this.b;
                if (cl8Var.e == animator) {
                    cl8Var.c[1].setVisibility(8);
                    cl8Var.e = null;
                    break;
                }
                break;
            case 20:
                em8 em8Var = (em8) this.b;
                if (em8Var.C != null) {
                    em8Var.C = null;
                    em8Var.c();
                    break;
                }
                break;
            case 21:
                break;
            case 22:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                Runnable runnable = popupNotificationActivity.Z;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.Z = null;
                    break;
                }
                break;
            case 23:
                hr8 hr8Var = (hr8) this.b;
                hr8Var.f = false;
                hr8Var.G = null;
                break;
            case 24:
                ps8 ps8Var = (ps8) this.b;
                ps8Var.s = ps8Var.r ? 1.0f : 0.0f;
                ps8Var.e();
                break;
            case 25:
                super.onAnimationEnd(animator);
                ((ku8) this.b).x = null;
                break;
            case 26:
                super.onAnimationEnd(animator);
                bw8 bw8Var = (bw8) this.b;
                if (bw8Var.getParent() != null) {
                    ((ViewGroup) bw8Var.getParent()).removeView(bw8Var);
                    break;
                }
                break;
            case 27:
                ysc yscVar = (ysc) this.b;
                if (!yscVar.a) {
                    yscVar.W.w.T = true;
                    yscVar.W.w.invalidate();
                    break;
                }
                break;
            case 28:
                ((ry8) this.b).b.m6 = null;
                break;
            default:
                e09 e09Var = (e09) this.b;
                if (!e09Var.F) {
                    e09Var.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                PhotoViewer photoViewer = ((t) obj).b;
                photoViewer.V0.setVisibility(0);
                photoViewer.D1.setVisibility(0);
                break;
            case 13:
                break;
            case 29:
                ((e09) obj).setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
