// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                WeakHashMap weakHashMap = m4d.a;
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
                kg1 kg1Var = (kg1) obj;
                ArrayList arrayList = kg1Var.n;
                if (kg1Var.a() && arrayList.size() > 0 && !((jg1) arrayList.get(0)).a.R) {
                    View view = kg1Var.I;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (b2 < size) {
                            ((jg1) arrayList.get(b2)).a.g();
                            b2++;
                        }
                        break;
                    } else {
                        kg1Var.dismiss();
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
                l87 l87Var = (l87) obj;
                l87Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = l87Var.b0;
                if (hashSet != null && hashSet.size() != 0) {
                    b87 b87Var = new b87(l87Var, b2);
                    int firstVisiblePosition = l87Var.Y.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < l87Var.Y.getChildCount()) {
                        View childAt = l87Var.Y.getChildAt(i);
                        if (l87Var.b0.contains((t97) l87Var.Z.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(l87Var.C0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(b87Var);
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
                    l87Var.j(true);
                    break;
                }
            case 5:
                pb8 pb8Var = (pb8) obj;
                pb8Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = pb8Var.e.getCurrentItem();
                pb8Var.h = currentItem;
                pb8Var.d(currentItem, 0);
                break;
            default:
                eab eabVar = (eab) obj;
                ig7 ig7Var = eabVar.n;
                if (eabVar.a() && !ig7Var.R) {
                    View view2 = eabVar.y;
                    if (view2 != null && view2.isShown()) {
                        ig7Var.g();
                        break;
                    } else {
                        eabVar.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
