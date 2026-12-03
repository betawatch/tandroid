// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wdd extends fed {
    public final hh0 b;

    public wdd(int i, hh0 hh0Var) {
        super(i);
        this.b = hh0Var;
    }

    @Override // fed
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // fed
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, my6.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // fed
    public final void c(pib pibVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) pibVar.b;
        hh0 hh0Var = this.b;
        map.put(hh0Var, valueOf);
        hh0Var.b(new ued(pibVar, hh0Var));
    }

    @Override // fed
    public final void d(cdd cddVar) {
        try {
            hh0 hh0Var = this.b;
            try {
                try {
                    hh0Var.n(cddVar.b);
                } catch (DeadObjectException e) {
                    hh0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                hh0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
