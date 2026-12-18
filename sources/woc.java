// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class woc extends zp {
    public final /* synthetic */ epc c;

    public woc(epc epcVar) {
        this.c = epcVar;
    }

    @Override // zp
    public final int i(int i) {
        epc epcVar = this.c;
        gn9 adapter = epcVar.n.getAdapter();
        dpc dpcVar = epcVar.s;
        if (adapter == dpcVar) {
            if ((dpcVar.d.get(i) instanceof Integer) || i >= dpcVar.x) {
                return dpcVar.w;
            }
            return 1;
        }
        smb smbVar = epcVar.w;
        SparseArray sparseArray = smbVar.s;
        if (i == smbVar.H || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return smbVar.e.a();
        }
        return 1;
    }
}
