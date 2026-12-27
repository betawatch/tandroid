// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wxf extends o9f {
    public aj0 b;
    public final int c;

    public wxf(aj0 aj0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = aj0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // o9f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) vqf.a(parcel, Bundle.CREATOR);
            vqf.c(parcel);
            t2h.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            vqf.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            cxg cxgVar = (cxg) vqf.a(parcel, cxg.CREATOR);
            vqf.c(parcel);
            aj0 aj0Var = this.b;
            t2h.i(aj0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            t2h.h(cxgVar);
            aj0Var.B = cxgVar;
            if (aj0Var.x()) {
                ox2 ox2Var = cxgVar.d;
                h3a C = h3a.C();
                i3a i3aVar = ox2Var == null ? null : ox2Var.a;
                synchronized (C) {
                    if (i3aVar == null) {
                        i3aVar = h3a.d;
                    } else {
                        i3a i3aVar2 = (i3a) C.b;
                        if (i3aVar2 != null) {
                        }
                    }
                    C.b = i3aVar;
                }
            }
            Bundle bundle2 = cxgVar.a;
            t2h.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
