// default package

import android.os.Parcel;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x1g extends yrd {
    public final lx5 Z(a78 a78Var, String str, int i, a78 a78Var2) {
        Parcel R = R();
        d9e.b(R, a78Var);
        R.writeString(str);
        R.writeInt(i);
        d9e.b(R, a78Var2);
        Parcel P = P(R, 2);
        lx5 T = a78.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final lx5 a0(a78 a78Var, String str, int i, a78 a78Var2) {
        Parcel R = R();
        d9e.b(R, a78Var);
        R.writeString(str);
        R.writeInt(i);
        d9e.b(R, a78Var2);
        Parcel P = P(R, 3);
        lx5 T = a78.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
