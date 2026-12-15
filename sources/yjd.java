// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yjd extends xed implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bkd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yjd(bkd bkdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = bkdVar;
    }

    @Override // xed
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        bkd bkdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                sjd.b(parcel);
                bbd.b();
                return false;
            case uv7.m1 /* 102 */:
                Status status = (Status) sjd.a(parcel, Status.CREATOR);
                sjd.b(parcel);
                switch (b) {
                    case 0:
                        bkdVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case uv7.n1 /* 103 */:
                Status status2 = (Status) sjd.a(parcel, Status.CREATOR);
                sjd.b(parcel);
                switch (b) {
                    case 1:
                        bkdVar.a(status2);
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
