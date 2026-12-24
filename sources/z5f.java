// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class z5f extends hid implements IInterface {
    public final int b;

    public z5f(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        saf.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            o67.b(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // hid
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            o08 o08Var = new o08(T());
            parcel2.writeNoException();
            rzd.b(parcel2, o08Var);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.b);
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z5f) {
            try {
                z5f z5fVar = (z5f) obj;
                if (z5fVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) o08.U(new o08(z5fVar.T())));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b;
    }
}
