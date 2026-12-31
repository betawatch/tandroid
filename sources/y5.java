// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ KeyEvent.Callback e;

    public y5(a aVar, ArrayList arrayList, boolean z, boolean z2) {
        this.e = aVar;
        this.d = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ux1 ux1Var;
        hc2 hc2Var;
        ViewGroup viewGroup;
        n97 n97Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                kpa[] kpaVarArr = aVar.n;
                for (int i = 0; i < arrayList.size(); i++) {
                    View view = (View) arrayList.get(i);
                    if (z2) {
                        view.setVisibility(4);
                        view.setAlpha(0.0f);
                    } else {
                        view.setAlpha(1.0f);
                    }
                }
                if (z2 && !z) {
                    kpa kpaVar = kpaVarArr[0];
                    if (kpaVar != null) {
                        kpaVar.setVisibility(8);
                    }
                    kpa kpaVar2 = kpaVarArr[1];
                    if (kpaVar2 != null) {
                        kpaVar2.setVisibility(8);
                    }
                }
                wf0 wf0Var = aVar.f;
                if (wf0Var != null && !z2) {
                    wf0Var.setVisibility(8);
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                w97 w97Var = (w97) callback;
                s97 s97Var = w97Var.N;
                float f = z2 ? 1.0f : 0.0f;
                w97Var.H = f;
                w97Var.x = false;
                w97Var.y = false;
                w97Var.K.setAlpha(f);
                if (z2) {
                    w97Var.w = false;
                    w97Var.s = false;
                }
                ux1 ux1Var2 = w97Var.V;
                if (ux1Var2 != null) {
                    ux1Var2.setAlpha(1.0f);
                }
                gk4 gk4Var = w97Var.p0;
                if (gk4Var != null && !z2) {
                    gk4Var.W(false);
                }
                hc2 hc2Var2 = w97Var.y0;
                if (hc2Var2 != null) {
                    hc2Var2.setVisibility(0);
                }
                if (!w97Var.r) {
                    w97Var.o(false, 1.0f);
                }
                if (!z2 && (n97Var = w97Var.a0) != null) {
                    n97Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = w97Var.c0) != null) {
                    viewGroup.setAlpha(w97Var.H);
                }
                s97Var.invalidate();
                s97Var.setAlpha(w97Var.H);
                w97Var.I.invalidate();
                w97Var.J.invalidate();
                if (runnable != null) {
                    if (!z2 && (hc2Var = w97Var.y0) != null && hc2Var.isAttachedToWindow()) {
                        w97Var.y0.post(runnable);
                        break;
                    } else if (!z2 && (ux1Var = w97Var.V) != null && ux1Var.isAttachedToWindow()) {
                        w97Var.V.post(runnable);
                        break;
                    } else {
                        pm.h3(runnable);
                        break;
                    }
                }
                break;
        }
    }

    public y5(w97 w97Var, boolean z, boolean z2, Runnable runnable) {
        this.e = w97Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
