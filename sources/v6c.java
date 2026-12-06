// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v6c extends vx5 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ x6c r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6c(x6c x6cVar, Context context, int i, qm6 qm6Var, long j, e eVar, long j2) {
        super(context, i, qm6Var, j, eVar, null);
        this.r2 = x6cVar;
        this.q2 = j2;
    }

    @Override // vx5
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && se2.y(3, M0);
    }
}
