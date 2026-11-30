// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v93 extends dia {
    public final /* synthetic */ w93 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v93(w93 w93Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.U2 = w93Var;
    }

    @Override // dia
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            hl.e3(new mv2(this, ik6Var, i), 250L);
        }
    }
}
