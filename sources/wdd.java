// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class wdd extends acd implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wdd(byte b) {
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

    public void T(Status status, ll7 ll7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(zfd zfdVar);

    public void V(Status status, nl7 nl7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // acd
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) bfd.a(parcel, Status.CREATOR);
                    ll7 ll7Var = (ll7) bfd.a(parcel, ll7.CREATOR);
                    bfd.d(parcel);
                    T(status, ll7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) bfd.a(parcel, Status.CREATOR);
                    nl7 nl7Var = (nl7) bfd.a(parcel, nl7.CREATOR);
                    bfd.d(parcel);
                    V(status2, nl7Var);
                    break;
                } else {
                    if (i == 3) {
                        bfd.d(parcel);
                        b8d.b();
                    } else if (i == 4) {
                        bfd.d(parcel);
                        b8d.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        bfd.d(parcel);
                        break;
                    case 4:
                        bfd.d(parcel);
                        break;
                    case 6:
                        bfd.d(parcel);
                        break;
                    case 7:
                        bfd.d(parcel);
                        break;
                    case 8:
                        zfd zfdVar = (zfd) bfd.a(parcel, zfd.CREATOR);
                        bfd.d(parcel);
                        U(zfdVar);
                        break;
                    case 9:
                        bfd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
