// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y07 extends Binder implements ov5 {
    public final WeakReference a;

    public y07(x67 x67Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(x67Var);
    }

    @Override // ov5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        x67 x67Var = (x67) this.a.get();
        if (x67Var != null) {
            x67Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // ov5
    public final void g(int i) {
        x67 x67Var = (x67) this.a.get();
        if (x67Var != null) {
            x67Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // ov5
    public final void i(int i) {
        x67 x67Var = (x67) this.a.get();
        if (x67Var != null) {
            x67Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) dbf.a(parcel, Bundle.CREATOR);
                x67 x67Var = (x67) this.a.get();
                if (x67Var != null) {
                    x67Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                wd5.i();
                return false;
            case 3:
                N((PlaybackStateCompat) dbf.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                wd5.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                wd5.i();
                return false;
            case 6:
                wd5.i();
                return false;
            case 7:
                wd5.i();
                return false;
            case 8:
                wd5.i();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                x67 x67Var2 = (x67) this.a.get();
                if (x67Var2 != null) {
                    x67Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                x67 x67Var3 = (x67) this.a.get();
                if (x67Var3 != null) {
                    x67Var3.e(13, null, null);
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
