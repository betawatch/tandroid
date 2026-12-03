// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yma extends yja {
    public final /* synthetic */ e Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yma(Context context, String str, String str2, rtb rtbVar, e eVar) {
        super(context, null, str, false, str2, false, rtbVar);
        this.Q2 = eVar;
    }

    @Override // yja
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        ol.e3(new p49(this.Q2, zl6Var, i, (byte) 9), 100L);
    }
}
