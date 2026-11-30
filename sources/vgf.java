// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vgf extends mmb implements kg0 {
    public TaskCompletionSource d;
    public final /* synthetic */ tod[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vgf(tod[] todVarArr) {
        super(null, false, 9004);
        this.e = todVarArr;
    }

    @Override // kg0
    public final void a(sg9 sg9Var) {
        Exception hj4Var;
        Status status = (Status) sg9Var;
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
                hj4Var = new hj4(str);
                break;
            case 17511:
                hj4Var = new hj4(str);
                break;
            case 17512:
            default:
                hj4Var = new cj4(str);
                break;
            case 17513:
                hj4Var = new hj4(str);
                break;
            case 17514:
                hj4Var = new ocd(str);
                break;
        }
        taskCompletionSource.setException(hj4Var);
    }

    @Override // mmb
    public final void c(a15 a15Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        xcd xcdVar = (xcd) ((ydd) a15Var).k();
        y53 y53Var = new y53(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = dod.a;
        obtain.writeStrongBinder(y53Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            xcdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
