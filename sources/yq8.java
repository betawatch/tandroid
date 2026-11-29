// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yq8 implements iz8 {
    public final /* synthetic */ byte a = 0;
    public final iz8 b;
    public final a54 c;

    public yq8(a54 a54Var, iz8 iz8Var) {
        this.c = a54Var;
        this.b = iz8Var;
    }

    @Override // jz8
    public final Object get() {
        byte b = this.a;
        a54 a54Var = this.c;
        iz8 iz8Var = this.b;
        switch (b) {
            case 0:
                return new xq8((Context) a54Var.b, (xfc) iz8Var.get());
            default:
                return new uc9((ss) iz8Var.get(), (sy2) a54Var.b);
        }
    }

    public yq8(iz8 iz8Var, a54 a54Var) {
        this.b = iz8Var;
        this.c = a54Var;
    }
}
