// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vmf extends fsb implements uh0 {
    public TaskCompletionSource d;
    public final /* synthetic */ vud[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vmf(vud[] vudVarArr) {
        super(null, false, 9004);
        this.e = vudVarArr;
    }

    @Override // uh0
    public final void a(wl9 wl9Var) {
        Exception tl4Var;
        Status status = (Status) wl9Var;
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
                tl4Var = new tl4(str);
                break;
            case 17511:
                tl4Var = new tl4(str);
                break;
            case 17512:
            default:
                tl4Var = new ol4(str);
                break;
            case 17513:
                tl4Var = new tl4(str);
                break;
            case 17514:
                tl4Var = new oid(str);
                break;
        }
        taskCompletionSource.setException(tl4Var);
    }

    @Override // fsb
    public final void c(h55 h55Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        xid xidVar = (xid) ((yjd) h55Var).k();
        w73 w73Var = new w73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = fud.a;
        obtain.writeStrongBinder(w73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            xidVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
