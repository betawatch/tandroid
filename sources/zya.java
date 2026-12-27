// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zya extends bwa {
    public final /* synthetic */ e T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zya(Context context, String str, String str2, bqd bqdVar, e eVar) {
        super(context, null, str, false, str2, false, bqdVar);
        this.T2 = eVar;
    }

    @Override // bwa
    public final void H0(dv6 dv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        an.i3(new q79(this.T2, dv6Var, i, (byte) 13), 100L);
    }
}
