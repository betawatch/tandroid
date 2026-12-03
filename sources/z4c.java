// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z4c extends gx5 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ b5c r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4c(b5c b5cVar, Context context, int i, zl6 zl6Var, long j, e eVar, long j2) {
        super(context, i, zl6Var, j, eVar, null);
        this.r2 = b5cVar;
        this.q2 = j2;
    }

    @Override // gx5
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && ne2.y(3, M0);
    }
}
