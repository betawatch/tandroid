// default package

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_auth_finishFirebasePnvLogin;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yr4 implements g73 {
    public final /* synthetic */ CancellationToken a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ ht6 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Runnable[] e;

    public yr4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, ht6 ht6Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = ht6Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override // g73
    public final void b(Object obj) {
        u45 u45Var = (u45) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = u45Var instanceof z18;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if ((u45Var instanceof r45) || (u45Var instanceof v45)) {
            taskCompletionSource.trySetException(new CancellationException());
        } else {
            taskCompletionSource.trySetException(u45Var);
        }
    }

    @Override // g73
    public final void onResult(Object obj) {
        x45 x45Var = (x45) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (cancellationToken.isCancellationRequested()) {
            return;
        }
        try {
            String string = new JSONObject(((Bundle) x45Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
            this.c.run();
            TLMethod_auth_finishFirebasePnvLogin tLMethod_auth_finishFirebasePnvLogin = new TLMethod_auth_finishFirebasePnvLogin();
            tLMethod_auth_finishFirebasePnvLogin.google_token = string;
            int i = this.d;
            wx2 wx2Var = new wx2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_auth_finishFirebasePnvLogin, new oc((byte) 0), new cj2(cancellationToken, taskCompletionSource, (byte) 14), 8), (byte) 3);
            Runnable[] runnableArr = this.e;
            runnableArr[0] = wx2Var;
            if (cancellationToken.isCancellationRequested()) {
                runnableArr[0].run();
            }
        } catch (Exception e) {
            taskCompletionSource.trySetException(e);
        }
    }
}
