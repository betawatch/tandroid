// default package

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yy9 implements ServiceConnection {
    public in5 a;
    public final /* synthetic */ zy9 b;

    public yy9(zy9 zy9Var) {
        this.b = zy9Var;
    }

    public final boolean a() {
        return this.a != null;
    }

    public final boolean b(Intent intent, Bundle bundle) {
        in5 in5Var = this.a;
        if (in5Var != null) {
            gn5 gn5Var = (gn5) in5Var;
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.search.verification.api.ISearchActionVerificationService");
            int i = cl2.a;
            if (intent == null) {
                obtain.writeInt(0);
            } else {
                obtain.writeInt(1);
                intent.writeToParcel(obtain, 0);
            }
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            Parcel a = gn5Var.a(obtain, 1);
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
        in5 gn5Var;
        if (this.b.a) {
            Log.d("SAVerificationClientS", "onServiceConnected");
        }
        int i = hn5.a;
        if (iBinder == null) {
            gn5Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.search.verification.api.ISearchActionVerificationService");
            gn5Var = queryLocalInterface instanceof in5 ? (in5) queryLocalInterface : new gn5(iBinder);
        }
        this.a = gn5Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a = null;
        if (this.b.a) {
            Log.d("SAVerificationClientS", "onServiceDisconnected");
        }
    }
}
