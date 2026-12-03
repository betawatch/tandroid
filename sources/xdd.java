// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class xdd extends ged {
    public final hh0 b;

    public xdd(int i, hh0 hh0Var) {
        super(i);
        this.b = hh0Var;
    }

    @Override // ged
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // ged
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, ny6.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // ged
    public final void c(qib qibVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) qibVar.b;
        hh0 hh0Var = this.b;
        map.put(hh0Var, valueOf);
        hh0Var.b(new ved(qibVar, hh0Var));
    }

    @Override // ged
    public final void d(ddd dddVar) {
        try {
            hh0 hh0Var = this.b;
            try {
                try {
                    hh0Var.n(dddVar.b);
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
