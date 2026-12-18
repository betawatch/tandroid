// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vsd extends etd {
    public final fi0 b;

    public vsd(int i, fi0 fi0Var) {
        super(i);
        this.b = fi0Var;
    }

    @Override // etd
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // etd
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, ny6.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // etd
    public final void c(iga igaVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) igaVar.b;
        fi0 fi0Var = this.b;
        map.put(fi0Var, valueOf);
        fi0Var.b(new vtd(igaVar, fi0Var));
    }

    @Override // etd
    public final void d(bsd bsdVar) {
        try {
            fi0 fi0Var = this.b;
            try {
                try {
                    fi0Var.n(bsdVar.b);
                } catch (DeadObjectException e) {
                    fi0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                fi0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
