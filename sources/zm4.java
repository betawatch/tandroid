// default package

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zm4 implements a53 {
    public final /* synthetic */ CancellationToken a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ x76 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Runnable[] e;

    public zm4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, x76 x76Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = x76Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override // a53
    public final void M(Object obj) {
        mz4 mz4Var = (mz4) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = mz4Var instanceof su7;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if ((mz4Var instanceof jz4) || (mz4Var instanceof nz4)) {
            taskCompletionSource.trySetException(new CancellationException());
        } else {
            taskCompletionSource.trySetException(mz4Var);
        }
    }

    @Override // a53
    public final void onResult(Object obj) {
        pz4 pz4Var = (pz4) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (cancellationToken.isCancellationRequested()) {
            return;
        }
        try {
            String string = new JSONObject(((Bundle) pz4Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
            this.c.run();
            TLRPC.TL_auth_finishFirebasePnvLogin tL_auth_finishFirebasePnvLogin = new TLRPC.TL_auth_finishFirebasePnvLogin();
            tL_auth_finishFirebasePnvLogin.google_token = string;
            int i = this.d;
            qv2 qv2Var = new qv2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_finishFirebasePnvLogin, new tc((byte) 0), new xg2(cancellationToken, taskCompletionSource, (byte) 12), 8), (byte) 3);
            Runnable[] runnableArr = this.e;
            runnableArr[0] = qv2Var;
            if (cancellationToken.isCancellationRequested()) {
                runnableArr[0].run();
            }
        } catch (Exception e) {
            taskCompletionSource.trySetException(e);
        }
    }
}
