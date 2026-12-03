// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class zyd extends omd implements j4e {
    public static j4e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        return queryLocalInterface instanceof j4e ? (j4e) queryLocalInterface : new rsd(iBinder);
    }
}
