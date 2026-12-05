// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class vhd extends acd implements IInterface {
    public vhd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(bqe bqeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // acd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw wub.n(parcel);
            case 3:
                throw wub.n(parcel);
            case 4:
                throw wub.n(parcel);
            case 5:
                throw wub.n(parcel);
            case 6:
                throw wub.n(parcel);
            case 7:
                bqe bqeVar = (bqe) aud.a(parcel, bqe.CREATOR);
                aud.b(parcel);
                T(bqeVar);
                break;
            case 8:
                throw wub.n(parcel);
            case 9:
                throw wub.n(parcel);
            case 10:
                throw wub.n(parcel);
            case 11:
                aud.b(parcel);
                U();
                break;
            case 12:
                throw wub.n(parcel);
            case 13:
                throw wub.n(parcel);
            case 14:
                throw wub.n(parcel);
            case 15:
                throw wub.n(parcel);
            case 16:
                throw wub.n(parcel);
            case 17:
                throw wub.n(parcel);
            case 18:
                throw wub.n(parcel);
            case 19:
                throw wub.n(parcel);
            case 20:
                throw wub.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw wub.n(parcel);
            case 23:
                throw wub.n(parcel);
            case 26:
                throw wub.n(parcel);
            case 27:
                throw wub.n(parcel);
            case 28:
                throw wub.n(parcel);
            case 29:
                throw wub.n(parcel);
            case rt7.S /* 30 */:
                throw wub.n(parcel);
            case 34:
                throw wub.n(parcel);
            case 35:
                throw wub.n(parcel);
            case 36:
                throw wub.n(parcel);
            case 37:
                throw wub.n(parcel);
            case 38:
                throw wub.n(parcel);
            case 39:
                throw wub.n(parcel);
            case 40:
                throw wub.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
