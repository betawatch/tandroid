// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class x5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ KeyEvent.Callback e;

    public x5(a aVar, ArrayList arrayList, boolean z, boolean z2) {
        this.e = aVar;
        this.d = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        vy1 vy1Var;
        ld2 ld2Var;
        ViewGroup viewGroup;
        ja7 ja7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                tra[] traVarArr = aVar.n;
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
                    tra traVar = traVarArr[0];
                    if (traVar != null) {
                        traVar.setVisibility(8);
                    }
                    tra traVar2 = traVarArr[1];
                    if (traVar2 != null) {
                        traVar2.setVisibility(8);
                    }
                }
                af0 af0Var = aVar.f;
                if (af0Var != null && !z2) {
                    af0Var.setVisibility(8);
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                sa7 sa7Var = (sa7) callback;
                oa7 oa7Var = sa7Var.K;
                float f = z2 ? 1.0f : 0.0f;
                sa7Var.E = f;
                sa7Var.x = false;
                sa7Var.y = false;
                sa7Var.H.setAlpha(f);
                if (z2) {
                    sa7Var.w = false;
                    sa7Var.s = false;
                }
                vy1 vy1Var2 = sa7Var.S;
                if (vy1Var2 != null) {
                    vy1Var2.setAlpha(1.0f);
                }
                pk4 pk4Var = sa7Var.m0;
                if (pk4Var != null && !z2) {
                    pk4Var.I(false);
                }
                ld2 ld2Var2 = sa7Var.v0;
                if (ld2Var2 != null) {
                    ld2Var2.setVisibility(0);
                }
                if (!sa7Var.r) {
                    sa7Var.o(false, 1.0f);
                }
                if (!z2 && (ja7Var = sa7Var.X) != null) {
                    ja7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = sa7Var.Z) != null) {
                    viewGroup.setAlpha(sa7Var.E);
                }
                oa7Var.invalidate();
                oa7Var.setAlpha(sa7Var.E);
                sa7Var.F.invalidate();
                sa7Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (ld2Var = sa7Var.v0) != null && ld2Var.isAttachedToWindow()) {
                        sa7Var.v0.post(runnable);
                        break;
                    } else if (!z2 && (vy1Var = sa7Var.S) != null && vy1Var.isAttachedToWindow()) {
                        sa7Var.S.post(runnable);
                        break;
                    } else {
                        ol.d3(runnable);
                        break;
                    }
                }
                break;
        }
    }

    public x5(sa7 sa7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = sa7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
