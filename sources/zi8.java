// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zi8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public zi8(pb9 pb9Var, kn4 kn4Var, zc9 zc9Var) {
        this.a = (byte) 7;
        this.c = pb9Var;
        this.b = kn4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((dpc) this.b).a();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        byte b2 = 21;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((aj8) obj).h = null;
                ((Runnable) obj2).run();
                break;
            case 1:
                ((cq8) obj).r1 = false;
                ((qp8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                break;
            case 2:
                pq8 pq8Var = (pq8) obj;
                pq8Var.y2 = false;
                pq8Var.x2 = 1.0f;
                pq8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, ds7.d4);
                    ofInt.addUpdateListener(new sk(this, drawable, b2));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                break;
            case 3:
                xq8 xq8Var = (xq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = xq8Var.n;
                ((uq8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != xq8Var.e) {
                        childAt.setTranslationY(0.0f);
                    }
                }
                break;
            case 4:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i2 = ProfileStoriesView.t0;
                    if (lka.o() > 0) {
                        ol.X3(profileStoriesView);
                        ol.e3(new qj8(profileStoriesView, b2), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                break;
            case 5:
                b99 b99Var = (b99) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    b99Var.t0.b(b99Var.A0, false);
                }
                b99Var.setRotationY(0.0f);
                b99Var.B0 = 1.0f;
                break;
            case 6:
                mb9 mb9Var = (mb9) obj;
                d07 d07Var = mb9Var.e;
                if (((ValueAnimator) d07Var.h) != null) {
                    ((lc9) d07Var.e).W1 = false;
                    ArrayList arrayList = mb9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof jo5) {
                            ((jo5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((u86) d07Var.f).getClass();
                        zc9.w0(view);
                        ((lc9) d07Var.e).removeView(view);
                        x3f x3fVar = (x3f) d07Var.r;
                        if (x3fVar != null) {
                            x3fVar.d(view);
                        }
                    }
                    ((lc9) d07Var.e).setScrollEnabled(true);
                    ((lc9) d07Var.e).setVerticalScrollBarEnabled(true);
                    boolean z = d21.a;
                    int childCount = ((lc9) d07Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((lc9) d07Var.e).getChildAt(i4);
                        if (childAt2 instanceof jo5) {
                            ((jo5) childAt2).b(false, false);
                        }
                        childAt2.setTranslationY(0.0f);
                    }
                    ArrayList arrayList2 = (ArrayList) obj2;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj4 = arrayList2.get(i5);
                        i5++;
                        View view2 = (View) obj4;
                        if (view2 instanceof jo5) {
                            ((jo5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    nb9 nb9Var = mb9Var.d;
                    if (nb9Var != null) {
                        nb9Var.E();
                    }
                    x3f x3fVar2 = (x3f) d07Var.r;
                    if (x3fVar2 != null) {
                        x3fVar2.a();
                    }
                    ((SparseArray) d07Var.s).clear();
                    d07Var.h = null;
                    break;
                }
                break;
            case 7:
                kn4 kn4Var = (kn4) obj2;
                kn4Var.setAlpha(1.0f);
                zc9.w0(kn4Var);
                pb9 pb9Var = (pb9) obj;
                pb9Var.c.remove(kn4Var);
                pb9Var.a.removeView(kn4Var);
                break;
            case 8:
                super.onAnimationEnd(animator);
                pb9 pb9Var2 = (pb9) ((z42) obj).d;
                pb9Var2.g.remove((AnimatorSet) obj2);
                if (pb9Var2.g.isEmpty()) {
                    pb9Var2.b.clear();
                    pb9Var2.d = true;
                    pb9Var2.a.invalidate();
                    break;
                }
                break;
            case 9:
                gm9 gm9Var = (gm9) obj;
                gm9Var.F = false;
                gm9Var.w.setAlpha(1.0f);
                gm9Var.w.p2.setVisibility(0);
                gm9Var.y.s(ol.M(22.0f));
                gm9Var.y.setAlpha(ds7.d4);
                ob2 ob2Var = gm9Var.s;
                ob2Var.e = true;
                ob2Var.invalidate();
                ((Runnable) obj2).run();
                break;
            case 10:
                mq9 mq9Var = (mq9) obj;
                mq9Var.b = true;
                mq9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 11:
                jk3 jk3Var = (jk3) obj;
                if (jk3Var.h != null) {
                    jk3Var.h = null;
                    jk3Var.n.e();
                    ((qk3) obj2).onTransitionAnimationEnd(true, false);
                    jk3Var.e = 1.0f;
                    jk3Var.g();
                    jk3Var.d(false);
                    break;
                }
                break;
            case 12:
                wc1 wc1Var = (wc1) obj;
                ((yu9) obj2).setDraw(true);
                if (wc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) wc1Var.getParent()).removeView(wc1Var);
                    break;
                }
                break;
            case 13:
                hi8 hi8Var = (hi8) obj2;
                if (hi8Var != null) {
                    hi8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                ol.d3(new e1a(this, (byte) 5));
                break;
            case 14:
                ((m6a) obj2).run();
                x6a x6aVar = (x6a) obj;
                m5a m5aVar = x6aVar.Y0;
                if (m5aVar != null) {
                    m5aVar.dismiss();
                    x6aVar.Y0 = null;
                    break;
                }
                break;
            case 15:
                k8a k8aVar = (k8a) obj;
                k8aVar.removeView((tg5) obj2);
                k8aVar.h.clear();
                k8aVar.b = null;
                k8aVar.c = false;
                ((l8a) k8aVar.n).b.setAllowDrawCursor(true);
                break;
            case 16:
                mda mdaVar = (mda) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(mdaVar.B);
                } catch (Exception unused) {
                }
                jca jcaVar = mdaVar.C;
                if (jcaVar != null) {
                    ol.r(jcaVar);
                    break;
                }
                break;
            case 17:
                o9b o9bVar = (o9b) obj;
                o9bVar.b = 0.0f;
                o9bVar.invalidate();
                ((g0a) obj2).invalidate();
                break;
            case 18:
                k8a k8aVar2 = (k8a) obj;
                k8aVar2.removeView((tg5) obj2);
                k8aVar2.h.clear();
                k8aVar2.b = null;
                k8aVar2.c = false;
                ofb ofbVar = (ofb) k8aVar2.n;
                ofbVar.b.setAllowDrawCursor(true);
                cfb cfbVar = ofbVar.h;
                if (cfbVar != null) {
                    cfbVar.run();
                }
                if (ofbVar.M) {
                    ofbVar.fullScroll(ds7.N1);
                    ofbVar.M = false;
                    break;
                }
                break;
            case 19:
                flb flbVar = (flb) obj;
                flbVar.b.remove((elb) obj2);
                flbVar.i();
                break;
            case 20:
                cic cicVar = (cic) obj;
                cicVar.removeView((tg5) obj2);
                cicVar.e = null;
                cicVar.a = null;
                cicVar.b = false;
                UsersSelectActivity usersSelectActivity = cicVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    break;
                }
                break;
            case 21:
                ((dpc) obj2).c();
                break;
            case 22:
                ((Runnable) obj2).run();
                pqc pqcVar = (pqc) obj;
                pqcVar.f0.setScaleX(1.15f);
                pqcVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pqcVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = ol.M(10.0f);
                marginLayoutParams.rightMargin = ol.M(10.0f);
                pqcVar.f0.setVisibility(8);
                break;
            case 23:
                TextView textView = ((gtc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                break;
            case 24:
                ((gtc) obj).removeView((ftc) obj2);
                break;
            default:
                o8d o8dVar = (o8d) obj2;
                o8dVar.a.d(1.0f);
                k8d.e((View) obj, o8dVar);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 21:
                ((dpc) this.b).b();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ zi8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ zi8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
