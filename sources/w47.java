// default package

import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class w47 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ w47(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i = 0;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        PendingIntent pendingIntent = null;
        String str = null;
        ArrayList arrayList = null;
        String str2 = null;
        ArrayList arrayList2 = null;
        String str3 = null;
        zr5 zr5Var = null;
        Bundle bundle = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                return new y47(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new z47(token, null);
            case 3:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 4:
                rs7 rs7Var = new rs7(parcel);
                rs7Var.a = parcel.readInt();
                return rs7Var;
            case 5:
                return new ParcelImpl(parcel);
            case 6:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.a = parcel.readInt();
                parcelableVolumeInfo.c = parcel.readInt();
                parcelableVolumeInfo.d = parcel.readInt();
                parcelableVolumeInfo.e = parcel.readInt();
                parcelableVolumeInfo.b = parcel.readInt();
                return parcelableVolumeInfo;
            case 7:
                int z2 = ucf.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        ucf.y(parcel, readInt);
                    } else {
                        pendingIntent = (PendingIntent) ucf.g(parcel, readInt, PendingIntent.CREATOR);
                    }
                }
                ucf.m(parcel, z2);
                return new wg8(pendingIntent);
            case 8:
                int z3 = ucf.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        ucf.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) ucf.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                ucf.m(parcel, z3);
                return new xg8(pendingIntent2);
            case 9:
                return new fq8(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new eq8(parcel);
            case 12:
                return new vd9(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 14:
                int z4 = ucf.z(parcel);
                while (parcel.dataPosition() < z4) {
                    ucf.y(parcel, parcel.readInt());
                }
                ucf.m(parcel, z4);
                return new sj9();
            case 15:
                int z5 = ucf.z(parcel);
                while (parcel.dataPosition() < z5) {
                    ucf.y(parcel, parcel.readInt());
                }
                ucf.m(parcel, z5);
                return new tj9();
            case 16:
                int z6 = ucf.z(parcel);
                while (parcel.dataPosition() < z6) {
                    ucf.y(parcel, parcel.readInt());
                }
                ucf.m(parcel, z6);
                return new ek9();
            case 17:
                int z7 = ucf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        ucf.y(parcel, readInt3);
                    } else {
                        bundle = ucf.a(parcel, readInt3);
                    }
                }
                ucf.m(parcel, z7);
                return new tk9(bundle);
            case 18:
                gp9 gp9Var = new gp9();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i5 = fp9.b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(zr5.h);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof zr5)) {
                        yr5 yr5Var = new yr5();
                        yr5Var.a = readStrongBinder;
                        zr5Var = yr5Var;
                    } else {
                        zr5Var = (zr5) queryLocalInterface;
                    }
                }
                gp9Var.a = zr5Var;
                return gp9Var;
            case 19:
                int z8 = ucf.z(parcel);
                while (parcel.dataPosition() < z8) {
                    ucf.y(parcel, parcel.readInt());
                }
                ucf.m(parcel, z8);
                return new iwa();
            case 20:
                return new xob(parcel);
            case 21:
                int z9 = ucf.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        ucf.y(parcel, readInt4);
                    } else {
                        str3 = ucf.h(parcel, readInt4);
                    }
                }
                ucf.m(parcel, z9);
                return new bjd(str3);
            case 22:
                int z10 = ucf.z(parcel);
                String str4 = null;
                int i6 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt5 = parcel.readInt();
                    char c = (char) readInt5;
                    if (c == 1) {
                        i = ucf.u(parcel, readInt5);
                    } else if (c == 2) {
                        str4 = ucf.h(parcel, readInt5);
                    } else if (c != 3) {
                        ucf.y(parcel, readInt5);
                    } else {
                        i6 = ucf.u(parcel, readInt5);
                    }
                }
                ucf.m(parcel, z10);
                return new fjd(i, i6, str4);
            case 23:
                int z11 = ucf.z(parcel);
                String str5 = null;
                int i7 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 1) {
                        i4 = ucf.u(parcel, readInt6);
                    } else if (c2 == 2) {
                        str5 = ucf.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        ucf.y(parcel, readInt6);
                    } else {
                        i7 = ucf.u(parcel, readInt6);
                    }
                }
                ucf.m(parcel, z11);
                return new lrc(i4, i7, str5);
            case 24:
                int z12 = ucf.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        ucf.y(parcel, readInt7);
                    } else {
                        arrayList2 = ucf.l(parcel, readInt7, fjd.CREATOR);
                    }
                }
                ucf.m(parcel, z12);
                return new jjd(arrayList2);
            case 25:
                int z13 = ucf.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        ucf.y(parcel, readInt8);
                    } else {
                        str2 = ucf.h(parcel, readInt8);
                    }
                }
                ucf.m(parcel, z13);
                return new njd(str2);
            case 26:
                int z14 = ucf.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        ucf.y(parcel, readInt9);
                    } else {
                        arrayList = ucf.e(parcel, readInt9);
                    }
                }
                ucf.m(parcel, z14);
                return new sjd(arrayList);
            case 27:
                int z15 = ucf.z(parcel);
                Bundle bundle2 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c3 = (char) readInt10;
                    if (c3 == 1) {
                        i3 = ucf.u(parcel, readInt10);
                    } else if (c3 == 2) {
                        i8 = ucf.u(parcel, readInt10);
                    } else if (c3 != 3) {
                        ucf.y(parcel, readInt10);
                    } else {
                        bundle2 = ucf.a(parcel, readInt10);
                    }
                }
                ucf.m(parcel, z15);
                return new k75(i3, i8, bundle2);
            case 28:
                int z16 = ucf.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        i2 = ucf.u(parcel, readInt11);
                    } else if (c4 != 2) {
                        ucf.y(parcel, readInt11);
                    } else {
                        str = ucf.h(parcel, readInt11);
                    }
                }
                ucf.m(parcel, z16);
                return new pl2(i2, str);
            default:
                int z17 = ucf.z(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < z17) {
                    int readInt12 = parcel.readInt();
                    char c5 = (char) readInt12;
                    if (c5 == 1) {
                        z = ucf.n(parcel, readInt12);
                    } else if (c5 != 2) {
                        ucf.y(parcel, readInt12);
                    } else {
                        i9 = ucf.u(parcel, readInt12);
                    }
                }
                ucf.m(parcel, z17);
                return new po7(i9, z);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new y47[i];
            case 1:
                return new MediaSessionCompat$QueueItem[i];
            case 2:
                return new z47[i];
            case 3:
                return new MediaSessionCompat$Token[i];
            case 4:
                return new rs7[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new ParcelableVolumeInfo[i];
            case 7:
                return new wg8[i];
            case 8:
                return new xg8[i];
            case 9:
                return new fq8[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new eq8[i];
            case 12:
                return new vd9[i];
            case 13:
                return new RatingCompat[i];
            case 14:
                return new sj9[i];
            case 15:
                return new tj9[i];
            case 16:
                return new ek9[i];
            case 17:
                return new tk9[i];
            case 18:
                return new gp9[i];
            case 19:
                return new iwa[i];
            case 20:
                return new xob[i];
            case 21:
                return new bjd[i];
            case 22:
                return new fjd[i];
            case 23:
                return new lrc[i];
            case 24:
                return new jjd[i];
            case 25:
                return new njd[i];
            case 26:
                return new sjd[i];
            case 27:
                return new k75[i];
            case 28:
                return new pl2[i];
            default:
                return new po7[i];
        }
    }
}
