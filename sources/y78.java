// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class y78 extends ya6 {
    public final /* synthetic */ v9b l0;
    public final /* synthetic */ f98 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y78(f98 f98Var, Context context, v9b v9bVar, l9b l9bVar, View view, FrameLayout frameLayout, v9b v9bVar2) {
        super(context, v9bVar, l9bVar, view, frameLayout);
        this.m0 = f98Var;
        this.l0 = v9bVar2;
    }

    @Override // ya6
    public final void g(long j) {
        oy7 oy7Var = this.m0.C1;
        if (oy7Var != null) {
            ArrayList arrayList = oy7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ny7) arrayList.get(i)).a == j) {
                    ((ny7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // ya6
    public final ylc getDefaultSendAs() {
        gb6 gb6Var = this.l0.E0;
        if (gb6Var != null) {
            return gb6Var.l();
        }
        return null;
    }

    @Override // ya6
    public final void h(int i, int i2, long j) {
        oy7 oy7Var = this.m0.C1;
        if (oy7Var == null) {
            return;
        }
        int i3 = oy7Var.a;
        ArrayList arrayList = oy7Var.h;
        arrayList.add(new ny7(oy7Var, oy7Var, i3, j, i2, arrayList.size() < 5));
        oy7Var.invalidate();
    }

    @Override // ya6
    public final void i() {
        f98 f98Var = this.m0;
        f98Var.D1.setCount((int) getStarsCount());
        f98Var.D1.setFilled(this.d0 != null);
    }

    @Override // ya6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.j0 != z) {
            this.j0 = z;
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i0 = null;
            }
            pv pvVar = this.c;
            pvVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(pvVar.getAlpha(), z ? 0.0f : 1.0f);
                this.i0 = ofFloat;
                ofFloat.addUpdateListener(new x46(this, (byte) 2));
                this.i0.addListener(new ph4(this, z, (byte) 10));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(q33.h);
                this.i0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                pvVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        pm2 pm2Var = this.m0.B1;
        if (pm2Var != null) {
            pm2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
