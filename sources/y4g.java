// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y4g extends h5g {
    public final ji0 b;

    public y4g(int i, ji0 ji0Var) {
        super(i);
        this.b = ji0Var;
    }

    @Override // h5g
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // h5g
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, ss6.q(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // h5g
    public final void c(cj9 cj9Var, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) cj9Var.b;
        ji0 ji0Var = this.b;
        map.put(ji0Var, valueOf);
        ji0Var.b(new y5g(cj9Var, ji0Var));
    }

    @Override // h5g
    public final void d(e4g e4gVar) {
        try {
            ji0 ji0Var = this.b;
            try {
                try {
                    ji0Var.n(e4gVar.b);
                } catch (DeadObjectException e) {
                    ji0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                ji0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
