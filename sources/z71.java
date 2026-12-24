// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class z71 extends ry0 {
    public static final /* synthetic */ int i1 = 0;
    public final /* synthetic */ byte h1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z71(int i, k0c k0cVar, Context context, boolean z) {
        super(i, k0cVar, context, z);
        this.h1 = (byte) 2;
    }

    @Override // ry0
    public final boolean B() {
        switch (this.h1) {
            case 0:
                return false;
            default:
                return super.B();
        }
    }

    @Override // ry0
    public final void l0() {
        switch (this.h1) {
            case 2:
                super.l0();
                try {
                    int u0 = p0c.u0(p0c.b5, this.H0);
                    if (this.F0 != u0) {
                        G(u0);
                        break;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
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
