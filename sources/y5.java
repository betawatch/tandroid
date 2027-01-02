// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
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
        hx1 hx1Var;
        nb2 nb2Var;
        ViewGroup viewGroup;
        z67 z67Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                nka[] nkaVarArr = aVar.n;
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
                    nka nkaVar = nkaVarArr[0];
                    if (nkaVar != null) {
                        nkaVar.setVisibility(8);
                    }
                    nka nkaVar2 = nkaVarArr[1];
                    if (nkaVar2 != null) {
                        nkaVar2.setVisibility(8);
                    }
                }
                vf0 vf0Var = aVar.f;
                if (vf0Var != null && !z2) {
                    vf0Var.setVisibility(8);
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                h77 h77Var = (h77) callback;
                d77 d77Var = h77Var.N;
                float f = z2 ? 1.0f : 0.0f;
                h77Var.H = f;
                h77Var.x = false;
                h77Var.y = false;
                h77Var.K.setAlpha(f);
                if (z2) {
                    h77Var.w = false;
                    h77Var.s = false;
                }
                hx1 hx1Var2 = h77Var.V;
                if (hx1Var2 != null) {
                    hx1Var2.setAlpha(1.0f);
                }
                mi4 mi4Var = h77Var.p0;
                if (mi4Var != null && !z2) {
                    mi4Var.n0(false);
                }
                nb2 nb2Var2 = h77Var.y0;
                if (nb2Var2 != null) {
                    nb2Var2.setVisibility(0);
                }
                if (!h77Var.r) {
                    h77Var.o(false, 1.0f);
                }
                if (!z2 && (z67Var = h77Var.a0) != null) {
                    z67Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = h77Var.c0) != null) {
                    viewGroup.setAlpha(h77Var.H);
                }
                d77Var.invalidate();
                d77Var.setAlpha(h77Var.H);
                h77Var.I.invalidate();
                h77Var.J.invalidate();
                if (runnable != null) {
                    if (!z2 && (nb2Var = h77Var.y0) != null && nb2Var.isAttachedToWindow()) {
                        h77Var.y0.post(runnable);
                        break;
                    } else if (!z2 && (hx1Var = h77Var.V) != null && hx1Var.isAttachedToWindow()) {
                        h77Var.V.post(runnable);
                        break;
                    } else {
                        pm.h3(runnable);
                        break;
                    }
                }
                break;
        }
    }

    public y5(h77 h77Var, boolean z, boolean z2, Runnable runnable) {
        this.e = h77Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
