// default package

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class wl4 implements f43 {
    public final /* synthetic */ CancellationToken a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ y96 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Runnable[] e;

    public wl4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, y96 y96Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = y96Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override // f43
    public final void a(Object obj) {
        iy4 iy4Var = (iy4) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = iy4Var instanceof jr7;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if ((iy4Var instanceof fy4) || (iy4Var instanceof jy4)) {
            taskCompletionSource.trySetException(new CancellationException());
        } else {
            taskCompletionSource.trySetException(iy4Var);
        }
    }

    @Override // f43
    public final void onResult(Object obj) {
        ly4 ly4Var = (ly4) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (cancellationToken.isCancellationRequested()) {
            return;
        }
        try {
            String string = new JSONObject(((Bundle) ly4Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
            this.c.run();
            TLRPC.TL_auth_finishFirebasePnvLogin tL_auth_finishFirebasePnvLogin = new TLRPC.TL_auth_finishFirebasePnvLogin();
            tL_auth_finishFirebasePnvLogin.google_token = string;
            int i = this.d;
            wu2 wu2Var = new wu2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_finishFirebasePnvLogin, new qc((byte) 0), new hg2(cancellationToken, taskCompletionSource, (byte) 13), 8), (byte) 3);
            Runnable[] runnableArr = this.e;
            runnableArr[0] = wu2Var;
            if (cancellationToken.isCancellationRequested()) {
                runnableArr[0].run();
            }
        } catch (Exception e) {
            taskCompletionSource.trySetException(e);
        }
    }
}
