// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vh2 implements ResultCallback {
    public final /* synthetic */ ki2 a;
    public final /* synthetic */ yh2 b;

    public vh2(yh2 yh2Var, ki2 ki2Var) {
        this.b = yh2Var;
        this.a = ki2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ki2 ki2Var = this.a;
        ArrayList d = ki2Var.d((ki2Var.f.c ? 2 : 0) | 5);
        yh2 yh2Var = this.b;
        v18.f(yh2Var.a).d(new nd2(this, d, (byte) 9));
        yh2Var.T1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
