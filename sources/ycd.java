// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ycd extends hdd {
    public final ug0 b;

    public ycd(int i, ug0 ug0Var) {
        super(i);
        this.b = ug0Var;
    }

    @Override // hdd
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // hdd
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, rw6.p(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // hdd
    public final void c(qob qobVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) qobVar.b;
        ug0 ug0Var = this.b;
        map.put(ug0Var, valueOf);
        ug0Var.b(new wdd(qobVar, ug0Var));
    }

    @Override // hdd
    public final void d(ecd ecdVar) {
        try {
            ug0 ug0Var = this.b;
            try {
                try {
                    ug0Var.n(ecdVar.b);
                } catch (DeadObjectException e) {
                    ug0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                ug0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
