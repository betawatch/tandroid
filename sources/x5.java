// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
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
        va7 va7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                gta[] gtaVarArr = aVar.n;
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
                    gta gtaVar = gtaVarArr[0];
                    if (gtaVar != null) {
                        gtaVar.setVisibility(8);
                    }
                    gta gtaVar2 = gtaVarArr[1];
                    if (gtaVar2 != null) {
                        gtaVar2.setVisibility(8);
                    }
                }
                bf0 bf0Var = aVar.f;
                if (bf0Var != null && !z2) {
                    bf0Var.setVisibility(8);
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                eb7 eb7Var = (eb7) callback;
                ab7 ab7Var = eb7Var.K;
                float f = z2 ? 1.0f : 0.0f;
                eb7Var.E = f;
                eb7Var.x = false;
                eb7Var.y = false;
                eb7Var.H.setAlpha(f);
                if (z2) {
                    eb7Var.w = false;
                    eb7Var.s = false;
                }
                vy1 vy1Var2 = eb7Var.S;
                if (vy1Var2 != null) {
                    vy1Var2.setAlpha(1.0f);
                }
                bl4 bl4Var = eb7Var.m0;
                if (bl4Var != null && !z2) {
                    bl4Var.I(false);
                }
                ld2 ld2Var2 = eb7Var.v0;
                if (ld2Var2 != null) {
                    ld2Var2.setVisibility(0);
                }
                if (!eb7Var.r) {
                    eb7Var.o(false, 1.0f);
                }
                if (!z2 && (va7Var = eb7Var.X) != null) {
                    va7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = eb7Var.Z) != null) {
                    viewGroup.setAlpha(eb7Var.E);
                }
                ab7Var.invalidate();
                ab7Var.setAlpha(eb7Var.E);
                eb7Var.F.invalidate();
                eb7Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (ld2Var = eb7Var.v0) != null && ld2Var.isAttachedToWindow()) {
                        eb7Var.v0.post(runnable);
                        break;
                    } else if (!z2 && (vy1Var = eb7Var.S) != null && vy1Var.isAttachedToWindow()) {
                        eb7Var.S.post(runnable);
                        break;
                    } else {
                        pl.e3(runnable);
                        break;
                    }
                }
                break;
        }
    }

    public x5(eb7 eb7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = eb7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
