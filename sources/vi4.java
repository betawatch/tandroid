// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vi4 extends ti4 {
    public final /* synthetic */ wi4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi4(wi4 wi4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = wi4Var;
    }

    @Override // ti4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
