// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class yze extends gcd implements IInterface {
    public final int b;

    public yze(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        r4f.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            s37.b(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // gcd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            px7 px7Var = new px7(T());
            parcel2.writeNoException();
            qtd.b(parcel2, px7Var);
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
        if (obj instanceof yze) {
            try {
                yze yzeVar = (yze) obj;
                if (yzeVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) px7.U(new px7(yzeVar.T())));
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
