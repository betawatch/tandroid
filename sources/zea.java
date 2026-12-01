// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zea {
    public static final oh6 c = new oh6("SessionManager", null);
    public final zkd a;
    public final Context b;

    public zea(zkd zkdVar, Context context) {
        this.a = zkdVar;
        this.b = context;
    }

    public final void a(afa afaVar) {
        x1f.e("Must be called from the main thread.");
        try {
            zkd zkdVar = this.a;
            und undVar = new und(afaVar);
            Parcel R = zkdVar.R();
            tqd.d(R, undVar);
            zkdVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", zkd.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        oh6 oh6Var = c;
        x1f.e("Must be called from the main thread.");
        try {
            Log.i(oh6Var.a, oh6Var.d("End session for %s", this.b.getPackageName()));
            zkd zkdVar = this.a;
            Parcel R = zkdVar.R();
            int i = tqd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            zkdVar.V(R, 6);
        } catch (RemoteException e) {
            oh6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", zkd.class.getSimpleName());
        }
    }

    public final ae1 c() {
        x1f.e("Must be called from the main thread.");
        tda d = d();
        if (d == null || !(d instanceof ae1)) {
            return null;
        }
        return (ae1) d;
    }

    public final tda d() {
        x1f.e("Must be called from the main thread.");
        try {
            zkd zkdVar = this.a;
            Parcel T = zkdVar.T(zkdVar.R(), 1);
            ao5 T2 = jv7.T(T.readStrongBinder());
            T.recycle();
            return (tda) jv7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", zkd.class.getSimpleName());
            return null;
        }
    }
}
