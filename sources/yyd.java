// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class yyd extends mad {
    public fh0 b;
    public final int c;

    public yyd(fh0 fh0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = fh0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // mad
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) wrd.a(parcel, Bundle.CREATOR);
            wrd.c(parcel);
            v2f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            wrd.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            fye fyeVar = (fye) wrd.a(parcel, fye.CREATOR);
            wrd.c(parcel);
            fh0 fh0Var = this.b;
            v2f.i(fh0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            v2f.h(fyeVar);
            fh0Var.B = fyeVar;
            if (fh0Var.x()) {
                tu2 tu2Var = fyeVar.d;
                ls9 D = ls9.D();
                ms9 ms9Var = tu2Var == null ? null : tu2Var.a;
                synchronized (D) {
                    if (ms9Var == null) {
                        ms9Var = ls9.d;
                    } else {
                        ms9 ms9Var2 = (ms9) D.b;
                        if (ms9Var2 != null) {
                        }
                    }
                    D.b = ms9Var;
                }
            }
            Bundle bundle2 = fyeVar.a;
            v2f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
