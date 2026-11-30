// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xfd extends j8d {
    public static final rg6 d = new rg6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public xfd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // j8d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            eu7 eu7Var = new eu7(this);
            parcel2.writeNoException();
            ppd.d(parcel2, eu7Var);
            return true;
        }
        Set set = this.b;
        rg6 rg6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(rg6Var.a, rg6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((wjd) it.next()).a.m();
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
        Log.i(rg6Var.a, rg6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            zjd zjdVar = ((wjd) it2.next()).a;
            zjd.f.b("Stopping RouteDiscovery.", new Object[0]);
            zjdVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                gbb gbbVar = zjdVar.e;
                qy6 qy6Var = (qy6) gbbVar.c;
                if (qy6Var == null) {
                    qy6Var = qy6.d((Context) gbbVar.b);
                    gbbVar.c = qy6Var;
                }
                qy6Var.h(zjdVar);
            } else {
                new qc9(Looper.getMainLooper(), (byte) 3).post(new djd(zjdVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
