// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class xoh extends n1g implements IInterface {
    public final int b;

    public xoh(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        dvh.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            yl7.j(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // n1g
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            oz7 oz7Var = new oz7(T());
            parcel2.writeNoException();
            sig.b(parcel2, oz7Var);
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
        if (obj instanceof xoh) {
            try {
                xoh xohVar = (xoh) obj;
                if (xohVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) oz7.U(new oz7(xohVar.T())));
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
