// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yqa extends noa {
    public final /* synthetic */ e T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yqa(Context context, String str, String str2, ule uleVar, e eVar) {
        super(context, null, str, false, str2, false, uleVar);
        this.T2 = eVar;
    }

    @Override // noa
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        nm.i3(new n19(this.T2, sp6Var, i, (byte) 11), 100L);
    }
}
