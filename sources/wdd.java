// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class wdd extends fed {
    public final ih0 b;

    public wdd(int i, ih0 ih0Var) {
        super(i);
        this.b = ih0Var;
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
            this.b.o(new Status(10, x07.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // fed
    public final void c(qib qibVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) qibVar.b;
        ih0 ih0Var = this.b;
        map.put(ih0Var, valueOf);
        ih0Var.b(new ued(qibVar, ih0Var));
    }

    @Override // fed
    public final void d(cdd cddVar) {
        try {
            ih0 ih0Var = this.b;
            try {
                try {
                    ih0Var.n(cddVar.b);
                } catch (DeadObjectException e) {
                    ih0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                ih0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
