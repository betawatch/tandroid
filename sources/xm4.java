// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xm4 extends vm4 {
    public final /* synthetic */ ym4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm4(ym4 ym4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.I = ym4Var;
    }

    @Override // vm4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.I.e.y0(tL_exportedChatlistInvite);
    }
}
