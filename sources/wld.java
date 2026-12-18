// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wld implements Continuation, wj6, ju2, p7f {
    public static final /* synthetic */ wld b = new wld(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ wld(byte b2) {
        this.a = b2;
    }

    public static void b(hmd hmdVar, boolean z) {
        ot0 ot0Var;
        j2a j2aVar;
        xld g = amd.g(hmdVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(hmdVar.a);
        sb.append(": engine process died");
        le9.s(z ? ", restarting" : "", sb);
        if (z && g != null && (j2aVar = g.y) != null) {
            if (!j2aVar.k0 || j2aVar.d0 == null) {
                return;
            }
            j2aVar.t0();
            j2aVar.s0();
            return;
        }
        if (!z || g == null || (ot0Var = g.p) == null || !ot0Var.J) {
            return;
        }
        ot0Var.g();
        ot0Var.f();
    }

    @Override // p7f
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // wj6
    public final void f(Object obj) {
        ((db5) obj).getClass();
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

    @Override // ju2
    public final Object x(pp2 pp2Var) {
        switch (this.a) {
            case 3:
                synchronized (z3g.class) {
                    z3g.a(new k2g());
                }
                return new ewe();
            default:
                return new r0b((Context) pp2Var.b(Context.class));
        }
    }
}
