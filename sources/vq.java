// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vq implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        byte b2 = 0;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                gr grVar = (gr) obj;
                if (!grVar.getInternalPopup().a()) {
                    grVar.f.l(xq.b(grVar), xq.a(grVar));
                }
                ViewTreeObserver viewTreeObserver = grVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    wq.a(viewTreeObserver, this);
                    break;
                }
                break;
            case 1:
                dr drVar = (dr) obj;
                gr grVar2 = drVar.a0;
                WeakHashMap weakHashMap = c2d.a;
                if (!grVar2.isAttachedToWindow() || !grVar2.getGlobalVisibleRect(drVar.Y)) {
                    drVar.dismiss();
                    break;
                } else {
                    drVar.r();
                    drVar.g();
                    break;
                }
                break;
            case 2:
                kf1 kf1Var = (kf1) obj;
                ArrayList arrayList = kf1Var.n;
                if (kf1Var.a() && arrayList.size() > 0 && !((jf1) arrayList.get(0)).a.R) {
                    View view = kf1Var.I;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (b2 < size) {
                            ((jf1) arrayList.get(b2)).a.g();
                            b2++;
                        }
                        break;
                    } else {
                        kf1Var.dismiss();
                        break;
                    }
                }
                break;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                externalActionActivity.f();
                ActionBarLayout actionBarLayout = externalActionActivity.c;
                if (actionBarLayout != null) {
                    actionBarLayout.getView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    break;
                }
                break;
            case 4:
                a77 a77Var = (a77) obj;
                a77Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = a77Var.b0;
                if (hashSet != null && hashSet.size() != 0) {
                    q67 q67Var = new q67(a77Var, b2);
                    int firstVisiblePosition = a77Var.Y.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < a77Var.Y.getChildCount()) {
                        View childAt = a77Var.Y.getChildAt(i);
                        if (a77Var.b0.contains((h87) a77Var.Z.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(a77Var.C0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(q67Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                        z = z;
                    }
                    break;
                } else {
                    a77Var.j(true);
                    break;
                }
            case 5:
                aa8 aa8Var = (aa8) obj;
                aa8Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = aa8Var.e.getCurrentItem();
                aa8Var.h = currentItem;
                aa8Var.d(currentItem, 0);
                break;
            default:
                i8b i8bVar = (i8b) obj;
                ve7 ve7Var = i8bVar.n;
                if (i8bVar.a() && !ve7Var.R) {
                    View view2 = i8bVar.y;
                    if (view2 != null && view2.isShown()) {
                        ve7Var.g();
                        break;
                    } else {
                        i8bVar.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
