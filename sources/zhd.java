// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zhd extends lad {
    public static final ii6 d = new ii6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public zhd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // lad
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            yv7 yv7Var = new yv7(this);
            parcel2.writeNoException();
            srd.d(parcel2, yv7Var);
            return true;
        }
        Set set = this.b;
        ii6 ii6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(ii6Var.a, ii6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zld) it.next()).a.m();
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
        Log.i(ii6Var.a, ii6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            cmd cmdVar = ((zld) it2.next()).a;
            cmd.f.b("Stopping RouteDiscovery.", new Object[0]);
            cmdVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                ipb ipbVar = cmdVar.e;
                h07 h07Var = (h07) ipbVar.c;
                if (h07Var == null) {
                    h07Var = h07.d((Context) ipbVar.b);
                    ipbVar.c = h07Var;
                }
                h07Var.h(cmdVar);
            } else {
                new ke9(Looper.getMainLooper(), (byte) 3).post(new gld(cmdVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
