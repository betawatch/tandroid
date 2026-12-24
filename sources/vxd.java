// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class vxd extends xrd implements IInterface {
    public vxd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(s5f s5fVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // xrd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw xyb.m(parcel);
            case 3:
                throw xyb.m(parcel);
            case 4:
                throw xyb.m(parcel);
            case 5:
                throw xyb.m(parcel);
            case 6:
                throw xyb.m(parcel);
            case 7:
                s5f s5fVar = (s5f) s9e.a(parcel, s5f.CREATOR);
                s9e.b(parcel);
                T(s5fVar);
                break;
            case 8:
                throw xyb.m(parcel);
            case 9:
                throw xyb.m(parcel);
            case 10:
                throw xyb.m(parcel);
            case 11:
                s9e.b(parcel);
                U();
                break;
            case 12:
                throw xyb.m(parcel);
            case 13:
                throw xyb.m(parcel);
            case 14:
                throw xyb.m(parcel);
            case 15:
                throw xyb.m(parcel);
            case 16:
                throw xyb.m(parcel);
            case 17:
                throw xyb.m(parcel);
            case 18:
                throw xyb.m(parcel);
            case 19:
                throw xyb.m(parcel);
            case 20:
                throw xyb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw xyb.m(parcel);
            case 23:
                throw xyb.m(parcel);
            case 26:
                throw xyb.m(parcel);
            case 27:
                throw xyb.m(parcel);
            case 28:
                throw xyb.m(parcel);
            case 29:
                throw xyb.m(parcel);
            case j38.S /* 30 */:
                throw xyb.m(parcel);
            case 34:
                throw xyb.m(parcel);
            case 35:
                throw xyb.m(parcel);
            case 36:
                throw xyb.m(parcel);
            case 37:
                throw xyb.m(parcel);
            case 38:
                throw xyb.m(parcel);
            case 39:
                throw xyb.m(parcel);
            case 40:
                throw xyb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
