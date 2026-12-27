// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        o02 o02Var;
        vf2 vf2Var;
        ViewGroup viewGroup;
        yi7 yi7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                j4b[] j4bVarArr = aVar.n;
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
                    j4b j4bVar = j4bVarArr[0];
                    if (j4bVar != null) {
                        j4bVar.setVisibility(8);
                    }
                    j4b j4bVar2 = j4bVarArr[1];
                    if (j4bVar2 != null) {
                        j4bVar2.setVisibility(8);
                    }
                }
                vg0 vg0Var = aVar.f;
                if (vg0Var != null && !z2) {
                    vg0Var.setVisibility(8);
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                hj7 hj7Var = (hj7) callback;
                dj7 dj7Var = hj7Var.N;
                float f = z2 ? 1.0f : 0.0f;
                hj7Var.H = f;
                hj7Var.x = false;
                hj7Var.y = false;
                hj7Var.K.setAlpha(f);
                if (z2) {
                    hj7Var.w = false;
                    hj7Var.s = false;
                }
                o02 o02Var2 = hj7Var.V;
                if (o02Var2 != null) {
                    o02Var2.setAlpha(1.0f);
                }
                lq4 lq4Var = hj7Var.p0;
                if (lq4Var != null && !z2) {
                    lq4Var.G(false);
                }
                vf2 vf2Var2 = hj7Var.y0;
                if (vf2Var2 != null) {
                    vf2Var2.setVisibility(0);
                }
                if (!hj7Var.r) {
                    hj7Var.o(false, 1.0f);
                }
                if (!z2 && (yi7Var = hj7Var.a0) != null) {
                    yi7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = hj7Var.c0) != null) {
                    viewGroup.setAlpha(hj7Var.H);
                }
                dj7Var.invalidate();
                dj7Var.setAlpha(hj7Var.H);
                hj7Var.I.invalidate();
                hj7Var.J.invalidate();
                if (runnable != null) {
                    if (!z2 && (vf2Var = hj7Var.y0) != null && vf2Var.isAttachedToWindow()) {
                        hj7Var.y0.post(runnable);
                        break;
                    } else if (!z2 && (o02Var = hj7Var.V) != null && o02Var.isAttachedToWindow()) {
                        hj7Var.V.post(runnable);
                        break;
                    } else {
                        an.h3(runnable);
                        break;
                    }
                }
                break;
        }
    }

    public x5(hj7 hj7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = hj7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
