// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xac extends xo {
    public final /* synthetic */ fbc c;

    public xac(fbc fbcVar) {
        this.c = fbcVar;
    }

    @Override // xo
    public final int i(int i) {
        fbc fbcVar = this.c;
        bc9 adapter = fbcVar.n.getAdapter();
        ebc ebcVar = fbcVar.s;
        if (adapter == ebcVar) {
            if ((ebcVar.d.get(i) instanceof Integer) || i >= ebcVar.x) {
                return ebcVar.w;
            }
            return 1;
        }
        aab aabVar = fbcVar.w;
        SparseArray sparseArray = aabVar.s;
        if (i == aabVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return aabVar.e.a();
        }
        return 1;
    }
}
