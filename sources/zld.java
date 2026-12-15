// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zld extends ked {
    public static final zk6 d = new zk6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public zld() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // ked
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            ez7 ez7Var = new ez7(this);
            parcel2.writeNoException();
            qvd.d(parcel2, ez7Var);
            return true;
        }
        Set set = this.b;
        zk6 zk6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(zk6Var.a, zk6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((ypd) it.next()).a.m();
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
        Log.i(zk6Var.a, zk6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            bqd bqdVar = ((ypd) it2.next()).a;
            bqd.f.b("Stopping RouteDiscovery.", new Object[0]);
            bqdVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                jgc jgcVar = bqdVar.e;
                l27 l27Var = (l27) jgcVar.c;
                if (l27Var == null) {
                    l27Var = l27.d((Context) jgcVar.b);
                    jgcVar.c = l27Var;
                }
                l27Var.h(bqdVar);
            } else {
                new xh9(Looper.getMainLooper(), (byte) 3).post(new fpd(bqdVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
