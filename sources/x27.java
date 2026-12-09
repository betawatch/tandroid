// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class x27 extends Binder implements aq5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public x27(y27 y27Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(y27Var);
    }

    public final void a(wp5 wp5Var) {
        y27 y27Var = (y27) this.a.get();
        if (y27Var == null || wp5Var == null) {
            return;
        }
        y27Var.f.register(wp5Var, new j47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (y27Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [wp5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        wp5 wp5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        tn8 tn8Var = null;
        up5 up5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof wp5)) {
                    up5 up5Var2 = new up5();
                    up5Var2.a = readStrongBinder;
                    wp5Var = up5Var2;
                } else {
                    wp5Var = (wp5) queryLocalInterface;
                }
            }
            a(wp5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof wp5)) {
                    up5 up5Var3 = new up5();
                    up5Var3.a = readStrongBinder2;
                    up5Var = up5Var3;
                } else {
                    up5Var = (wp5) queryLocalInterface2;
                }
            }
            y27 y27Var = (y27) this.a.get();
            if (y27Var != null && up5Var != null) {
                y27Var.f.unregister(up5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (y27Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            y27 y27Var2 = (y27) this.a.get();
            if (y27Var2 != null) {
                tn8Var = y27Var2.g;
                iz6 iz6Var = y27Var2.i;
                if (tn8Var != null) {
                    float f = tn8Var.d;
                    long j = tn8Var.n;
                    int i4 = tn8Var.a;
                    long j2 = tn8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (iz6Var != null) {
                            Bundle bundle3 = iz6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = tn8Var.c;
                        long j7 = tn8Var.e;
                        int i5 = tn8Var.f;
                        CharSequence charSequence = tn8Var.h;
                        List list = tn8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        tn8Var = new tn8(tn8Var.a, j5, j6, tn8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, tn8Var.s, tn8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (tn8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            tn8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            y27 y27Var3 = (y27) this.a.get();
            i3 = y27Var3 != null ? y27Var3.j : -1;
            parcel2.getClass();
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 45) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            parcel2.getClass();
            parcel2.writeNoException();
            parcel2.writeInt(0);
            return true;
        }
        if (i == 47) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            y27 y27Var4 = (y27) this.a.get();
            i3 = y27Var4 != null ? y27Var4.k : -1;
            parcel2.getClass();
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i != 50) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.getClass();
            parcel2.writeString("android.support.v4.media.session.IMediaSession");
            return true;
        }
        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
        y27 y27Var5 = (y27) this.a.get();
        if (y27Var5 != null && (bundle = y27Var5.e) != null) {
            bundle2 = new Bundle(bundle);
        }
        parcel2.getClass();
        parcel2.writeNoException();
        if (bundle2 == null) {
            parcel2.writeInt(0);
            return true;
        }
        parcel2.writeInt(1);
        bundle2.writeToParcel(parcel2, 1);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
