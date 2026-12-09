// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ved extends zcd implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ved(byte b) {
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

    public void T(Status status, xm7 xm7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(ygd ygdVar);

    public void V(Status status, zm7 zm7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // zcd
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) agd.a(parcel, Status.CREATOR);
                    xm7 xm7Var = (xm7) agd.a(parcel, xm7.CREATOR);
                    agd.d(parcel);
                    T(status, xm7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) agd.a(parcel, Status.CREATOR);
                    zm7 zm7Var = (zm7) agd.a(parcel, zm7.CREATOR);
                    agd.d(parcel);
                    V(status2, zm7Var);
                    break;
                } else {
                    if (i == 3) {
                        agd.d(parcel);
                        c9d.b();
                    } else if (i == 4) {
                        agd.d(parcel);
                        c9d.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        agd.d(parcel);
                        break;
                    case 4:
                        agd.d(parcel);
                        break;
                    case 6:
                        agd.d(parcel);
                        break;
                    case 7:
                        agd.d(parcel);
                        break;
                    case 8:
                        ygd ygdVar = (ygd) agd.a(parcel, ygd.CREATOR);
                        agd.d(parcel);
                        U(ygdVar);
                        break;
                    case 9:
                        agd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
