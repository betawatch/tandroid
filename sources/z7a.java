// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z7a implements re, oe9 {
    public final /* synthetic */ v9a a;

    public /* synthetic */ z7a(v9a v9aVar) {
        this.a = v9aVar;
    }

    @Override // oe9
    public final void c() {
        this.a.k();
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        v9a v9aVar = this.a;
        int i2 = v9aVar.c0;
        ConnectionsManager.getInstance(i2).sendRequest(new ujd(), null);
        sy6 e0 = sy6.e0(i2);
        ArrayList[] arrayListArr = e0.I0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        e0.H0[0] = 0;
        e0.getMessagesStorage().a.b(new fy6(e0, (byte) 8));
        ArrayList arrayList2 = arrayListArr[0];
        v9aVar.A(false, true, true);
    }
}
