// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class yk8 extends um6 {
    public final /* synthetic */ nvb l0;
    public final /* synthetic */ jm8 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk8(jm8 jm8Var, Context context, nvb nvbVar, cvb cvbVar, View view, FrameLayout frameLayout, nvb nvbVar2) {
        super(context, nvbVar, cvbVar, view, frameLayout);
        this.m0 = jm8Var;
        this.l0 = nvbVar2;
    }

    @Override // um6
    public final void g(long j) {
        ta8 ta8Var = this.m0.C1;
        if (ta8Var != null) {
            ArrayList arrayList = ta8Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((sa8) arrayList.get(i)).a == j) {
                    ((sa8) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // um6
    public final TLRPC.Peer getDefaultSendAs() {
        cn6 cn6Var = this.l0.E0;
        if (cn6Var != null) {
            return cn6Var.l();
        }
        return null;
    }

    @Override // um6
    public final void h(int i, int i2, long j) {
        ta8 ta8Var = this.m0.C1;
        if (ta8Var == null) {
            return;
        }
        int i3 = ta8Var.a;
        ArrayList arrayList = ta8Var.h;
        arrayList.add(new sa8(ta8Var, ta8Var, i3, j, i2, arrayList.size() < 5));
        ta8Var.invalidate();
    }

    @Override // um6
    public final void i() {
        jm8 jm8Var = this.m0;
        jm8Var.D1.setCount((int) getStarsCount());
        jm8Var.D1.setFilled(this.d0 != null);
    }

    @Override // um6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.j0 != z) {
            this.j0 = z;
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i0 = null;
            }
            ew ewVar = this.c;
            ewVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ewVar.getAlpha(), z ? 0.0f : 1.0f);
                this.i0 = ofFloat;
                ofFloat.addUpdateListener(new qg6(this, (byte) 2));
                this.i0.addListener(new wp4((byte) 10, this, z));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(k93.h);
                this.i0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                ewVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        tr2 tr2Var = this.m0.B1;
        if (tr2Var != null) {
            tr2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
