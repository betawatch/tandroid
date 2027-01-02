// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class vti {
    public static final dg6 a = new dg6("MediaSessionUtils", null);

    public static ArrayList a(k6h k6hVar) {
        try {
            Parcel T = k6hVar.T(k6hVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(up7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", k6h.class.getSimpleName()};
            dg6 dg6Var = a;
            Log.e(dg6Var.a, dg6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(k6h k6hVar) {
        try {
            Parcel T = k6hVar.T(k6hVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", k6h.class.getSimpleName()};
            dg6 dg6Var = a;
            Log.e(dg6Var.a, dg6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
