// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vr implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vr(Object obj, byte b) {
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
                gs gsVar = (gs) obj;
                if (!gsVar.getInternalPopup().a()) {
                    gsVar.f.m(xr.b(gsVar), xr.a(gsVar));
                }
                ViewTreeObserver viewTreeObserver = gsVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    wr.a(viewTreeObserver, this);
                    break;
                }
                break;
            case 1:
                ds dsVar = (ds) obj;
                gs gsVar2 = dsVar.a0;
                WeakHashMap weakHashMap = b3d.a;
                if (!gsVar2.isAttachedToWindow() || !gsVar2.getGlobalVisibleRect(dsVar.Y)) {
                    dsVar.dismiss();
                    break;
                } else {
                    dsVar.r();
                    dsVar.g();
                    break;
                }
                break;
            case 2:
                ig1 ig1Var = (ig1) obj;
                ArrayList arrayList = ig1Var.n;
                if (ig1Var.a() && arrayList.size() > 0 && !((hg1) arrayList.get(0)).a.R) {
                    View view = ig1Var.I;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (b2 < size) {
                            ((hg1) arrayList.get(b2)).a.g();
                            b2++;
                        }
                        break;
                    } else {
                        ig1Var.dismiss();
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
                w77 w77Var = (w77) obj;
                w77Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = w77Var.b0;
                if (hashSet != null && hashSet.size() != 0) {
                    m77 m77Var = new m77(w77Var, b2);
                    int firstVisiblePosition = w77Var.Y.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < w77Var.Y.getChildCount()) {
                        View childAt = w77Var.Y.getChildAt(i);
                        if (w77Var.b0.contains((e97) w77Var.Z.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(w77Var.C0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(m77Var);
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
                    w77Var.j(true);
                    break;
                }
            case 5:
                qa8 qa8Var = (qa8) obj;
                qa8Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = qa8Var.e.getCurrentItem();
                qa8Var.h = currentItem;
                qa8Var.d(currentItem, 0);
                break;
            default:
                f9b f9bVar = (f9b) obj;
                tf7 tf7Var = f9bVar.n;
                if (f9bVar.a() && !tf7Var.R) {
                    View view2 = f9bVar.y;
                    if (view2 != null && view2.isShown()) {
                        tf7Var.g();
                        break;
                    } else {
                        f9bVar.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
