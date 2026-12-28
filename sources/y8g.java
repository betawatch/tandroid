// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y8g extends n1g {
    public static final el6 d = new el6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public y8g() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // n1g
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            oz7 oz7Var = new oz7(this);
            parcel2.writeNoException();
            pig.d(parcel2, oz7Var);
            return true;
        }
        Set set = this.b;
        el6 el6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(el6Var.a, el6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((xcg) it.next()).a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            if (i != 4) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(12451000);
            return true;
        }
        Log.i(el6Var.a, el6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            adg adgVar = ((xcg) it2.next()).a;
            adg.f.b("Stopping RouteDiscovery.", new Object[0]);
            adgVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                ck9 ck9Var = adgVar.e;
                q27 q27Var = (q27) ck9Var.c;
                if (q27Var == null) {
                    q27Var = q27.d((Context) ck9Var.b);
                    ck9Var.c = q27Var;
                }
                q27Var.h(adgVar);
            } else {
                new gh9(Looper.getMainLooper(), (byte) 3).post(new ecg(adgVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
