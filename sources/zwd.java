// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zwd extends xrd implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cxd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zwd(cxd cxdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = cxdVar;
    }

    @Override // xrd
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        cxd cxdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                twd.b(parcel);
                uod.b();
                return false;
            case j38.m1 /* 102 */:
                Status status = (Status) twd.a(parcel, Status.CREATOR);
                twd.b(parcel);
                switch (b) {
                    case 0:
                        cxdVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case j38.n1 /* 103 */:
                Status status2 = (Status) twd.a(parcel, Status.CREATOR);
                twd.b(parcel);
                switch (b) {
                    case 1:
                        cxdVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
