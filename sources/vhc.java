// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vhc extends c56 {
    public final /* synthetic */ long t2;
    public final /* synthetic */ xhc u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vhc(xhc xhcVar, Context context, int i, cu6 cu6Var, long j, e eVar, long j2) {
        super(context, i, cu6Var, j, eVar, null);
        this.u2 = xhcVar;
        this.t2 = j2;
    }

    @Override // c56
    public final boolean H0() {
        TLRPC.Chat M0 = this.u2.b.getMessagesController().M0(Long.valueOf(this.t2));
        return M0 != null && dg2.y(3, M0);
    }
}
