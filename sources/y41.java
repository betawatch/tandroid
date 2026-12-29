// default package

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y41 implements Parcelable.Creator {
    public static final y41 b = new y41(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ y41(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        zr2 zr2Var = null;
        r2 = null;
        Bundle bundle2 = null;
        Uri uri = null;
        Bundle bundle3 = null;
        ArrayList arrayList = null;
        Bundle bundle4 = null;
        Bundle bundle5 = null;
        String str = null;
        PendingIntent pendingIntent = null;
        switch (this.a) {
            case 0:
                Bundle readBundle = parcel.readBundle(y41.class.getClassLoader());
                Objects.requireNonNull(readBundle);
                return new z41(readBundle);
            case 1:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(dataPosition - 4);
                    return up.d;
                }
                int z = m0i.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        zr2Var = (zr2) m0i.g(parcel, readInt, zr2.CREATOR);
                    } else if (c != 2) {
                        m0i.y(parcel, readInt);
                    } else {
                        r1 = m0i.n(parcel, readInt);
                    }
                }
                m0i.m(parcel, z);
                return new up(zr2Var, r1);
            case 2:
                return new r9(parcel);
            case 3:
                pr prVar = new pr(parcel);
                prVar.a = parcel.readByte() != 0;
                return prVar;
            case 4:
                return new kf0(parcel);
            case 5:
                return new lf0(parcel);
            case 6:
                int z2 = m0i.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        m0i.y(parcel, readInt2);
                    } else {
                        r1 = m0i.n(parcel, readInt2);
                    }
                }
                m0i.m(parcel, z2);
                return new lk2(r1);
            case 7:
                int z3 = m0i.z(parcel);
                while (parcel.dataPosition() < z3) {
                    m0i.y(parcel, parcel.readInt());
                }
                m0i.m(parcel, z3);
                return new ok2();
            case 8:
                int z4 = m0i.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        m0i.y(parcel, readInt3);
                    } else {
                        r1 = m0i.n(parcel, readInt3);
                    }
                }
                m0i.m(parcel, z4);
                return new pk2(r1);
            case 9:
                int z5 = m0i.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        m0i.y(parcel, readInt4);
                    } else {
                        r1 = m0i.n(parcel, readInt4);
                    }
                }
                m0i.m(parcel, z5);
                return new tk2(r1);
            case 10:
                int z6 = m0i.z(parcel);
                z23 z23Var = null;
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) m0i.g(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        m0i.y(parcel, readInt5);
                    } else {
                        z23Var = (z23) m0i.g(parcel, readInt5, z23.CREATOR);
                    }
                }
                m0i.m(parcel, z6);
                return new u23(pendingIntent, z23Var);
            case 11:
                int z7 = m0i.z(parcel);
                String str2 = null;
                Bundle bundle6 = null;
                Bundle bundle7 = null;
                String str3 = null;
                String str4 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z7) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            str2 = m0i.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = m0i.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = m0i.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = m0i.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = m0i.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) m0i.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt6);
                            break;
                    }
                }
                m0i.m(parcel, z7);
                return new x23(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z8 = m0i.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        str = m0i.h(parcel, readInt7);
                    } else if (c3 != 2) {
                        m0i.y(parcel, readInt7);
                    } else {
                        bundle8 = m0i.a(parcel, readInt7);
                    }
                }
                m0i.m(parcel, z8);
                return new z23(str, bundle8);
            case 13:
                int z9 = m0i.z(parcel);
                String str5 = "";
                String str6 = str5;
                String str7 = str6;
                Bundle bundle9 = null;
                Bundle bundle10 = null;
                String str8 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            str5 = m0i.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = m0i.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = m0i.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = m0i.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = m0i.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = m0i.h(parcel, readInt8);
                            break;
                        default:
                            m0i.y(parcel, readInt8);
                            break;
                    }
                }
                m0i.m(parcel, z9);
                return new f43(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z10 = m0i.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        m0i.y(parcel, readInt9);
                    } else {
                        bundle5 = m0i.a(parcel, readInt9);
                    }
                }
                m0i.m(parcel, z10);
                return new c53(bundle5);
            case 15:
                return new xu3(parcel);
            case 16:
                return new wu3(parcel);
            case 17:
                int z11 = m0i.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        m0i.y(parcel, readInt10);
                    } else {
                        bundle4 = m0i.a(parcel, readInt10);
                    }
                }
                m0i.m(parcel, z11);
                return new bb4(bundle4);
            case 18:
                yu4 yu4Var = new yu4();
                yu4Var.a = parcel.readString();
                yu4Var.b = parcel.readInt();
                return yu4Var;
            case 19:
                ev4 ev4Var = new ev4();
                ev4Var.e = null;
                ev4Var.f = new ArrayList();
                ev4Var.h = new ArrayList();
                ev4Var.a = parcel.createStringArrayList();
                ev4Var.b = parcel.createStringArrayList();
                ev4Var.c = (kf0[]) parcel.createTypedArray(kf0.CREATOR);
                ev4Var.d = parcel.readInt();
                ev4Var.e = parcel.readString();
                ev4Var.f = parcel.createStringArrayList();
                ev4Var.h = parcel.createTypedArrayList(lf0.CREATOR);
                ev4Var.n = parcel.createTypedArrayList(yu4.CREATOR);
                return ev4Var;
            case 20:
                return new ov4(parcel);
            case 21:
                int z12 = m0i.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        arrayList = m0i.l(parcel, readInt11, f43.CREATOR);
                    } else if (c4 == 2) {
                        bundle11 = m0i.a(parcel, readInt11);
                    } else if (c4 == 3) {
                        str9 = m0i.h(parcel, readInt11);
                    } else if (c4 != 4) {
                        m0i.y(parcel, readInt11);
                    } else {
                        resultReceiver2 = (ResultReceiver) m0i.g(parcel, readInt11, ResultReceiver.CREATOR);
                    }
                }
                m0i.m(parcel, z12);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z13 = m0i.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        m0i.y(parcel, readInt12);
                    } else {
                        bundle3 = m0i.a(parcel, readInt12);
                    }
                }
                m0i.m(parcel, z13);
                return new sv5(bundle3);
            case 23:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new ny5((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                wb6 wb6Var = new wb6();
                wb6Var.a = parcel.readInt();
                wb6Var.b = parcel.readInt();
                wb6Var.c = parcel.readInt() == 1;
                return wb6Var;
            case 25:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new y41(25);
                    public final int a;
                    public final MediaDescriptionCompat b;

                    {
                        this.a = parcel.readInt();
                        this.b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.a + ", mDescription=" + this.b + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        parcel2.writeInt(this.a);
                        this.b.writeToParcel(parcel2, i);
                    }
                };
            case 26:
                MediaDescription mediaDescription = (MediaDescription) MediaDescription.CREATOR.createFromParcel(parcel);
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle p = lbf.p(mediaDescription.getExtras());
                if (p != null) {
                    try {
                        Bundle bundle12 = new Bundle(p);
                        Uri uri2 = (Uri) bundle12.getParcelable("android.support.v4.media.description.MEDIA_URI");
                        if (uri2 != null) {
                            if (!bundle12.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundle12.size() != 2) {
                                bundle12.remove("android.support.v4.media.description.MEDIA_URI");
                                bundle12.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                            }
                            bundle = bundle2;
                            uri = uri2;
                        }
                        bundle2 = bundle12;
                        bundle = bundle2;
                        uri = uri2;
                    } catch (RuntimeException e) {
                        tgg.h("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = p;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                c07 c07Var = new c07(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                c07Var.s = mediaDescription;
                return c07Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new e17(parcel);
            default:
                return new MediaMetadataCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new z41[i];
            case 1:
                return new up[i];
            case 2:
                return new r9[i];
            case 3:
                return new pr[i];
            case 4:
                return new kf0[i];
            case 5:
                return new lf0[i];
            case 6:
                return new lk2[i];
            case 7:
                return new ok2[i];
            case 8:
                return new pk2[i];
            case 9:
                return new tk2[i];
            case 10:
                return new u23[i];
            case 11:
                return new x23[i];
            case 12:
                return new z23[i];
            case 13:
                return new f43[i];
            case 14:
                return new c53[i];
            case 15:
                return new xu3[i];
            case 16:
                return new wu3[i];
            case 17:
                return new bb4[i];
            case 18:
                return new yu4[i];
            case 19:
                return new ev4[i];
            case 20:
                return new ov4[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new sv5[i];
            case 23:
                return new ny5[i];
            case 24:
                return new wb6[i];
            case 25:
                return new MediaBrowserCompat$MediaItem[i];
            case 26:
                return new c07[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new e17[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}
