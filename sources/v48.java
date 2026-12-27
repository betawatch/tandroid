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
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.t;
import org.telegram.ui.u;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
            case 14:
                ((PhotoViewer) ((ag8) obj).c).E2 = null;
                break;
            case 24:
                ((sy8) obj).p1 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    break;
                }
                break;
            case 1:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                break;
            case 2:
                db8 db8Var = (db8) obj;
                if (animator == db8Var.r) {
                    db8Var.f = db8Var.h;
                    db8Var.h = -1;
                    db8Var.r = null;
                    break;
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                qc8 qc8Var = (qc8) obj;
                ImageView imageView = qc8Var.c;
                qc8Var.c = qc8Var.d;
                qc8Var.d = imageView;
                imageView.bringToFront();
                qc8Var.d.setVisibility(8);
                qc8Var.h = null;
                break;
            case 4:
                ve8 ve8Var = (ve8) obj;
                ve8Var.W = null;
                ve8Var.r.setText("");
                qe8 qe8Var = ve8Var.s;
                int i = qe8.n;
                qe8Var.b(false);
                ve8Var.setVisibility(8);
                ve8Var.e0 = 0.0f;
                ve8Var.h(0.0f);
                ve8Var.setAlpha(0.0f);
                ve8Var.j();
                break;
            case 5:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    break;
                }
                break;
            case 6:
                qe8 qe8Var2 = (qe8) ((yh0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) qe8Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qe8Var2.e = null;
                    break;
                }
                break;
            case 7:
                xj8 xj8Var = (xj8) obj;
                dk1 dk1Var = xj8Var.b0;
                if (dk1Var != null) {
                    if (dk1Var.getParent() != null) {
                        ((ViewGroup) xj8Var.b0.getParent()).removeView(xj8Var.b0);
                    }
                    xj8Var.b0 = null;
                }
                xj8Var.d0 = null;
                super.onAnimationEnd(animator);
                break;
            case 8:
                yk8 yk8Var = (yk8) obj;
                fm8 fm8Var = yk8Var.E9;
                fm8Var.invalidate();
                yk8Var.setAnimatedTop(0);
                fm8Var.z2 = true;
                View view = yk8Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    yk8Var.y2.setTranslationY(((1.0f - yk8Var.getTopViewEnterProgress()) * yk8Var.y2.getLayoutParams().height) + yk8Var.L2);
                }
                fm8Var.I1 = null;
                break;
            case 9:
                TextView[] textViewArr = ((cm8) obj).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                break;
            case 10:
                un8 un8Var = (un8) obj;
                if (animator.equals(un8Var.n)) {
                    un8Var.n = null;
                    break;
                }
                break;
            case 11:
                do8 do8Var = (do8) ((mj7) obj).b;
                if (animator.equals(do8Var.d)) {
                    do8Var.d = null;
                    break;
                }
                break;
            case 12:
                an.i3(((do8) obj).e, 1000L);
                break;
            case 13:
                hp8 hp8Var = (hp8) obj;
                jp8 jp8Var = hp8Var.h0;
                jp8Var.r = null;
                boolean z = jp8Var.x;
                ip8[] ip8VarArr = jp8Var.n;
                if (z) {
                    ip8VarArr[1].setVisibility(8);
                } else {
                    ip8 ip8Var = ip8VarArr[0];
                    ip8VarArr[0] = ip8VarArr[1];
                    ip8VarArr[1] = ip8Var;
                    ip8Var.setVisibility(8);
                    jp8Var.e = jp8Var.n[0].e == jp8Var.h.getFirstTabId();
                    jp8Var.h.j(1.0f, jp8Var.n[0].e);
                }
                jp8Var.s = false;
                hp8Var.c0 = false;
                hp8Var.b0 = false;
                aVar = ((e) jp8Var).actionBar;
                aVar.setEnabled(true);
                jp8Var.h.setEnabled(true);
                break;
            case 14:
                PhotoViewer photoViewer = (PhotoViewer) ((ag8) obj).c;
                if (photoViewer.E2 != null) {
                    vo8 vo8Var = new vo8(this, (byte) 5);
                    photoViewer.L2 = vo8Var;
                    an.i3(vo8Var, 860L);
                    break;
                }
                break;
            case 15:
                t tVar = (t) obj;
                PhotoViewer photoViewer2 = tVar.b;
                t83 t83Var = photoViewer2.G1.b;
                t83Var.q();
                CropAreaView cropAreaView = t83Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.G1.b.N = true;
                photoViewer2.r6 = null;
                photoViewer2.w4 = tVar.a;
                photoViewer2.d0().P.b(photoViewer2.w4 != 0);
                ia6 ia6Var = photoViewer2.O1;
                if (ia6Var != null) {
                    ia6Var.b(photoViewer2.w4 != 3);
                }
                if (photoViewer2.w4 != 3) {
                    photoViewer2.b6 = 0.0f;
                }
                photoViewer2.q6 = -1;
                photoViewer2.g6 = 1.0f;
                photoViewer2.c6 = 1.0f;
                photoViewer2.e6 = 0.0f;
                photoViewer2.f6 = 0.0f;
                photoViewer2.J2(1.0f);
                photoViewer2.x2 = true;
                photoViewer2.i0.invalidate();
                break;
            case 16:
                u uVar = (u) obj;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.M1.m0.setVisibility(0);
                photoViewer3.r6 = null;
                photoViewer3.w4 = uVar.a;
                photoViewer3.d0().P.b(photoViewer3.w4 != 0);
                ia6 ia6Var2 = photoViewer3.O1;
                if (ia6Var2 != null) {
                    ia6Var2.b(photoViewer3.w4 != 3);
                }
                if (photoViewer3.w4 != 3) {
                    photoViewer3.b6 = 0.0f;
                }
                photoViewer3.q6 = -1;
                photoViewer3.g6 = 1.0f;
                photoViewer3.c6 = 1.0f;
                photoViewer3.e6 = 0.0f;
                photoViewer3.f6 = 0.0f;
                photoViewer3.J2(1.0f);
                photoViewer3.x2 = true;
                photoViewer3.i0.invalidate();
                break;
            case 17:
                ((PhotoViewer) ((cs8) obj).t0).B3[0].setTag(null);
                break;
            case 18:
                ((ds8) obj).d.X1.n0 = 1.0f;
                break;
            case 19:
                PhotoViewer photoViewer4 = ((ds8) obj).d;
                photoViewer4.X1.setVisibility(4);
                photoViewer4.X1.n0 = 1.0f;
                break;
            case 20:
                an.h3(new vo8(this, (byte) 7));
                break;
            case 21:
                PhotoViewer photoViewer5 = ((yr8) obj).c;
                if (animator.equals(photoViewer5.e8)) {
                    photoViewer5.e8 = null;
                    break;
                }
                break;
            case 22:
                xs8 xs8Var = (xs8) obj;
                if (xs8Var.e == animator) {
                    xs8Var.c[1].setVisibility(8);
                    xs8Var.e = null;
                    break;
                }
                break;
            case 23:
                yt8 yt8Var = (yt8) obj;
                if (yt8Var.C != null) {
                    yt8Var.C = null;
                    yt8Var.c();
                    break;
                }
                break;
            case 24:
                break;
            case 25:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                Runnable runnable = popupNotificationActivity.c0;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.c0 = null;
                    break;
                }
                break;
            case 26:
                dz8 dz8Var = (dz8) obj;
                dz8Var.f = false;
                dz8Var.J = null;
                break;
            case 27:
                n09 n09Var = (n09) obj;
                n09Var.x = n09Var.w ? 1.0f : 0.0f;
                n09Var.e();
                break;
            case 28:
                super.onAnimationEnd(animator);
                ((i29) obj).x = null;
                break;
            default:
                super.onAnimationEnd(animator);
                z39 z39Var = (z39) obj;
                if (z39Var.getParent() != null) {
                    ((ViewGroup) z39Var.getParent()).removeView(z39Var);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 15:
                PhotoViewer photoViewer = ((t) this.b).b;
                photoViewer.Y0.setVisibility(0);
                photoViewer.G1.setVisibility(0);
                break;
            case 16:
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
