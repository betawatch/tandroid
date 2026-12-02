// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class yxd extends n9d {
    public sg0 b;
    public final int c;

    public yxd(sg0 sg0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = sg0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // n9d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) wqd.a(parcel, Bundle.CREATOR);
            wqd.c(parcel);
            x1f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            wqd.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            hxe hxeVar = (hxe) wqd.a(parcel, hxe.CREATOR);
            wqd.c(parcel);
            sg0 sg0Var = this.b;
            x1f.i(sg0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            x1f.h(hxeVar);
            sg0Var.B = hxeVar;
            if (sg0Var.x()) {
                bu2 bu2Var = hxeVar.d;
                vr9 z = vr9.z();
                wr9 wr9Var = bu2Var == null ? null : bu2Var.a;
                synchronized (z) {
                    if (wr9Var == null) {
                        wr9Var = vr9.d;
                    } else {
                        wr9 wr9Var2 = (wr9) z.b;
                        if (wr9Var2 != null) {
                        }
                    }
                    z.b = wr9Var;
                }
            }
            Bundle bundle2 = hxeVar.a;
            x1f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
