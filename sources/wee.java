// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wee extends oqd {
    public dj0 b;
    public final int c;

    public wee(dj0 dj0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = dj0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // oqd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) u7e.a(parcel, Bundle.CREATOR);
            u7e.c(parcel);
            rjf.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            u7e.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            cef cefVar = (cef) u7e.a(parcel, cef.CREATOR);
            u7e.c(parcel);
            dj0 dj0Var = this.b;
            rjf.i(dj0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            rjf.h(cefVar);
            dj0Var.B = cefVar;
            if (dj0Var.x()) {
                vx2 vx2Var = cefVar.d;
                m3a V = m3a.V();
                n3a n3aVar = vx2Var == null ? null : vx2Var.a;
                synchronized (V) {
                    if (n3aVar == null) {
                        n3aVar = m3a.d;
                    } else {
                        n3a n3aVar2 = (n3a) V.b;
                        if (n3aVar2 != null) {
                        }
                    }
                    V.b = n3aVar;
                }
            }
            Bundle bundle2 = cefVar.a;
            rjf.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
