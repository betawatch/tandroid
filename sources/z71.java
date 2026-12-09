// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z71 extends vy0 {
    public static final /* synthetic */ int i1 = 0;
    public final /* synthetic */ byte h1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z71(int i, iwb iwbVar, Context context, boolean z) {
        super(i, iwbVar, context, z);
        this.h1 = (byte) 2;
    }

    @Override // vy0
    public final boolean B() {
        switch (this.h1) {
            case 0:
                return false;
            default:
                return super.B();
        }
    }

    @Override // vy0
    public final void l0() {
        switch (this.h1) {
            case 2:
                super.l0();
                try {
                    int w0 = nwb.w0(nwb.h5, this.H0);
                    if (this.F0 != w0) {
                        H(w0);
                        break;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
                break;
            default:
                super.l0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z71(byte b, Context context, boolean z) {
        super(context, z);
        this.h1 = b;
    }
}
