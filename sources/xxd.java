// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xxd extends m9d {
    public sg0 b;
    public final int c;

    public xxd(sg0 sg0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = sg0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // m9d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) vqd.a(parcel, Bundle.CREATOR);
            vqd.c(parcel);
            w1f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            vqd.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            gxe gxeVar = (gxe) vqd.a(parcel, gxe.CREATOR);
            vqd.c(parcel);
            sg0 sg0Var = this.b;
            w1f.i(sg0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            w1f.h(gxeVar);
            sg0Var.B = gxeVar;
            if (sg0Var.x()) {
                bu2 bu2Var = gxeVar.d;
                tr9 z = tr9.z();
                ur9 ur9Var = bu2Var == null ? null : bu2Var.a;
                synchronized (z) {
                    if (ur9Var == null) {
                        ur9Var = tr9.d;
                    } else {
                        ur9 ur9Var2 = (ur9) z.b;
                        if (ur9Var2 != null) {
                        }
                    }
                    z.b = ur9Var;
                }
            }
            Bundle bundle2 = gxeVar.a;
            w1f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
