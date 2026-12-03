// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xyd extends lad {
    public fh0 b;
    public final int c;

    public xyd(fh0 fh0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = fh0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // lad
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) vrd.a(parcel, Bundle.CREATOR);
            vrd.c(parcel);
            u2f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            vrd.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            eye eyeVar = (eye) vrd.a(parcel, eye.CREATOR);
            vrd.c(parcel);
            fh0 fh0Var = this.b;
            u2f.i(fh0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            u2f.h(eyeVar);
            fh0Var.B = eyeVar;
            if (fh0Var.x()) {
                tu2 tu2Var = eyeVar.d;
                ks9 D = ks9.D();
                ls9 ls9Var = tu2Var == null ? null : tu2Var.a;
                synchronized (D) {
                    if (ls9Var == null) {
                        ls9Var = ks9.d;
                    } else {
                        ls9 ls9Var2 = (ls9) D.b;
                        if (ls9Var2 != null) {
                        }
                    }
                    D.b = ls9Var;
                }
            }
            Bundle bundle2 = eyeVar.a;
            u2f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
