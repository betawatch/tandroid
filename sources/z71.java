// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z71 extends vy0 {
    public static final /* synthetic */ int i1 = 0;
    public final /* synthetic */ byte h1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z71(int i, ewb ewbVar, Context context, boolean z) {
        super(i, ewbVar, context, z);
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
                    int w0 = jwb.w0(jwb.h5, this.H0);
                    if (this.F0 != w0) {
                        G(w0);
                        break;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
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
