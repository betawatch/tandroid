// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wjd extends ved implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zjd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wjd(zjd zjdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = zjdVar;
    }

    @Override // ved
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        zjd zjdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                qjd.b(parcel);
                zad.b();
                return false;
            case sv7.m1 /* 102 */:
                Status status = (Status) qjd.a(parcel, Status.CREATOR);
                qjd.b(parcel);
                switch (b) {
                    case 0:
                        zjdVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case sv7.n1 /* 103 */:
                Status status2 = (Status) qjd.a(parcel, Status.CREATOR);
                qjd.b(parcel);
                switch (b) {
                    case 1:
                        zjdVar.a(status2);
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
