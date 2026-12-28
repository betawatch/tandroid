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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wlf implements vdg {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public wlf(Context context, Looper looper, apb apbVar) {
        this.c = new ck9(context.getApplicationContext(), (byte) 13);
        this.d = apbVar.a(looper, null);
        this.e = apbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        cpb cpbVar = (cpb) this.d;
        if (z && z2) {
            cpbVar.f(new f34(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((cpb) this.e).g(new qkf(this, atomicBoolean, (byte) 4), 1000L);
        cpbVar.f(new rb1((Object) this, (Object) atomicBoolean, z, z2, (byte) 6));
    }

    public final void b(boolean z) {
        if (this.b != z) {
            this.b = z;
            if (this.a) {
                a(true, z);
            }
        }
    }

    @Override // vdg
    public final ArrayList e(zw5 zw5Var) {
        if (((v7i) this.e) == null) {
            zzb();
        }
        v7i v7iVar = (v7i) this.e;
        dvh.h(v7iVar);
        if (!this.a) {
            try {
                v7iVar.V(v7iVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new zm7("Failed to init thin image labeler.", e);
            }
        }
        int i = zw5Var.b;
        int i2 = zw5Var.c;
        int a = tbh.a(zw5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = zw5Var.a;
        dvh.h(bitmap);
        oz7 oz7Var = new oz7(bitmap);
        try {
            Parcel R = v7iVar.R();
            int i3 = bjg.a;
            R.writeStrongBinder(oz7Var);
            R.writeInt(1);
            int r = wwh.r(R, 20293);
            wwh.q(R, 1, 4);
            R.writeInt(-1);
            wwh.q(R, 2, 4);
            R.writeInt(i);
            wwh.q(R, 3, 4);
            R.writeInt(i2);
            wwh.q(R, 4, 4);
            R.writeInt(a);
            wwh.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            wwh.s(R, r);
            Parcel T = v7iVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(f8i.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                f8i f8iVar = (f8i) obj;
                arrayList.add(new ys5(f8iVar.b, f8iVar.d, f8iVar.a, f8iVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new zm7("Failed to run thin image labeler.", e2);
        }
    }

    @Override // vdg
    public final void zzb() {
        c8i x7iVar;
        Context context = (Context) this.c;
        if (((v7i) this.e) != null) {
            return;
        }
        try {
            IBinder b = kw3.c(context, kw3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = a8i.b;
            if (b == null) {
                x7iVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                x7iVar = queryLocalInterface instanceof c8i ? (c8i) queryLocalInterface : new x7i(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
            }
            this.e = ((x7i) x7iVar).Z(new oz7(context), new k8i(((bt5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new zm7("Failed to create thin image labeler.", e);
        } catch (hw3 unused) {
            if (!this.b) {
                u28.a(context);
                this.b = true;
            }
            throw new zm7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override // vdg
    public final void zzc() {
        v7i v7iVar = (v7i) this.e;
        if (v7iVar != null) {
            try {
                v7iVar.V(v7iVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public wlf(Context context, bt5 bt5Var) {
        this.c = context;
        this.d = bt5Var;
    }
}
