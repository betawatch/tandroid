// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vic extends yp {
    public final /* synthetic */ djc c;

    public vic(djc djcVar) {
        this.c = djcVar;
    }

    @Override // yp
    public final int i(int i) {
        djc djcVar = this.c;
        gi9 adapter = djcVar.n.getAdapter();
        cjc cjcVar = djcVar.s;
        if (adapter == cjcVar) {
            if ((cjcVar.d.get(i) instanceof Integer) || i >= cjcVar.x) {
                return cjcVar.w;
            }
            return 1;
        }
        ugb ugbVar = djcVar.w;
        SparseArray sparseArray = ugbVar.s;
        if (i == ugbVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return ugbVar.e.a();
        }
        return 1;
    }
}
