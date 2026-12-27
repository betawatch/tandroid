// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vn4 extends tn4 {
    public final /* synthetic */ wn4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn4(wn4 wn4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.I = wn4Var;
    }

    @Override // tn4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.I.e.z0(tL_exportedChatlistInvite);
    }
}
