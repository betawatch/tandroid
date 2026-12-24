// default package

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_auth_finishFirebasePnvLogin;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wm4 implements w43 {
    public final /* synthetic */ CancellationToken a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ xo6 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Runnable[] e;

    public wm4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, xo6 xo6Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = xo6Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override // w43
    public final void b(Object obj) {
        vz4 vz4Var = (vz4) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = vz4Var instanceof bw7;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if ((vz4Var instanceof sz4) || (vz4Var instanceof wz4)) {
            taskCompletionSource.trySetException(new CancellationException());
        } else {
            taskCompletionSource.trySetException(vz4Var);
        }
    }

    @Override // w43
    public final void onResult(Object obj) {
        yz4 yz4Var = (yz4) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (cancellationToken.isCancellationRequested()) {
            return;
        }
        try {
            String string = new JSONObject(((Bundle) yz4Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
            this.c.run();
            TLMethod_auth_finishFirebasePnvLogin tLMethod_auth_finishFirebasePnvLogin = new TLMethod_auth_finishFirebasePnvLogin();
            tLMethod_auth_finishFirebasePnvLogin.google_token = string;
            int i = this.d;
            nv2 nv2Var = new nv2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_auth_finishFirebasePnvLogin, new tc((byte) 0), new xg2(cancellationToken, taskCompletionSource, (byte) 12), 8), (byte) 3);
            Runnable[] runnableArr = this.e;
            runnableArr[0] = nv2Var;
            if (cancellationToken.isCancellationRequested()) {
                runnableArr[0].run();
            }
        } catch (Exception e) {
            taskCompletionSource.trySetException(e);
        }
    }
}
