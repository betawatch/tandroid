// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wi2 implements ResultCallback {
    public final /* synthetic */ mj2 a;
    public final /* synthetic */ aj2 b;

    public wi2(aj2 aj2Var, mj2 mj2Var) {
        this.b = aj2Var;
        this.a = mj2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        mj2 mj2Var = this.a;
        ArrayList d = mj2Var.d((mj2Var.f.c ? 2 : 0) | 5);
        aj2 aj2Var = this.b;
        v28.f(aj2Var.a).d(new je2(this, d, (byte) 10));
        aj2Var.T1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
