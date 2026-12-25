// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yb4 implements md9 {
    public final /* synthetic */ byte a;
    public final sp4 b;

    public /* synthetic */ yb4(sp4 sp4Var, byte b) {
        this.a = b;
        this.b = sp4Var;
    }

    @Override // nd9
    public final Object get() {
        byte b = this.a;
        sp4 sp4Var = this.b;
        switch (b) {
            case 0:
                return new xb4((od9) sp4Var.b);
            default:
                return new fo6((Context) sp4Var.b);
        }
    }
}
