// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class vd8 extends kg6 {
    public final /* synthetic */ smb i0;
    public final /* synthetic */ hf8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd8(hf8 hf8Var, Context context, smb smbVar, hmb hmbVar, View view, FrameLayout frameLayout, smb smbVar2) {
        super(context, smbVar, hmbVar, view, frameLayout);
        this.j0 = hf8Var;
        this.i0 = smbVar2;
    }

    @Override // kg6
    public final void g(long j) {
        q38 q38Var = this.j0.z1;
        if (q38Var != null) {
            ArrayList arrayList = q38Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((p38) arrayList.get(i)).a == j) {
                    ((p38) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // kg6
    public final TLRPC.Peer getDefaultSendAs() {
        sg6 sg6Var = this.i0.B0;
        if (sg6Var != null) {
            return sg6Var.l();
        }
        return null;
    }

    @Override // kg6
    public final void h(int i, int i2, long j) {
        q38 q38Var = this.j0.z1;
        if (q38Var == null) {
            return;
        }
        int i3 = q38Var.a;
        ArrayList arrayList = q38Var.h;
        arrayList.add(new p38(q38Var, q38Var, i3, j, i2, arrayList.size() < 5));
        q38Var.invalidate();
    }

    @Override // kg6
    public final void i() {
        hf8 hf8Var = this.j0;
        hf8Var.A1.setCount((int) getStarsCount());
        hf8Var.A1.setFilled(this.a0 != null);
    }

    @Override // kg6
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
                ofFloat.addUpdateListener(new nd4((Object) this, (byte) 29));
                this.f0.addListener(new gj4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(f73.h);
                this.f0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                cvVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        op2 op2Var = this.j0.y1;
        if (op2Var != null) {
            op2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.n0.setVisibility(i);
    }
}
