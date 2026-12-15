// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vfc extends yp {
    public final /* synthetic */ dgc c;

    public vfc(dgc dgcVar) {
        this.c = dgcVar;
    }

    @Override // yp
    public final int i(int i) {
        dgc dgcVar = this.c;
        fg9 adapter = dgcVar.n.getAdapter();
        cgc cgcVar = dgcVar.s;
        if (adapter == cgcVar) {
            if ((cgcVar.d.get(i) instanceof Integer) || i >= cgcVar.x) {
                return cgcVar.w;
            }
            return 1;
        }
        teb tebVar = dgcVar.w;
        SparseArray sparseArray = tebVar.s;
        if (i == tebVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return tebVar.e.a();
        }
        return 1;
    }
}
