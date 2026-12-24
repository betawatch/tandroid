// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yi2 implements ResultCallback {
    public final /* synthetic */ oj2 a;
    public final /* synthetic */ cj2 b;

    public yi2(cj2 cj2Var, oj2 oj2Var) {
        this.b = cj2Var;
        this.a = oj2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        oj2 oj2Var = this.a;
        ArrayList d = oj2Var.d((oj2Var.f.c ? 2 : 0) | 5);
        cj2 cj2Var = this.b;
        j38.f(cj2Var.a).d(new ke2(this, d, (byte) 10));
        cj2Var.T1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
