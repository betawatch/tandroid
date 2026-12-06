// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ztf {
    public static final zi6 a = new zi6("MediaSessionUtils", null);

    public static ArrayList a(h6e h6eVar) {
        try {
            Parcel T = h6eVar.T(h6eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(kt7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", h6e.class.getSimpleName()};
            zi6 zi6Var = a;
            Log.e(zi6Var.a, zi6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(h6e h6eVar) {
        try {
            Parcel T = h6eVar.T(h6eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", h6e.class.getSimpleName()};
            zi6 zi6Var = a;
            Log.e(zi6Var.a, zi6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
