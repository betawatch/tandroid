// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class vdd implements Continuation, c96, cr2, cpe {
    public static final /* synthetic */ vdd b = new vdd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ vdd(byte b2) {
        this.a = b2;
    }

    @Override // c96
    public final void R(Object obj) {
        ((o15) obj).getClass();
    }

    @Override // cpe
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // cr2
    public final Object b0(jm2 jm2Var) {
        switch (this.a) {
            case 2:
                synchronized (mlf.class) {
                    mlf.a(new xjf());
                }
                return new pde();
            default:
                return new xla((Context) jm2Var.a(Context.class));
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
