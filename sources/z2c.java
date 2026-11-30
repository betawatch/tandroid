// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z2c extends ov5 {
    public final /* synthetic */ long u2;
    public final /* synthetic */ b3c v2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2c(b3c b3cVar, Context context, int i, ik6 ik6Var, long j, e eVar, long j2) {
        super(context, i, ik6Var, j, eVar, null);
        this.v2 = b3cVar;
        this.u2 = j2;
    }

    @Override // ov5
    public final boolean N0() {
        TLRPC.Chat M0 = this.v2.b.getMessagesController().M0(Long.valueOf(this.u2));
        return M0 != null && gd2.y(3, M0);
    }
}
