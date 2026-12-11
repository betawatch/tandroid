// default package

import android.os.Parcel;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ysf extends tcd {
    public final gtf Z(hy7 hy7Var, ssf ssfVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = mud.a;
        obtain.writeStrongBinder(hy7Var);
        obtain.writeInt(1);
        ssfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        gtf createFromParcel = T.readInt() == 0 ? null : gtf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
