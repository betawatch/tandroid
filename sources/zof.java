// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zof extends bub implements uh0 {
    public TaskCompletionSource d;
    public final /* synthetic */ ywd[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zof(ywd[] ywdVarArr) {
        super(null, false, 9004);
        this.e = ywdVarArr;
    }

    @Override // uh0
    public final void a(en9 en9Var) {
        Exception km4Var;
        Status status = (Status) en9Var;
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
                km4Var = new km4(str);
                break;
            case 17511:
                km4Var = new km4(str);
                break;
            case 17512:
            default:
                km4Var = new fm4(str);
                break;
            case 17513:
                km4Var = new km4(str);
                break;
            case 17514:
                km4Var = new tkd(str);
                break;
        }
        taskCompletionSource.setException(km4Var);
    }

    @Override // bub
    public final void c(z55 z55Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        cld cldVar = (cld) ((dmd) z55Var).k();
        k83 k83Var = new k83(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = iwd.a;
        obtain.writeStrongBinder(k83Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            cldVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
