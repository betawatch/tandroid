// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class xcf extends jpd implements IInterface {
    public final int b;

    public xcf(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        mif.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            tr7.i(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // jpd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            l58 l58Var = new l58(T());
            parcel2.writeNoException();
            o6e.b(parcel2, l58Var);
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
        if (obj instanceof xcf) {
            try {
                xcf xcfVar = (xcf) obj;
                if (xcfVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) l58.U(new l58(xcfVar.T())));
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
