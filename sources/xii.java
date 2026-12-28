// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class xii {
    public static final el6 a = new el6("MediaSessionUtils", null);

    public static ArrayList a(ivg ivgVar) {
        try {
            Parcel T = ivgVar.T(ivgVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(kv7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", ivg.class.getSimpleName()};
            el6 el6Var = a;
            Log.e(el6Var.a, el6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(ivg ivgVar) {
        try {
            Parcel T = ivgVar.T(ivgVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", ivg.class.getSimpleName()};
            el6 el6Var = a;
            Log.e(el6Var.a, el6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
