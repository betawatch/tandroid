// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x32 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x32(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                View view = (View) this.c;
                view.setTranslationY(0.0f);
                if (view instanceof vf2) {
                    ((vf2) view).getTransitionParams().i = false;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                final n00 n00Var = (n00) obj3;
                s42 s42Var = (s42) obj4;
                if (s42Var.C2 == animator) {
                    y32 y32Var = s42Var.m1;
                    g42 g42Var = s42Var.K1;
                    Float valueOf = Float.valueOf(1.0f);
                    y32Var.getClass();
                    y32Var.a(g42Var, valueOf);
                    s42Var.l2.b(0.0f);
                    final float M = an.M(78.0f);
                    a8b a8bVar = new a8b(new lt4(M));
                    b8b b8bVar = new b8b(0.0f);
                    a8bVar.m = b8bVar;
                    b8bVar.a(0.75f);
                    a8bVar.m.b(500.0f);
                    a8bVar.b(new fz3() { // from class: v32
                        @Override // fz3
                        public final void a(a8b a8bVar2, float f, float f2) {
                            n00Var.o = f / M;
                            ((s42) x32.this.e).d.invalidate();
                        }
                    });
                    final pt0 pt0Var = (pt0) obj2;
                    final g42 g42Var2 = (g42) obj;
                    a8bVar.a(new ez3() { // from class: w32
                        @Override // ez3
                        public final void a(a8b a8bVar2, boolean z, float f, float f2) {
                            s42 s42Var2 = (s42) x32.this.e;
                            if (s42Var2.C2 != a8bVar2) {
                                return;
                            }
                            n00 n00Var2 = n00Var;
                            n00Var2.m = false;
                            n00Var2.o = 0.0f;
                            s42Var2.L1.setTranslationY(0.0f);
                            s42Var2.L1.u();
                            s42Var2.d.invalidate();
                            pt0Var.run();
                            g42Var2.setTranslationY(0.0f);
                            s42Var2.u1();
                        }
                    });
                    s42Var.C2 = a8bVar;
                    a8bVar.h();
                    break;
                }
                break;
            case 1:
                qo9 qo9Var = (qo9) obj3;
                xe2 xe2Var = (xe2) obj4;
                View view = (View) obj2;
                if (view instanceof vf2) {
                    ((vf2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (xe2Var.y.remove(qo9Var)) {
                    xe2Var.u(qo9Var);
                    xe2Var.G();
                    break;
                }
                break;
            case 2:
                ((qo9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                xn3 xn3Var = (xn3) obj4;
                cr3 cr3Var = (cr3) obj3;
                xn3Var.d(cr3Var.a);
                ArrayList arrayList = xn3Var.y;
                arrayList.remove(cr3Var.a);
                xn3Var.A();
                xn3Var.d(cr3Var.b);
                arrayList.remove(cr3Var.b);
                xn3Var.A();
                break;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                zp4 zp4Var = (zp4) obj4;
                qo9 qo9Var2 = (qo9) obj3;
                zp4Var.d(qo9Var2);
                zp4Var.A.remove(qo9Var2);
                zp4Var.G();
                break;
            case 4:
                Runnable runnable = (Runnable) obj;
                ProfileActivity profileActivity = (ProfileActivity) obj4;
                a aVar = (a) obj3;
                if (aVar != null) {
                    aVar.setSkipDrawChild(false);
                }
                t7 t7Var = (t7) obj2;
                if (t7Var != null) {
                    t7Var.setAlpha(1.0f);
                }
                if (profileActivity.fragmentView != null) {
                    profileActivity.i0.setProgressToExpand(0.0f);
                    profileActivity.a.setLayerType(0, null);
                    runnable.run();
                    if (profileActivity.M1 == 2) {
                        profileActivity.M1 = (byte) 1;
                        profileActivity.i0.setForegroundAlpha(1.0f);
                        profileActivity.b0.setVisibility(8);
                        profileActivity.r0.setAlpha(1.0f);
                        profileActivity.r0.L();
                        profileActivity.r0.setVisibility(0);
                    }
                    profileActivity.i5 = null;
                    profileActivity.j5 = 0.0f;
                    profileActivity.k5 = null;
                    profileActivity.c0.invalidate();
                    profileActivity.v5 = null;
                    profileActivity.u5 = null;
                    profileActivity.fragmentView.invalidate();
                    break;
                } else {
                    runnable.run();
                    break;
                }
            case 5:
                ((t0b) obj4).x1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((pza) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    break;
                }
                break;
            default:
                fre freVar = (fre) obj4;
                TextView[] textViewArr = freVar.a;
                View view4 = (View) obj3;
                view4.setVisibility(8);
                view4.setAlpha(1.0f);
                view4.setTranslationY(0.0f);
                view4.setScaleY(1.0f);
                view4.setScaleX(1.0f);
                View view5 = (View) obj2;
                view5.setAlpha(1.0f);
                view5.setTranslationY(0.0f);
                view5.setVisibility(0);
                view5.setScaleY(1.0f);
                view5.setScaleX(1.0f);
                Runnable runnable2 = (Runnable) obj;
                if (runnable2 != null) {
                    runnable2.run();
                }
                freVar.f = false;
                CharSequence charSequence = freVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        freVar.e(true);
                    } else {
                        textViewArr[1].setText(freVar.e);
                        freVar.a(textViewArr[0], textViewArr[1], new xpe(this, (byte) 6));
                    }
                    freVar.e = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
            case 2:
            case 3:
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

    private final void c(Animator animator) {
    }
}
