// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vo5 extends ye8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ yo5 b;

    public vo5(yo5 yo5Var, ArrayList arrayList) {
        this.b = yo5Var;
        this.a = arrayList;
    }

    @Override // ye8, ef8
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((rp6) this.a.get(0));
    }

    @Override // ye8, ef8
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        xo5 xo5Var = this.b.b;
        if (xo5Var == null) {
            return null;
        }
        return xo5Var.getCloseIntoObject();
    }

    @Override // ye8, ef8
    public final boolean T() {
        return false;
    }

    @Override // ye8, ef8
    public final boolean y() {
        return false;
    }
}
