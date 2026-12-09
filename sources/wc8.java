// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class wc8 extends kf6 {
    public final /* synthetic */ zkb i0;
    public final /* synthetic */ ie8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc8(ie8 ie8Var, Context context, zkb zkbVar, okb okbVar, View view, FrameLayout frameLayout, zkb zkbVar2) {
        super(context, zkbVar, okbVar, view, frameLayout);
        this.j0 = ie8Var;
        this.i0 = zkbVar2;
    }

    @Override // kf6
    public final void g(long j) {
        t28 t28Var = this.j0.y1;
        if (t28Var != null) {
            ArrayList arrayList = t28Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((s28) arrayList.get(i)).a == j) {
                    ((s28) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // kf6
    public final TLRPC.Peer getDefaultSendAs() {
        sf6 sf6Var = this.i0.B0;
        if (sf6Var != null) {
            return sf6Var.l();
        }
        return null;
    }

    @Override // kf6
    public final void h(int i, int i2, long j) {
        t28 t28Var = this.j0.y1;
        if (t28Var == null) {
            return;
        }
        int i3 = t28Var.a;
        ArrayList arrayList = t28Var.h;
        arrayList.add(new s28(t28Var, t28Var, i3, j, i2, arrayList.size() < 5));
        t28Var.invalidate();
    }

    @Override // kf6
    public final void i() {
        ie8 ie8Var = this.j0;
        ie8Var.z1.setCount((int) getStarsCount());
        ie8Var.z1.setFilled(this.a0 != null);
    }

    @Override // kf6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.g0 != z) {
            this.g0 = z;
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f0 = null;
            }
            cv cvVar = this.c;
            cvVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(cvVar.getAlpha(), z ? 0.0f : 1.0f);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new oe6(this, (byte) 1));
                this.f0.addListener(new si4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(t63.h);
                this.f0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                cvVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        cp2 cp2Var = this.j0.x1;
        if (cp2Var != null) {
            cp2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.m0.setVisibility(i);
    }
}
