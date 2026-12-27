// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class zcf extends dbf implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zcf(byte b) {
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

    public void T(Status status, mu7 mu7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(cff cffVar);

    public void V(Status status, ou7 ou7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // dbf
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) eef.a(parcel, Status.CREATOR);
                    mu7 mu7Var = (mu7) eef.a(parcel, mu7.CREATOR);
                    eef.d(parcel);
                    T(status, mu7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) eef.a(parcel, Status.CREATOR);
                    ou7 ou7Var = (ou7) eef.a(parcel, ou7.CREATOR);
                    eef.d(parcel);
                    V(status2, ou7Var);
                    break;
                } else {
                    if (i == 3) {
                        eef.d(parcel);
                        yaf.a();
                    } else if (i == 4) {
                        eef.d(parcel);
                        yaf.a();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        eef.d(parcel);
                        break;
                    case 4:
                        eef.d(parcel);
                        break;
                    case 6:
                        eef.d(parcel);
                        break;
                    case 7:
                        eef.d(parcel);
                        break;
                    case 8:
                        cff cffVar = (cff) eef.a(parcel, cff.CREATOR);
                        eef.d(parcel);
                        U(cffVar);
                        break;
                    case 9:
                        eef.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
