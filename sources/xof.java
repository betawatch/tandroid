// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xof extends ytb implements uh0 {
    public TaskCompletionSource d;
    public final /* synthetic */ wwd[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xof(wwd[] wwdVarArr) {
        super(null, false, 9004);
        this.e = wwdVarArr;
    }

    @Override // uh0
    public final void a(dn9 dn9Var) {
        Exception jm4Var;
        Status status = (Status) dn9Var;
        boolean b = status.b();
        TaskCompletionSource taskCompletionSource = this.d;
        if (b) {
            taskCompletionSource.setResult(null);
            return;
        }
        String str = status.b;
        if (str == null || str.isEmpty()) {
            str = "User Action indexing error, please try again.";
        }
        switch (status.a) {
            case 17510:
                jm4Var = new jm4(str);
                break;
            case 17511:
                jm4Var = new jm4(str);
                break;
            case 17512:
            default:
                jm4Var = new em4(str);
                break;
            case 17513:
                jm4Var = new jm4(str);
                break;
            case 17514:
                jm4Var = new rkd(str);
                break;
        }
        taskCompletionSource.setException(jm4Var);
    }

    @Override // ytb
    public final void c(y55 y55Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        ald aldVar = (ald) ((bmd) y55Var).k();
        k83 k83Var = new k83(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = gwd.a;
        obtain.writeStrongBinder(k83Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            aldVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
