// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yy8 extends qna {
    public final /* synthetic */ zy8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy8(zy8 zy8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = zy8Var;
    }

    @Override // qna
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.g3(new bl8(this, ro6Var, i, (byte) 28), 250L);
        }
    }
}
