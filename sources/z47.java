// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class z47 extends xo {
    public final /* synthetic */ f57 c;

    public z47(f57 f57Var) {
        this.c = f57Var;
    }

    @Override // xo
    public final int i(int i) {
        f57 f57Var = this.c;
        v47 v47Var = f57Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = v47Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (v47Var.I() != null || v47Var.V != null) {
            i = i2;
        }
        y47 y47Var = f57Var.d;
        y47Var.z1();
        return y47Var.R.get(i);
    }
}
