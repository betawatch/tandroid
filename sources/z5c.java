// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z5c extends i6c {
    public final /* synthetic */ in1 T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5c(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, in1 in1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.T1 = in1Var;
    }

    @Override // i6c, nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        this.T1.run();
    }
}
