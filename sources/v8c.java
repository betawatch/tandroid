// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v8c extends yp {
    public final /* synthetic */ e9c c;

    public v8c(e9c e9cVar) {
        this.c = e9cVar;
    }

    @Override // yp
    public final int i(int i) {
        e9c e9cVar = this.c;
        aa9 adapter = e9cVar.n.getAdapter();
        d9c d9cVar = e9cVar.s;
        if (adapter == d9cVar) {
            if ((d9cVar.d.get(i) instanceof Integer) || i >= d9cVar.x) {
                return d9cVar.w;
            }
            return 1;
        }
        w7b w7bVar = e9cVar.w;
        SparseArray sparseArray = w7bVar.s;
        if (i == w7bVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return w7bVar.e.a();
        }
        return 1;
    }
}
