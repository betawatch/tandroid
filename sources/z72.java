// default package

import android.location.Location;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class z72 implements my2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f82 b;

    public /* synthetic */ z72(f82 f82Var, byte b) {
        this.a = b;
        this.b = f82Var;
    }

    @Override // my2
    public final void accept(Object obj) {
        byte b = this.a;
        f82 f82Var = this.b;
        switch (b) {
            case 0:
                f82Var.h0((pc5) obj);
                break;
            default:
                f82Var.o0((Location) obj);
                break;
        }
    }
}
