// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class wue extends d7d implements IInterface {
    public final int b;

    public wue(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        hze.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            c17.c(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // d7d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            gt7 gt7Var = new gt7(T());
            parcel2.writeNoException();
            mod.b(parcel2, gt7Var);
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
        if (obj instanceof wue) {
            try {
                wue wueVar = (wue) obj;
                if (wueVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) gt7.U(new gt7(wueVar.T())));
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
