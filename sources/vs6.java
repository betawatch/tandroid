// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vs6 extends Binder implements go5 {
    public final WeakReference a;

    public vs6(vy6 vy6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(vy6Var);
    }

    @Override // go5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        vy6 vy6Var = (vy6) this.a.get();
        if (vy6Var != null) {
            vy6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // go5
    public final void g(int i) {
        vy6 vy6Var = (vy6) this.a.get();
        if (vy6Var != null) {
            vy6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // go5
    public final void i(int i) {
        vy6 vy6Var = (vy6) this.a.get();
        if (vy6Var != null) {
            vy6Var.e(12, Integer.valueOf(i), null);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        switch (i) {
            case 1:
                String readString = parcel.readString();
                Bundle bundle = (Bundle) nve.a(parcel, Bundle.CREATOR);
                vy6 vy6Var = (vy6) this.a.get();
                if (vy6Var != null) {
                    vy6Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                w95.h();
                return false;
            case 3:
                N((PlaybackStateCompat) nve.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                w95.h();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                w95.h();
                return false;
            case 6:
                w95.h();
                return false;
            case 7:
                w95.h();
                return false;
            case 8:
                w95.h();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                vy6 vy6Var2 = (vy6) this.a.get();
                if (vy6Var2 != null) {
                    vy6Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                vy6 vy6Var3 = (vy6) this.a.get();
                if (vy6Var3 != null) {
                    vy6Var3.e(13, null, null);
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
