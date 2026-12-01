// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wq5 extends kh8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ zq5 b;

    public wq5(zq5 zq5Var, ArrayList arrayList) {
        this.b = zq5Var;
        this.a = arrayList;
    }

    @Override // kh8, qh8
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((sr6) this.a.get(0));
    }

    @Override // kh8, qh8
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yq5 yq5Var = this.b.b;
        if (yq5Var == null) {
            return null;
        }
        return yq5Var.getCloseIntoObject();
    }

    @Override // kh8, qh8
    public final boolean T() {
        return false;
    }

    @Override // kh8, qh8
    public final boolean y() {
        return false;
    }
}
