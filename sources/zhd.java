// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zhd extends lad {
    public static final ki6 d = new ki6("AppVisibilityProxy", null);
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
            zv7 zv7Var = new zv7(this);
            parcel2.writeNoException();
            srd.d(parcel2, zv7Var);
            return true;
        }
        Set set = this.b;
        ki6 ki6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(ki6Var.a, ki6Var.d("onAppEnteredForeground", new Object[0]));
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
        Log.i(ki6Var.a, ki6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            cmd cmdVar = ((zld) it2.next()).a;
            cmd.f.b("Stopping RouteDiscovery.", new Object[0]);
            cmdVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                jpb jpbVar = cmdVar.e;
                i07 i07Var = (i07) jpbVar.c;
                if (i07Var == null) {
                    i07Var = i07.d((Context) jpbVar.b);
                    jpbVar.c = i07Var;
                }
                i07Var.h(cmdVar);
            } else {
                new le9(Looper.getMainLooper(), (byte) 3).post(new gld(cmdVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
