// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class vjd implements Continuation, rd6, ss2, bve {
    public static final /* synthetic */ vjd b = new vjd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ vjd(byte b2) {
        this.a = b2;
    }

    @Override // bve
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // rd6
    public final void c(Object obj) {
        ((u55) obj).getClass();
    }

    @Override // ss2
    public final Object d0(ao2 ao2Var) {
        switch (this.a) {
            case 2:
                synchronized (mrf.class) {
                    mrf.a(new xpf());
                }
                return new rje();
            default:
                return new jra((Context) ao2Var.a(Context.class));
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) {
        if (task.isSuccessful()) {
            return (Bundle) task.getResult();
        }
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Error making request: ".concat(String.valueOf(task.getException())));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", task.getException());
    }
}
