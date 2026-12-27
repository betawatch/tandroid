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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z51 implements Parcelable.Creator {
    public static final z51 b = new z51(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ z51(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        mu2 mu2Var = null;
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
                Bundle readBundle = parcel.readBundle(z51.class.getClassLoader());
                Objects.requireNonNull(readBundle);
                return new a61(readBundle);
            case 1:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(dataPosition - 4);
                    return hq.d;
                }
                int z = r4h.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        mu2Var = (mu2) r4h.g(parcel, readInt, mu2.CREATOR);
                    } else if (c != 2) {
                        r4h.y(parcel, readInt);
                    } else {
                        r1 = r4h.n(parcel, readInt);
                    }
                }
                r4h.m(parcel, z);
                return new hq(mu2Var, r1);
            case 2:
                return new t9(parcel);
            case 3:
                cs csVar = new cs(parcel);
                csVar.a = parcel.readByte() != 0;
                return csVar;
            case 4:
                return new dg0(parcel);
            case 5:
                return new eg0(parcel);
            case 6:
                int z2 = r4h.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        r4h.y(parcel, readInt2);
                    } else {
                        r1 = r4h.n(parcel, readInt2);
                    }
                }
                r4h.m(parcel, z2);
                return new xm2(r1);
            case 7:
                int z3 = r4h.z(parcel);
                while (parcel.dataPosition() < z3) {
                    r4h.y(parcel, parcel.readInt());
                }
                r4h.m(parcel, z3);
                return new an2();
            case 8:
                int z4 = r4h.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        r4h.y(parcel, readInt3);
                    } else {
                        r1 = r4h.n(parcel, readInt3);
                    }
                }
                r4h.m(parcel, z4);
                return new bn2(r1);
            case 9:
                int z5 = r4h.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        r4h.y(parcel, readInt4);
                    } else {
                        r1 = r4h.n(parcel, readInt4);
                    }
                }
                r4h.m(parcel, z5);
                return new hn2(r1);
            case 10:
                int z6 = r4h.z(parcel);
                t53 t53Var = null;
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) r4h.g(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        r4h.y(parcel, readInt5);
                    } else {
                        t53Var = (t53) r4h.g(parcel, readInt5, t53.CREATOR);
                    }
                }
                r4h.m(parcel, z6);
                return new n53(pendingIntent, t53Var);
            case 11:
                int z7 = r4h.z(parcel);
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
                            str2 = r4h.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = r4h.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = r4h.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = r4h.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = r4h.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) r4h.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt6);
                            break;
                    }
                }
                r4h.m(parcel, z7);
                return new r53(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z8 = r4h.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        str = r4h.h(parcel, readInt7);
                    } else if (c3 != 2) {
                        r4h.y(parcel, readInt7);
                    } else {
                        bundle8 = r4h.a(parcel, readInt7);
                    }
                }
                r4h.m(parcel, z8);
                return new t53(str, bundle8);
            case 13:
                int z9 = r4h.z(parcel);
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
                            str5 = r4h.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = r4h.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = r4h.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = r4h.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = r4h.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = r4h.h(parcel, readInt8);
                            break;
                        default:
                            r4h.y(parcel, readInt8);
                            break;
                    }
                }
                r4h.m(parcel, z9);
                return new a73(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z10 = r4h.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        r4h.y(parcel, readInt9);
                    } else {
                        bundle5 = r4h.a(parcel, readInt9);
                    }
                }
                r4h.m(parcel, z10);
                return new w73(bundle5);
            case 15:
                return new wx3(parcel);
            case 16:
                return new vx3(parcel);
            case 17:
                int z11 = r4h.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        r4h.y(parcel, readInt10);
                    } else {
                        bundle4 = r4h.a(parcel, readInt10);
                    }
                }
                r4h.m(parcel, z11);
                return new oe4(bundle4);
            case 18:
                wy4 wy4Var = new wy4();
                wy4Var.a = parcel.readString();
                wy4Var.b = parcel.readInt();
                return wy4Var;
            case 19:
                cz4 cz4Var = new cz4();
                cz4Var.e = null;
                cz4Var.f = new ArrayList();
                cz4Var.h = new ArrayList();
                cz4Var.a = parcel.createStringArrayList();
                cz4Var.b = parcel.createStringArrayList();
                cz4Var.c = (dg0[]) parcel.createTypedArray(dg0.CREATOR);
                cz4Var.d = parcel.readInt();
                cz4Var.e = parcel.readString();
                cz4Var.f = parcel.createStringArrayList();
                cz4Var.h = parcel.createTypedArrayList(eg0.CREATOR);
                cz4Var.n = parcel.createTypedArrayList(wy4.CREATOR);
                return cz4Var;
            case 20:
                return new mz4(parcel);
            case 21:
                int z12 = r4h.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        arrayList = r4h.l(parcel, readInt11, a73.CREATOR);
                    } else if (c4 == 2) {
                        bundle11 = r4h.a(parcel, readInt11);
                    } else if (c4 == 3) {
                        str9 = r4h.h(parcel, readInt11);
                    } else if (c4 != 4) {
                        r4h.y(parcel, readInt11);
                    } else {
                        resultReceiver2 = (ResultReceiver) r4h.g(parcel, readInt11, ResultReceiver.CREATOR);
                    }
                }
                r4h.m(parcel, z12);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z13 = r4h.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        r4h.y(parcel, readInt12);
                    } else {
                        bundle3 = r4h.a(parcel, readInt12);
                    }
                }
                r4h.m(parcel, z13);
                return new e16(bundle3);
            case 23:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new y36((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                uh6 uh6Var = new uh6();
                uh6Var.a = parcel.readInt();
                uh6Var.b = parcel.readInt();
                uh6Var.c = parcel.readInt() == 1;
                return uh6Var;
            case 25:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new z51(25);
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
                Bundle p = ufe.p(mediaDescription.getExtras());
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
                        flf.h("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = p;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                f57 f57Var = new f57(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                f57Var.s = mediaDescription;
                return f57Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new g67(parcel);
            default:
                return new MediaMetadataCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new a61[i];
            case 1:
                return new hq[i];
            case 2:
                return new t9[i];
            case 3:
                return new cs[i];
            case 4:
                return new dg0[i];
            case 5:
                return new eg0[i];
            case 6:
                return new xm2[i];
            case 7:
                return new an2[i];
            case 8:
                return new bn2[i];
            case 9:
                return new hn2[i];
            case 10:
                return new n53[i];
            case 11:
                return new r53[i];
            case 12:
                return new t53[i];
            case 13:
                return new a73[i];
            case 14:
                return new w73[i];
            case 15:
                return new wx3[i];
            case 16:
                return new vx3[i];
            case 17:
                return new oe4[i];
            case 18:
                return new wy4[i];
            case 19:
                return new cz4[i];
            case 20:
                return new mz4[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new e16[i];
            case 23:
                return new y36[i];
            case 24:
                return new uh6[i];
            case 25:
                return new MediaBrowserCompat$MediaItem[i];
            case 26:
                return new f57[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new g67[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}
