// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zhd extends zcd implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cid c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zhd(cid cidVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = cidVar;
    }

    @Override // zcd
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        cid cidVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                thd.b(parcel);
                c9d.b();
                return false;
            case dv7.m1 /* 102 */:
                Status status = (Status) thd.a(parcel, Status.CREATOR);
                thd.b(parcel);
                switch (b) {
                    case 0:
                        cidVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case dv7.n1 /* 103 */:
                Status status2 = (Status) thd.a(parcel, Status.CREATOR);
                thd.b(parcel);
                switch (b) {
                    case 1:
                        cidVar.a(status2);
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
