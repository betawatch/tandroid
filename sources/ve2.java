// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ve2 implements ResultCallback {
    public final /* synthetic */ kf2 a;
    public final /* synthetic */ ye2 b;

    public ve2(ye2 ye2Var, kf2 kf2Var) {
        this.b = ye2Var;
        this.a = kf2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        kf2 kf2Var = this.a;
        ArrayList d = kf2Var.d((kf2Var.f.c ? 2 : 0) | 5);
        ye2 ye2Var = this.b;
        lq7.f(ye2Var.a).d(new ma2(this, d, (byte) 10));
        ye2Var.U1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
