// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class vqa extends una {
    public final /* synthetic */ e Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vqa(Context context, String str, String str2, ayb aybVar, e eVar) {
        super(context, null, str, false, str2, false, aybVar);
        this.Q2 = eVar;
    }

    @Override // una
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.g3(new jy8(this.Q2, uo6Var, i, (byte) 12), 100L);
    }
}
