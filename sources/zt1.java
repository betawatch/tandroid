// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zt1 extends zm8 {
    public final /* synthetic */ dc7 a;
    public final /* synthetic */ bw6 b;
    public final /* synthetic */ yv1 c;

    public zt1(yv1 yv1Var, dc7 dc7Var, bw6 bw6Var) {
        this.c = yv1Var;
        this.a = dc7Var;
        this.b = bw6Var;
    }

    @Override // zm8, fn8
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        yv1 yv1Var = this.c;
        if (yv1Var.M5 != this.a) {
            return;
        }
        bw6 bw6Var = this.b;
        if (bw6Var.w || bw6Var.v || bw6Var.u || ydfVar != null) {
            yv1Var.M(bw6Var, ydfVar, z, i2, z2, 0L);
        } else {
            yv1Var.e0.x0();
        }
    }

    @Override // zm8, fn8
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.m7(this.a, null, i, z, true);
    }

    @Override // zm8, fn8
    public final boolean P() {
        yv1 yv1Var = this.c;
        if (yv1Var.e0 == null || !yv1Var.g8()) {
            return false;
        }
        yv1Var.e0.X();
        return true;
    }

    @Override // zm8, fn8
    public final dc7 V() {
        dc7 dc7Var = this.c.M5;
        dc7 dc7Var2 = this.a;
        if (dc7Var == dc7Var2) {
            return dc7Var2;
        }
        return null;
    }

    @Override // zm8, fn8
    public final void f(CharSequence charSequence) {
        this.c.e0.W1(charSequence, false);
    }

    @Override // zm8, fn8
    public final boolean h() {
        return false;
    }
}
