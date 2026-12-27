// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zz5 extends ss8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ c06 b;

    public zz5(c06 c06Var, ArrayList arrayList) {
        this.b = c06Var;
        this.a = arrayList;
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((f17) this.a.get(0));
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        b06 b06Var = this.b.b;
        if (b06Var == null) {
            return null;
        }
        return b06Var.getCloseIntoObject();
    }

    @Override // ss8, ys8
    public final boolean T() {
        return false;
    }

    @Override // ss8, ys8
    public final boolean y() {
        return false;
    }
}
