// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class yl8 extends xm6 {
    public final /* synthetic */ lwb l0;
    public final /* synthetic */ jn8 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl8(jn8 jn8Var, Context context, lwb lwbVar, awb awbVar, View view, FrameLayout frameLayout, lwb lwbVar2) {
        super(context, lwbVar, awbVar, view, frameLayout);
        this.m0 = jn8Var;
        this.l0 = lwbVar2;
    }

    @Override // xm6
    public final void g(long j) {
        sb8 sb8Var = this.m0.C1;
        if (sb8Var != null) {
            ArrayList arrayList = sb8Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((rb8) arrayList.get(i)).a == j) {
                    ((rb8) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // xm6
    public final TLRPC.Peer getDefaultSendAs() {
        fn6 fn6Var = this.l0.E0;
        if (fn6Var != null) {
            return fn6Var.l();
        }
        return null;
    }

    @Override // xm6
    public final void h(int i, int i2, long j) {
        sb8 sb8Var = this.m0.C1;
        if (sb8Var == null) {
            return;
        }
        int i3 = sb8Var.a;
        ArrayList arrayList = sb8Var.h;
        arrayList.add(new rb8(sb8Var, sb8Var, i3, j, i2, arrayList.size() < 5));
        sb8Var.invalidate();
    }

    @Override // xm6
    public final void i() {
        jn8 jn8Var = this.m0;
        jn8Var.D1.setCount((int) getStarsCount());
        jn8Var.D1.setFilled(this.d0 != null);
    }

    @Override // xm6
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
                ofFloat.addUpdateListener(new bm6(this, (byte) 1));
                this.i0.addListener(new yp4((byte) 10, this, z));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(m93.h);
                this.i0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                ewVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        vr2 vr2Var = this.m0.B1;
        if (vr2Var != null) {
            vr2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
