// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class z8d extends d7d implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8d(byte b) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", (byte) 1);
        this.b = b;
        switch (b) {
            case 1:
                super("com.google.android.gms.signin.internal.ISignInCallbacks", (byte) 1);
                break;
            default:
                break;
        }
    }

    public void T(Status status, zi7 zi7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(cbd cbdVar);

    public void V(Status status, bj7 bj7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // d7d
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) ead.a(parcel, Status.CREATOR);
                    zi7 zi7Var = (zi7) ead.a(parcel, zi7.CREATOR);
                    ead.d(parcel);
                    T(status, zi7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) ead.a(parcel, Status.CREATOR);
                    bj7 bj7Var = (bj7) ead.a(parcel, bj7.CREATOR);
                    ead.d(parcel);
                    V(status2, bj7Var);
                    break;
                } else {
                    if (i == 3) {
                        ead.d(parcel);
                        w3d.b();
                    } else if (i == 4) {
                        ead.d(parcel);
                        w3d.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        ead.d(parcel);
                        break;
                    case 4:
                        ead.d(parcel);
                        break;
                    case 6:
                        ead.d(parcel);
                        break;
                    case 7:
                        ead.d(parcel);
                        break;
                    case 8:
                        cbd cbdVar = (cbd) ead.a(parcel, cbd.CREATOR);
                        ead.d(parcel);
                        U(cbdVar);
                        break;
                    case 9:
                        ead.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
