// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x71 extends sy0 {
    public static final /* synthetic */ int l1 = 0;
    public final /* synthetic */ byte k1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x71(byte b, Context context, boolean z) {
        super(context, z);
        this.k1 = b;
    }

    @Override // sy0
    public final boolean A() {
        switch (this.k1) {
            case 0:
                return false;
            default:
                return super.A();
        }
    }

    @Override // sy0
    public final void l0() {
        switch (this.k1) {
            case 2:
                super.l0();
                try {
                    int u0 = ave.u0(ave.b5, this.K0);
                    if (this.I0 != u0) {
                        E(u0);
                        break;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
                break;
            case 3:
                super.l0();
                try {
                    int u02 = ave.u0(ave.U6, this.K0);
                    o0(u02);
                    if (this.I0 != u02) {
                        E(u02);
                        break;
                    }
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
                break;
            default:
                super.l0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x71(Context context, boolean z, int i, wue wueVar, byte b) {
        super(i, wueVar, context, z);
        this.k1 = b;
    }
}
