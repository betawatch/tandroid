// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class yzh extends tcg implements IInterface {
    public final int b;

    public yzh(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        c7i.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            ig7.j(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // tcg
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            xt7 xt7Var = new xt7(T());
            parcel2.writeNoException();
            utg.b(parcel2, xt7Var);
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
        if (obj instanceof yzh) {
            try {
                yzh yzhVar = (yzh) obj;
                if (yzhVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) xt7.U(new xt7(yzhVar.T())));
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
