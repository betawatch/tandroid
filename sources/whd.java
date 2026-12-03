// default package

import android.os.Bundle;
import android.os.Parcel;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class whd extends mad {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whd(byte b) {
        super("com.google.android.gms.cast.internal.IBundleCallback", (byte) 4);
        this.b = b;
        switch (b) {
            case 1:
                super("com.google.android.gms.cast.internal.ICastDeviceControllerListener", (byte) 4);
                break;
            default:
                break;
        }
    }

    public abstract void T(is isVar, String str, String str2, boolean z);

    public abstract void U(Bundle bundle);

    public abstract void V(int i);

    public abstract void W(int i);

    public abstract void X(int i);

    public abstract void Y(lgd lgdVar);

    public abstract void Z(int i);

    public void a0(String str, byte[] bArr) {
        lqd.H.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    public abstract void c0(xgd xgdVar);

    @Override // mad
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Bundle bundle = (Bundle) trd.a(parcel, Bundle.CREATOR);
                    trd.b(parcel);
                    U(bundle);
                    break;
                }
                break;
            default:
                switch (i) {
                    case 1:
                        int readInt = parcel.readInt();
                        trd.b(parcel);
                        d0(readInt);
                        break;
                    case 2:
                        is isVar = (is) trd.a(parcel, is.CREATOR);
                        String readString = parcel.readString();
                        String readString2 = parcel.readString();
                        boolean z = parcel.readInt() != 0;
                        trd.b(parcel);
                        T(isVar, readString, readString2, z);
                        break;
                    case 3:
                        int readInt2 = parcel.readInt();
                        trd.b(parcel);
                        V(readInt2);
                        break;
                    case 4:
                        parcel.readString();
                        parcel.readDouble();
                        int i2 = trd.a;
                        parcel.readInt();
                        trd.b(parcel);
                        g0();
                        break;
                    case 5:
                        String readString3 = parcel.readString();
                        String readString4 = parcel.readString();
                        trd.b(parcel);
                        i0(readString3, readString4);
                        break;
                    case 6:
                        String readString5 = parcel.readString();
                        byte[] createByteArray = parcel.createByteArray();
                        trd.b(parcel);
                        a0(readString5, createByteArray);
                        break;
                    case 7:
                        int readInt3 = parcel.readInt();
                        trd.b(parcel);
                        X(readInt3);
                        break;
                    case 8:
                        int readInt4 = parcel.readInt();
                        trd.b(parcel);
                        Z(readInt4);
                        break;
                    case 9:
                        int readInt5 = parcel.readInt();
                        trd.b(parcel);
                        W(readInt5);
                        break;
                    case 10:
                        parcel.readString();
                        long readLong = parcel.readLong();
                        int readInt6 = parcel.readInt();
                        trd.b(parcel);
                        f0(readInt6, readLong);
                        break;
                    case 11:
                        parcel.readString();
                        long readLong2 = parcel.readLong();
                        trd.b(parcel);
                        e0(readLong2);
                        break;
                    case 12:
                        lgd lgdVar = (lgd) trd.a(parcel, lgd.CREATOR);
                        trd.b(parcel);
                        Y(lgdVar);
                        break;
                    case 13:
                        xgd xgdVar = (xgd) trd.a(parcel, xgd.CREATOR);
                        trd.b(parcel);
                        c0(xgdVar);
                        break;
                    case 14:
                        int readInt7 = parcel.readInt();
                        trd.b(parcel);
                        b0(readInt7);
                        break;
                    case 15:
                        int readInt8 = parcel.readInt();
                        trd.b(parcel);
                        h0(readInt8);
                        break;
                }
                break;
        }
        return true;
    }

    public abstract void d0(int i);

    public abstract void e0(long j);

    public abstract void f0(int i, long j);

    public void g0() {
        lqd.H.b("Deprecated callback: \"onStatusReceived\"", new Object[0]);
    }

    public abstract void i0(String str, String str2);

    public void b0(int i) {
    }

    public void h0(int i) {
    }
}
