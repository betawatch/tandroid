// default package

import android.app.PendingIntent;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vsi implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ vsi(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long j = 0;
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        String str = null;
        PendingIntent pendingIntent = null;
        ArrayList arrayList = null;
        String str2 = null;
        String str3 = null;
        switch (this.a) {
            case 0:
                int z3 = z8i.z(parcel);
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                while (parcel.dataPosition() < z3) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        z4 = z8i.n(parcel, readInt);
                    } else if (c == 2) {
                        z5 = z8i.n(parcel, readInt);
                    } else if (c == 3) {
                        z6 = z8i.n(parcel, readInt);
                    } else if (c == 4) {
                        z7 = z8i.n(parcel, readInt);
                    } else if (c != 5) {
                        z8i.y(parcel, readInt);
                    } else {
                        z8 = z8i.n(parcel, readInt);
                    }
                }
                z8i.m(parcel, z3);
                return new tsi(z4, z5, z6, z7, z8);
            case 1:
                int z9 = z8i.z(parcel);
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        i = z8i.u(parcel, readInt2);
                    } else if (c2 == 3) {
                        i4 = z8i.u(parcel, readInt2);
                    } else if (c2 == 4) {
                        i5 = z8i.u(parcel, readInt2);
                    } else if (c2 == 5) {
                        j = z8i.w(parcel, readInt2);
                    } else if (c2 != 6) {
                        z8i.y(parcel, readInt2);
                    } else {
                        i6 = z8i.u(parcel, readInt2);
                    }
                }
                z8i.m(parcel, z9);
                tpi tpiVar = new tpi();
                tpiVar.a = i;
                tpiVar.b = i4;
                tpiVar.c = i5;
                tpiVar.d = j;
                tpiVar.e = i6;
                return tpiVar;
            case 2:
                int z10 = z8i.z(parcel);
                long j2 = Long.MAX_VALUE;
                int i7 = 0;
                boolean z11 = false;
                String str4 = null;
                h0h h0hVar = null;
                while (parcel.dataPosition() < z10) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 1) {
                        j2 = z8i.w(parcel, readInt3);
                    } else if (c3 == 2) {
                        i7 = z8i.u(parcel, readInt3);
                    } else if (c3 == 3) {
                        z11 = z8i.n(parcel, readInt3);
                    } else if (c3 == 4) {
                        str4 = z8i.h(parcel, readInt3);
                    } else if (c3 != 5) {
                        z8i.y(parcel, readInt3);
                    } else {
                        h0hVar = (h0h) z8i.g(parcel, readInt3, h0h.CREATOR);
                    }
                }
                z8i.m(parcel, z10);
                return new a16(j2, i7, z11, str4, h0hVar);
            case 3:
                int z12 = z8i.z(parcel);
                String str5 = null;
                CommonWalletObject commonWalletObject = null;
                while (parcel.dataPosition() < z12) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 1) {
                        i3 = z8i.u(parcel, readInt4);
                    } else if (c4 == 2) {
                        str = z8i.h(parcel, readInt4);
                    } else if (c4 == 3) {
                        str5 = z8i.h(parcel, readInt4);
                    } else if (c4 != 4) {
                        z8i.y(parcel, readInt4);
                    } else {
                        commonWalletObject = (CommonWalletObject) z8i.g(parcel, readInt4, CommonWalletObject.CREATOR);
                    }
                }
                z8i.m(parcel, z12);
                return new eu7(i3, str, str5, commonWalletObject);
            case 4:
                int z13 = z8i.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        z8i.y(parcel, readInt5);
                    } else {
                        z8i.n(parcel, readInt5);
                    }
                }
                z8i.m(parcel, z13);
                return new fsi();
            case 5:
                int z14 = z8i.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        z8i.y(parcel, readInt6);
                    } else {
                        z2 = z8i.n(parcel, readInt6);
                    }
                }
                z8i.m(parcel, z14);
                return new gsi(z2);
            case 6:
                int z15 = z8i.z(parcel);
                int i8 = 1000;
                long j3 = 0;
                int i9 = 1;
                int i10 = 1;
                kjg[] kjgVarArr = null;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 1:
                            i9 = z8i.u(parcel, readInt7);
                            break;
                        case 2:
                            i10 = z8i.u(parcel, readInt7);
                            break;
                        case 3:
                            j3 = z8i.w(parcel, readInt7);
                            break;
                        case 4:
                            i8 = z8i.u(parcel, readInt7);
                            break;
                        case 5:
                            kjgVarArr = (kjg[]) z8i.k(parcel, readInt7, kjg.CREATOR);
                            break;
                        case 6:
                            z8i.n(parcel, readInt7);
                            break;
                        default:
                            z8i.y(parcel, readInt7);
                            break;
                    }
                }
                z8i.m(parcel, z15);
                return new LocationAvailability(i8, i9, i10, j3, kjgVarArr);
            case 7:
                try {
                    return f44.a(parcel.readInt());
                } catch (e44 e) {
                    throw new IllegalArgumentException(e);
                }
            case 8:
                int z16 = z8i.z(parcel);
                long j4 = Long.MAX_VALUE;
                long j5 = Long.MAX_VALUE;
                WorkSource workSource = new WorkSource();
                long j6 = 0;
                int i11 = 102;
                long j7 = 3600000;
                int i12 = Integer.MAX_VALUE;
                boolean z17 = false;
                int i13 = 0;
                int i14 = 0;
                boolean z18 = false;
                String str6 = null;
                h0h h0hVar2 = null;
                long j8 = 600000;
                float f = 0.0f;
                long j9 = -1;
                while (parcel.dataPosition() < z16) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            i11 = z8i.u(parcel, readInt8);
                            break;
                        case 2:
                            j7 = z8i.w(parcel, readInt8);
                            break;
                        case 3:
                            j8 = z8i.w(parcel, readInt8);
                            break;
                        case 4:
                        default:
                            z8i.y(parcel, readInt8);
                            break;
                        case 5:
                            j4 = z8i.w(parcel, readInt8);
                            break;
                        case 6:
                            i12 = z8i.u(parcel, readInt8);
                            break;
                        case 7:
                            f = z8i.r(parcel, readInt8);
                            break;
                        case '\b':
                            j6 = z8i.w(parcel, readInt8);
                            break;
                        case '\t':
                            z17 = z8i.n(parcel, readInt8);
                            break;
                        case '\n':
                            j5 = z8i.w(parcel, readInt8);
                            break;
                        case 11:
                            j9 = z8i.w(parcel, readInt8);
                            break;
                        case '\f':
                            i13 = z8i.u(parcel, readInt8);
                            break;
                        case '\r':
                            i14 = z8i.u(parcel, readInt8);
                            break;
                        case 14:
                            str6 = z8i.h(parcel, readInt8);
                            break;
                        case 15:
                            z18 = z8i.n(parcel, readInt8);
                            break;
                        case 16:
                            workSource = (WorkSource) z8i.g(parcel, readInt8, WorkSource.CREATOR);
                            break;
                        case 17:
                            h0hVar2 = (h0h) z8i.g(parcel, readInt8, h0h.CREATOR);
                            break;
                    }
                }
                z8i.m(parcel, z16);
                return new LocationRequest(i11, j7, j8, j6, j4, j5, i12, f, z17, j9, i13, i14, str6, z18, workSource, h0hVar2);
            case 9:
                int z19 = z8i.z(parcel);
                String str7 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str3 = z8i.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        i2 = z8i.u(parcel, readInt9);
                    } else if (c5 != 4) {
                        z8i.y(parcel, readInt9);
                    } else {
                        str7 = z8i.h(parcel, readInt9);
                    }
                }
                z8i.m(parcel, z19);
                return new up7(str3, i2, str7);
            case 10:
                int z20 = z8i.z(parcel);
                int i15 = 0;
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            str8 = z8i.h(parcel, readInt10);
                            break;
                        case 2:
                            str9 = z8i.h(parcel, readInt10);
                            break;
                        case 3:
                            str10 = z8i.h(parcel, readInt10);
                            break;
                        case 4:
                            str11 = z8i.h(parcel, readInt10);
                            break;
                        case 5:
                            str12 = z8i.h(parcel, readInt10);
                            break;
                        case 6:
                            i15 = z8i.u(parcel, readInt10);
                            break;
                        case 7:
                            str13 = z8i.h(parcel, readInt10);
                            break;
                        default:
                            z8i.y(parcel, readInt10);
                            break;
                    }
                }
                z8i.m(parcel, z20);
                return new r99(str8, str9, str10, str11, str12, i15, str13);
            case 11:
                int z21 = z8i.z(parcel);
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        z8i.y(parcel, readInt11);
                    } else {
                        str2 = z8i.h(parcel, readInt11);
                    }
                }
                z8i.m(parcel, z21);
                return new nb4(str2);
            case 12:
                int z22 = z8i.z(parcel);
                List list = LocationResult.b;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        z8i.y(parcel, readInt12);
                    } else {
                        list = z8i.l(parcel, readInt12, Location.CREATOR);
                    }
                }
                z8i.m(parcel, z22);
                return new LocationResult(list);
            case 13:
                int z23 = z8i.z(parcel);
                int i16 = 0;
                boolean z24 = false;
                boolean z25 = false;
                String str14 = null;
                String str15 = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    switch ((char) readInt13) {
                        case 1:
                            i16 = z8i.u(parcel, readInt13);
                            break;
                        case 2:
                            z24 = z8i.n(parcel, readInt13);
                            break;
                        case 3:
                            str14 = z8i.h(parcel, readInt13);
                            break;
                        case 4:
                            str15 = z8i.h(parcel, readInt13);
                            break;
                        case 5:
                            bArr = z8i.b(parcel, readInt13);
                            break;
                        case 6:
                            z25 = z8i.n(parcel, readInt13);
                            break;
                        default:
                            z8i.y(parcel, readInt13);
                            break;
                    }
                }
                z8i.m(parcel, z23);
                return new xog(i16, z24, str14, str15, bArr, z25);
            case 14:
                int z26 = z8i.z(parcel);
                int i17 = -1;
                long j10 = 0;
                int i18 = 0;
                boolean z27 = false;
                int i19 = 0;
                xuh xuhVar = null;
                String str16 = null;
                ajh ajhVar = null;
                String str17 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt14 = parcel.readInt();
                    switch ((char) readInt14) {
                        case 1:
                            xuhVar = (xuh) z8i.g(parcel, readInt14, xuh.CREATOR);
                            break;
                        case 2:
                            j10 = z8i.w(parcel, readInt14);
                            break;
                        case 3:
                            i18 = z8i.u(parcel, readInt14);
                            break;
                        case 4:
                            str16 = z8i.h(parcel, readInt14);
                            break;
                        case 5:
                            ajhVar = (ajh) z8i.g(parcel, readInt14, ajh.CREATOR);
                            break;
                        case 6:
                            z27 = z8i.n(parcel, readInt14);
                            break;
                        case 7:
                            i17 = z8i.u(parcel, readInt14);
                            break;
                        case '\b':
                            i19 = z8i.u(parcel, readInt14);
                            break;
                        case '\t':
                            str17 = z8i.h(parcel, readInt14);
                            break;
                        default:
                            z8i.y(parcel, readInt14);
                            break;
                    }
                }
                z8i.m(parcel, z26);
                return new lui(xuhVar, j10, i18, str16, ajhVar, z27, i17, i19, str17);
            case 15:
                int z28 = z8i.z(parcel);
                boolean z29 = false;
                while (parcel.dataPosition() < z28) {
                    int readInt15 = parcel.readInt();
                    char c6 = (char) readInt15;
                    if (c6 == 1) {
                        arrayList = z8i.l(parcel, readInt15, LocationRequest.CREATOR);
                    } else if (c6 == 2) {
                        z = z8i.n(parcel, readInt15);
                    } else if (c6 != 3) {
                        z8i.y(parcel, readInt15);
                    } else {
                        z29 = z8i.n(parcel, readInt15);
                    }
                }
                z8i.m(parcel, z28);
                return new if6(arrayList, z, z29);
            default:
                int z30 = z8i.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        z8i.y(parcel, readInt16);
                    } else {
                        pendingIntent = (PendingIntent) z8i.g(parcel, readInt16, PendingIntent.CREATOR);
                    }
                }
                z8i.m(parcel, z30);
                z48 z48Var = new z48();
                z48Var.a = pendingIntent;
                return z48Var;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new tsi[i];
            case 1:
                return new tpi[i];
            case 2:
                return new a16[i];
            case 3:
                return new eu7[i];
            case 4:
                return new fsi[i];
            case 5:
                return new gsi[i];
            case 6:
                return new LocationAvailability[i];
            case 7:
                return new f44[i];
            case 8:
                return new LocationRequest[i];
            case 9:
                return new up7[i];
            case 10:
                return new r99[i];
            case 11:
                return new nb4[i];
            case 12:
                return new LocationResult[i];
            case 13:
                return new xog[i];
            case 14:
                return new lui[i];
            case 15:
                return new if6[i];
            default:
                return new z48[i];
        }
    }
}
