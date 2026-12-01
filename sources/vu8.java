// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vu8 extends ija {
    public final /* synthetic */ wu8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu8(wu8 wu8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = wu8Var;
    }

    @Override // ija
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            gl.e3(new is8(this, gl6Var, i, (byte) 14), 250L);
        }
    }
}
