// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zu6 extends Binder implements rq5 {
    public final WeakReference a;

    public zu6(z07 z07Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(z07Var);
    }

    @Override // rq5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        z07 z07Var = (z07) this.a.get();
        if (z07Var != null) {
            z07Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // rq5
    public final void g(int i) {
        z07 z07Var = (z07) this.a.get();
        if (z07Var != null) {
            z07Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // rq5
    public final void i(int i) {
        z07 z07Var = (z07) this.a.get();
        if (z07Var != null) {
            z07Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) yze.a(parcel, Bundle.CREATOR);
                z07 z07Var = (z07) this.a.get();
                if (z07Var != null) {
                    z07Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                e95.i();
                return false;
            case 3:
                N((PlaybackStateCompat) yze.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                e95.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                e95.i();
                return false;
            case 6:
                e95.i();
                return false;
            case 7:
                e95.i();
                return false;
            case 8:
                e95.i();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                z07 z07Var2 = (z07) this.a.get();
                if (z07Var2 != null) {
                    z07Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                z07 z07Var3 = (z07) this.a.get();
                if (z07Var3 != null) {
                    z07Var3.e(13, null, null);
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
