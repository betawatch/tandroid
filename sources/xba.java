// default package

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xba implements ServiceConnection {
    public jw5 a;
    public final /* synthetic */ yba b;

    public xba(yba ybaVar) {
        this.b = ybaVar;
    }

    public final boolean a() {
        return this.a != null;
    }

    public final boolean b(Intent intent, Bundle bundle) {
        jw5 jw5Var = this.a;
        if (jw5Var != null) {
            hw5 hw5Var = (hw5) jw5Var;
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.search.verification.api.ISearchActionVerificationService");
            int i = ho2.a;
            if (intent == null) {
                obtain.writeInt(0);
            } else {
                obtain.writeInt(1);
                intent.writeToParcel(obtain, 0);
            }
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            Parcel a = hw5Var.a(obtain, 1);
            boolean z = a.readInt() != 0;
            a.recycle();
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        jw5 hw5Var;
        if (this.b.a) {
            Log.d("SAVerificationClientS", "onServiceConnected");
        }
        int i = iw5.a;
        if (iBinder == null) {
            hw5Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.search.verification.api.ISearchActionVerificationService");
            hw5Var = queryLocalInterface instanceof jw5 ? (jw5) queryLocalInterface : new hw5(iBinder);
        }
        this.a = hw5Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a = null;
        if (this.b.a) {
            Log.d("SAVerificationClientS", "onServiceDisconnected");
        }
    }
}
