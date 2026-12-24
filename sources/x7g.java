// default package

import android.os.Parcel;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x7g extends yrd {
    public final f8g Z(a78 a78Var, r7g r7gVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = n9e.a;
        obtain.writeStrongBinder(a78Var);
        obtain.writeInt(1);
        r7gVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        f8g createFromParcel = T.readInt() == 0 ? null : f8g.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
