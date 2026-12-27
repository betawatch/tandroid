// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vte implements ylf {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public vte(Context context, Looper looper, rzb rzbVar) {
        this.c = new y4b(context.getApplicationContext(), (byte) 7);
        this.d = rzbVar.a(looper, null);
        this.e = rzbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        tzb tzbVar = (tzb) this.d;
        if (z && z2) {
            tzbVar.f(new i64(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((tzb) this.e).g(new pse(this, atomicBoolean, (byte) 4), 1000L);
        tzbVar.f(new yc1((Object) this, (Object) atomicBoolean, z, z2, (byte) 6));
    }

    public final void b(boolean z) {
        if (this.b != z) {
            this.b = z;
            if (this.a) {
                a(true, z);
            }
        }
    }

    @Override // ylf
    public final ArrayList e(n26 n26Var) {
        if (((yfh) this.e) == null) {
            zzb();
        }
        yfh yfhVar = (yfh) this.e;
        t2h.h(yfhVar);
        if (!this.a) {
            try {
                yfhVar.V(yfhVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new ot7("Failed to init thin image labeler.", e);
            }
        }
        int i = n26Var.b;
        int i2 = n26Var.c;
        int a = bjg.a(n26Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = n26Var.a;
        t2h.h(bitmap);
        h68 h68Var = new h68(bitmap);
        try {
            Parcel R = yfhVar.R();
            int i3 = erf.a;
            R.writeStrongBinder(h68Var);
            R.writeInt(1);
            int r = s4h.r(R, 20293);
            s4h.q(R, 1, 4);
            R.writeInt(-1);
            s4h.q(R, 2, 4);
            R.writeInt(i);
            s4h.q(R, 3, 4);
            R.writeInt(i2);
            s4h.q(R, 4, 4);
            R.writeInt(a);
            s4h.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            s4h.s(R, r);
            Parcel T = yfhVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(igh.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                igh ighVar = (igh) obj;
                arrayList.add(new ly5(ighVar.b, ighVar.d, ighVar.a, ighVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new ot7("Failed to run thin image labeler.", e2);
        }
    }

    @Override // ylf
    public final void zzb() {
        fgh aghVar;
        Context context = (Context) this.c;
        if (((yfh) this.e) != null) {
            return;
        }
        try {
            IBinder b = kz3.c(context, kz3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = dgh.b;
            if (b == null) {
                aghVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                aghVar = queryLocalInterface instanceof fgh ? (fgh) queryLocalInterface : new agh(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
            }
            this.e = ((agh) aghVar).Z(new h68(context), new ngh(((oy5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new ot7("Failed to create thin image labeler.", e);
        } catch (hz3 unused) {
            if (!this.b) {
                n98.a(context);
                this.b = true;
            }
            throw new ot7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override // ylf
    public final void zzc() {
        yfh yfhVar = (yfh) this.e;
        if (yfhVar != null) {
            try {
                yfhVar.V(yfhVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public vte(Context context, oy5 oy5Var) {
        this.c = context;
        this.d = oy5Var;
    }
}
