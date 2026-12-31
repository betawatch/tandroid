// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vb2 extends ImageReceiver {
    public final /* synthetic */ byte Q1 = 0;
    public final /* synthetic */ hc2 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb2(hc2 hc2Var) {
        super(null);
        this.R1 = hc2Var;
    }

    @Override // org.telegram.messenger.ImageReceiver, mn
    public final void invalidate() {
        switch (this.Q1) {
            case 0:
                super.invalidate();
                hc2 hc2Var = this.R1;
                if (hc2Var.S9 || hc2Var.f7 || hc2Var.q2() || hc2Var.p2()) {
                    hc2Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final void q0(int[] iArr) {
        wm8 wm8Var;
        switch (this.Q1) {
            case 1:
                super.q0(iArr);
                hc2 hc2Var = this.R1;
                int[] iArr2 = hc2Var.W0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = pm.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                mc2 mc2Var = hc2Var.A2;
                if (mc2Var != null && (wm8Var = mc2Var.m) != null) {
                    wm8Var.b.q0(iArr2);
                    break;
                }
                break;
            default:
                super.q0(iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb2(hc2 hc2Var, hc2 hc2Var2) {
        super(hc2Var2);
        this.R1 = hc2Var;
    }
}
