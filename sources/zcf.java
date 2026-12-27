// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zcf extends idf {
    public final cj0 b;

    public zcf(int i, cj0 cj0Var) {
        super(i);
        this.b = cj0Var;
    }

    @Override // idf
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // idf
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, cz6.p(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // idf
    public final void c(m7b m7bVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) m7bVar.b;
        cj0 cj0Var = this.b;
        map.put(cj0Var, valueOf);
        cj0Var.b(new zdf(m7bVar, cj0Var));
    }

    @Override // idf
    public final void d(fcf fcfVar) {
        try {
            cj0 cj0Var = this.b;
            try {
                try {
                    cj0Var.n(fcfVar.b);
                } catch (DeadObjectException e) {
                    cj0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                cj0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
