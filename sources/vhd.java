// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vhd extends eid {
    public final th0 b;

    public vhd(int i, th0 th0Var) {
        super(i);
        this.b = th0Var;
    }

    @Override // eid
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // eid
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, a37.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // eid
    public final void c(bza bzaVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) bzaVar.b;
        th0 th0Var = this.b;
        map.put(th0Var, valueOf);
        th0Var.b(new vid(bzaVar, th0Var));
    }

    @Override // eid
    public final void d(bhd bhdVar) {
        try {
            th0 th0Var = this.b;
            try {
                try {
                    th0Var.n(bhdVar.b);
                } catch (DeadObjectException e) {
                    th0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                th0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
