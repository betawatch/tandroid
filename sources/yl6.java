// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class yl6 {
    public static boolean a = false;
    public static int b = 1;
    public static final pmf c = new pmf(16);

    public static synchronized int a(Context context) {
        synchronized (yl6.class) {
            vye.i(context, "Context is null");
            Log.d("yl6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                v0e a2 = l8f.a(context);
                try {
                    xid Z = a2.Z();
                    vye.h(Z);
                    uxd.a = Z;
                    dpe b0 = a2.b0();
                    if (rvd.a == null) {
                        vye.i(b0, "delegate must not be null");
                        rvd.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        ws7 ws7Var = new ws7(context);
                        Parcel R = a2.R();
                        god.c(R, ws7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("yl6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("yl6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new iq2(e2);
                }
            } catch (y15 e3) {
                return e3.a;
            }
        }
    }
}
