// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class ycd extends d7d implements IInterface {
    public ycd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(ele eleVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // d7d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw yqb.m(parcel);
            case 3:
                throw yqb.m(parcel);
            case 4:
                throw yqb.m(parcel);
            case 5:
                throw yqb.m(parcel);
            case 6:
                throw yqb.m(parcel);
            case 7:
                ele eleVar = (ele) bpd.a(parcel, ele.CREATOR);
                bpd.b(parcel);
                T(eleVar);
                break;
            case 8:
                throw yqb.m(parcel);
            case 9:
                throw yqb.m(parcel);
            case 10:
                throw yqb.m(parcel);
            case 11:
                bpd.b(parcel);
                U();
                break;
            case 12:
                throw yqb.m(parcel);
            case 13:
                throw yqb.m(parcel);
            case 14:
                throw yqb.m(parcel);
            case 15:
                throw yqb.m(parcel);
            case 16:
                throw yqb.m(parcel);
            case 17:
                throw yqb.m(parcel);
            case 18:
                throw yqb.m(parcel);
            case 19:
                throw yqb.m(parcel);
            case 20:
                throw yqb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw yqb.m(parcel);
            case 23:
                throw yqb.m(parcel);
            case 26:
                throw yqb.m(parcel);
            case 27:
                throw yqb.m(parcel);
            case 28:
                throw yqb.m(parcel);
            case 29:
                throw yqb.m(parcel);
            case op7.S /* 30 */:
                throw yqb.m(parcel);
            case 34:
                throw yqb.m(parcel);
            case 35:
                throw yqb.m(parcel);
            case 36:
                throw yqb.m(parcel);
            case 37:
                throw yqb.m(parcel);
            case 38:
                throw yqb.m(parcel);
            case 39:
                throw yqb.m(parcel);
            case 40:
                throw yqb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
