// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class vq5 extends lh8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ yq5 b;

    public vq5(yq5 yq5Var, ArrayList arrayList) {
        this.b = yq5Var;
        this.a = arrayList;
    }

    @Override // lh8, rh8
    public final void L(int i, vjc vjcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((rr6) this.a.get(0));
    }

    @Override // lh8, rh8
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        xq5 xq5Var = this.b.b;
        if (xq5Var == null) {
            return null;
        }
        return xq5Var.getCloseIntoObject();
    }

    @Override // lh8, rh8
    public final boolean T() {
        return false;
    }

    @Override // lh8, rh8
    public final boolean y() {
        return false;
    }
}
