// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xhg extends xcg implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ aig c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xhg(aig aigVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = aigVar;
    }

    @Override // xcg
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        aig aigVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                rhg.b(parcel);
                scg.a();
                return false;
            case ws7.m1 /* 102 */:
                Status status = (Status) rhg.a(parcel, Status.CREATOR);
                rhg.b(parcel);
                switch (b) {
                    case 0:
                        aigVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case ws7.n1 /* 103 */:
                Status status2 = (Status) rhg.a(parcel, Status.CREATOR);
                rhg.b(parcel);
                switch (b) {
                    case 1:
                        aigVar.a(status2);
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
