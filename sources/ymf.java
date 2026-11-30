// default package

import android.os.Parcel;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ymf extends s6d {
    public final gnf Z(ws7 ws7Var, smf smfVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = kod.a;
        obtain.writeStrongBinder(ws7Var);
        obtain.writeInt(1);
        smfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        gnf createFromParcel = T.readInt() == 0 ? null : gnf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
