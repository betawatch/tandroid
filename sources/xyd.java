// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class xyd extends lad {
    public gh0 b;
    public final int c;

    public xyd(gh0 gh0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = gh0Var;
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
            gh0 gh0Var = this.b;
            u2f.i(gh0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            u2f.h(eyeVar);
            gh0Var.B = eyeVar;
            if (gh0Var.x()) {
                uu2 uu2Var = eyeVar.d;
                ls9 D = ls9.D();
                ms9 ms9Var = uu2Var == null ? null : uu2Var.a;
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
            Bundle bundle2 = eyeVar.a;
            u2f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
