// default package

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identity.intents.model.UserAddress;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.wearable.ConnectionConfiguration;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yzf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ yzf(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v67, types: [java.util.ArrayList] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int readInt;
        Uri uri = null;
        LatLng latLng = null;
        String str = null;
        fjg fjgVar = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        rzf rzfVar = null;
        ArrayList arrayList = null;
        ConnectionConfiguration[] connectionConfigurationArr = null;
        ConnectionConfiguration connectionConfiguration = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        mh0 mh0Var = null;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        String str6 = null;
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        r5 = null;
        JSONObject jSONObject = null;
        cjf cjfVar = null;
        ArrayList arrayList2 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        boolean z = false;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        switch (this.a) {
            case 0:
                int z2 = r4h.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        uri = (Uri) r4h.g(parcel, readInt2, Uri.CREATOR);
                    } else if (c == 4) {
                        bundle = r4h.a(parcel, readInt2);
                    } else if (c != 5) {
                        r4h.y(parcel, readInt2);
                    } else {
                        bArr = r4h.b(parcel, readInt2);
                    }
                }
                r4h.m(parcel, z2);
                return new rzf(uri, bundle, bArr);
            case 1:
                int z3 = r4h.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        i = r4h.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        r4h.y(parcel, readInt3);
                    } else {
                        i20 = r4h.u(parcel, readInt3);
                    }
                }
                r4h.m(parcel, z3);
                return new k0g(i, i20);
            case 2:
                int z4 = r4h.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i19 = r4h.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        r4h.y(parcel, readInt4);
                    } else {
                        arrayList2 = r4h.l(parcel, readInt4, cjf.CREATOR);
                    }
                }
                r4h.m(parcel, z4);
                return new v0g(i19, arrayList2);
            case 3:
                int z5 = r4h.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = r4h.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        r4h.y(parcel, readInt5);
                    } else {
                        cjfVar = (cjf) r4h.g(parcel, readInt5, cjf.CREATOR);
                    }
                }
                r4h.m(parcel, z5);
                return new g1g(i18, cjfVar);
            case 4:
                int z6 = r4h.z(parcel);
                c67 c67Var = null;
                String str7 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        c67Var = (c67) r4h.g(parcel, readInt6, c67.CREATOR);
                    } else if (c5 != 3) {
                        r4h.y(parcel, readInt6);
                    } else {
                        str7 = r4h.h(parcel, readInt6);
                    }
                }
                r4h.m(parcel, z6);
                Pattern pattern = og1.a;
                if (str7 != null) {
                    try {
                        jSONObject = new JSONObject(str7);
                    } catch (JSONException unused) {
                    }
                }
                return new wra(c67Var, jSONObject);
            case 5:
                int z7 = r4h.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        i17 = r4h.u(parcel, readInt7);
                    } else if (c6 != 3) {
                        r4h.y(parcel, readInt7);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) r4h.g(parcel, readInt7, ParcelFileDescriptor.CREATOR);
                    }
                }
                r4h.m(parcel, z7);
                return new s1g(i17, parcelFileDescriptor3);
            case 6:
                int z8 = r4h.z(parcel);
                float f = 0.0f;
                String str8 = null;
                String str9 = null;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 2:
                            f = r4h.r(parcel, readInt8);
                            break;
                        case 3:
                            i21 = r4h.u(parcel, readInt8);
                            break;
                        case 4:
                            i22 = r4h.u(parcel, readInt8);
                            break;
                        case 5:
                            i23 = r4h.u(parcel, readInt8);
                            break;
                        case 6:
                            i24 = r4h.u(parcel, readInt8);
                            break;
                        case 7:
                            i25 = r4h.u(parcel, readInt8);
                            break;
                        case '\b':
                            i26 = r4h.u(parcel, readInt8);
                            break;
                        case '\t':
                            i27 = r4h.u(parcel, readInt8);
                            break;
                        case '\n':
                            str8 = r4h.h(parcel, readInt8);
                            break;
                        case 11:
                            i28 = r4h.u(parcel, readInt8);
                            break;
                        case '\f':
                            i29 = r4h.u(parcel, readInt8);
                            break;
                        case '\r':
                            str9 = r4h.h(parcel, readInt8);
                            break;
                        default:
                            r4h.y(parcel, readInt8);
                            break;
                    }
                }
                r4h.m(parcel, z8);
                return new zod(f, i21, i22, i23, i24, i25, i26, i27, str8, i28, i29, str9);
            case 7:
                int z9 = r4h.z(parcel);
                String str10 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 2) {
                        str6 = r4h.h(parcel, readInt9);
                    } else if (c7 != 3) {
                        r4h.y(parcel, readInt9);
                    } else {
                        str10 = r4h.h(parcel, readInt9);
                    }
                }
                r4h.m(parcel, z9);
                return new sge(str6, str10);
            case 8:
                int z10 = r4h.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        i16 = r4h.u(parcel, readInt10);
                    } else if (c8 != 3) {
                        r4h.y(parcel, readInt10);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) r4h.g(parcel, readInt10, ParcelFileDescriptor.CREATOR);
                    }
                }
                r4h.m(parcel, z10);
                return new e2g(i16, parcelFileDescriptor2);
            case 9:
                int z11 = r4h.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = r4h.u(parcel, readInt11);
                    } else if (c9 == 3) {
                        i30 = r4h.u(parcel, readInt11);
                    } else if (c9 != 4) {
                        r4h.y(parcel, readInt11);
                    } else {
                        i31 = r4h.u(parcel, readInt11);
                    }
                }
                r4h.m(parcel, z11);
                return new fje(i15, i30, i31);
            case 10:
                int z12 = r4h.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = r4h.u(parcel, readInt12);
                    } else if (c10 != 3) {
                        r4h.y(parcel, readInt12);
                    } else {
                        z13 = r4h.n(parcel, readInt12);
                    }
                }
                r4h.m(parcel, z12);
                return new r2g(i14, z13);
            case 11:
                int z14 = r4h.z(parcel);
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = r4h.u(parcel, readInt13);
                    } else if (c11 == 3) {
                        z15 = r4h.n(parcel, readInt13);
                    } else if (c11 != 4) {
                        r4h.y(parcel, readInt13);
                    } else {
                        z16 = r4h.n(parcel, readInt13);
                    }
                }
                r4h.m(parcel, z14);
                return new c3g(i13, z15, z16);
            case 12:
                int z17 = r4h.z(parcel);
                boolean z18 = false;
                while (parcel.dataPosition() < z17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = r4h.u(parcel, readInt14);
                    } else if (c12 != 3) {
                        r4h.y(parcel, readInt14);
                    } else {
                        z18 = r4h.n(parcel, readInt14);
                    }
                }
                r4h.m(parcel, z17);
                return new a4g(i12, z18);
            case 13:
                int z19 = r4h.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        r4h.y(parcel, readInt15);
                    } else {
                        z = r4h.n(parcel, readInt15);
                    }
                }
                r4h.m(parcel, z19);
                return new r70(z);
            case 14:
                int z20 = r4h.z(parcel);
                m1g m1gVar = u1g.b;
                a2g a2gVar = a2g.e;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                kxf kxfVar = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z20) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = r4h.u(parcel, readInt16);
                            break;
                        case 2:
                            i33 = r4h.u(parcel, readInt16);
                            break;
                        case 3:
                            str11 = r4h.h(parcel, readInt16);
                            break;
                        case 4:
                            str12 = r4h.h(parcel, readInt16);
                            break;
                        case 5:
                            i34 = r4h.u(parcel, readInt16);
                            break;
                        case 6:
                            str13 = r4h.h(parcel, readInt16);
                            break;
                        case 7:
                            kxfVar = (kxf) r4h.g(parcel, readInt16, kxf.CREATOR);
                            break;
                        case '\b':
                            a2gVar = r4h.l(parcel, readInt16, hg4.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt16);
                            break;
                    }
                }
                r4h.m(parcel, z20);
                return new kxf(i32, i33, str11, str12, str13, i34, a2gVar, kxfVar);
            case 15:
                int z21 = r4h.z(parcel);
                long j = 0;
                oq5[] oq5VarArr = null;
                int i35 = 0;
                boolean z22 = false;
                while (true) {
                    long j2 = j;
                    while (parcel.dataPosition() < z21) {
                        readInt = parcel.readInt();
                        char c13 = (char) readInt;
                        if (c13 != 2) {
                            if (c13 == 3) {
                                oq5VarArr = (oq5[]) r4h.k(parcel, readInt, oq5.CREATOR);
                            } else if (c13 == 4) {
                                i35 = r4h.u(parcel, readInt);
                            } else if (c13 != 5) {
                                r4h.y(parcel, readInt);
                            } else {
                                z22 = r4h.n(parcel, readInt);
                            }
                        }
                    }
                    r4h.m(parcel, z21);
                    return new oxf(j2, oq5VarArr, i35, z22);
                    j = r4h.w(parcel, readInt);
                    break;
                }
                break;
            case 16:
                int z23 = r4h.z(parcel);
                String str14 = null;
                String str15 = null;
                nh0[] nh0VarArr = null;
                kh0[] kh0VarArr = null;
                String[] strArr = null;
                fh0[] fh0VarArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mh0Var = (mh0) r4h.g(parcel, readInt17, mh0.CREATOR);
                            break;
                        case 3:
                            str14 = r4h.h(parcel, readInt17);
                            break;
                        case 4:
                            str15 = r4h.h(parcel, readInt17);
                            break;
                        case 5:
                            nh0VarArr = (nh0[]) r4h.k(parcel, readInt17, nh0.CREATOR);
                            break;
                        case 6:
                            kh0VarArr = (kh0[]) r4h.k(parcel, readInt17, kh0.CREATOR);
                            break;
                        case 7:
                            strArr = r4h.i(parcel, readInt17);
                            break;
                        case '\b':
                            fh0VarArr = (fh0[]) r4h.k(parcel, readInt17, fh0.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt17);
                            break;
                    }
                }
                r4h.m(parcel, z23);
                ih0 ih0Var = new ih0();
                ih0Var.a = mh0Var;
                ih0Var.b = str14;
                ih0Var.c = str15;
                ih0Var.d = nh0VarArr;
                ih0Var.e = kh0VarArr;
                ih0Var.f = strArr;
                ih0Var.h = fh0VarArr;
                return ih0Var;
            case 17:
                int z24 = r4h.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z25 = false;
                boolean z26 = false;
                while (parcel.dataPosition() < z24) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            i11 = r4h.u(parcel, readInt18);
                            break;
                        case 3:
                            i36 = r4h.u(parcel, readInt18);
                            break;
                        case 4:
                            i37 = r4h.u(parcel, readInt18);
                            break;
                        case 5:
                            z25 = r4h.n(parcel, readInt18);
                            break;
                        case 6:
                            z26 = r4h.n(parcel, readInt18);
                            break;
                        case 7:
                            f2 = r4h.r(parcel, readInt18);
                            break;
                        default:
                            r4h.y(parcel, readInt18);
                            break;
                    }
                }
                r4h.m(parcel, z24);
                a9g a9gVar = new a9g();
                a9gVar.a = i11;
                a9gVar.b = i36;
                a9gVar.c = i37;
                a9gVar.d = z25;
                a9gVar.e = z26;
                a9gVar.f = f2;
                return a9gVar;
            case 18:
                int z27 = r4h.z(parcel);
                String str16 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str17 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        str5 = r4h.h(parcel, readInt19);
                    } else if (c14 == 2) {
                        str17 = r4h.h(parcel, readInt19);
                    } else if (c14 == 3) {
                        str16 = r4h.h(parcel, readInt19);
                    } else if (c14 == 4) {
                        i38 = r4h.u(parcel, readInt19);
                    } else if (c14 != 5) {
                        r4h.y(parcel, readInt19);
                    } else {
                        userAddress = (UserAddress) r4h.g(parcel, readInt19, UserAddress.CREATOR);
                    }
                }
                r4h.m(parcel, z27);
                zf1 zf1Var = new zf1();
                zf1Var.a = str5;
                zf1Var.b = str17;
                zf1Var.c = str16;
                zf1Var.d = i38;
                zf1Var.e = userAddress;
                return zf1Var;
            case 19:
                int z28 = r4h.z(parcel);
                PendingIntent pendingIntent = null;
                int i39 = 0;
                mx2 mx2Var = null;
                while (parcel.dataPosition() < z28) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i39 = r4h.u(parcel, readInt20);
                    } else if (c15 == 2) {
                        str4 = r4h.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) r4h.g(parcel, readInt20, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        r4h.y(parcel, readInt20);
                    } else {
                        mx2Var = (mx2) r4h.g(parcel, readInt20, mx2.CREATOR);
                    }
                }
                r4h.m(parcel, z28);
                return new Status(i39, str4, pendingIntent, mx2Var);
            case 20:
                int z29 = r4h.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c16 = (char) readInt21;
                    if (c16 == 2) {
                        i10 = r4h.u(parcel, readInt21);
                    } else if (c16 != 3) {
                        r4h.y(parcel, readInt21);
                    } else {
                        str3 = r4h.h(parcel, readInt21);
                    }
                }
                r4h.m(parcel, z29);
                return new g4g(i10, str3);
            case 21:
                int z30 = r4h.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c17 = (char) readInt22;
                    if (c17 == 2) {
                        i9 = r4h.u(parcel, readInt22);
                    } else if (c17 != 3) {
                        r4h.y(parcel, readInt22);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) r4h.g(parcel, readInt22, ConnectionConfiguration.CREATOR);
                    }
                }
                r4h.m(parcel, z30);
                return new t4g(i9, connectionConfiguration);
            case 22:
                int z31 = r4h.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c18 = (char) readInt23;
                    if (c18 == 2) {
                        i8 = r4h.u(parcel, readInt23);
                    } else if (c18 != 3) {
                        r4h.y(parcel, readInt23);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) r4h.k(parcel, readInt23, ConnectionConfiguration.CREATOR);
                    }
                }
                r4h.m(parcel, z31);
                return new c5g(i8, connectionConfigurationArr);
            case 23:
                int z32 = r4h.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 2) {
                        i7 = r4h.u(parcel, readInt24);
                    } else if (c19 != 3) {
                        r4h.y(parcel, readInt24);
                    } else {
                        arrayList = r4h.l(parcel, readInt24, fjg.CREATOR);
                    }
                }
                r4h.m(parcel, z32);
                return new n5g(i7, arrayList);
            case 24:
                int z33 = r4h.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c20 = (char) readInt25;
                    if (c20 == 2) {
                        i6 = r4h.u(parcel, readInt25);
                    } else if (c20 != 3) {
                        r4h.y(parcel, readInt25);
                    } else {
                        rzfVar = (rzf) r4h.g(parcel, readInt25, rzf.CREATOR);
                    }
                }
                r4h.m(parcel, z33);
                return new w5g(i6, rzfVar);
            case 25:
                int z34 = r4h.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c21 = (char) readInt26;
                    if (c21 == 2) {
                        i5 = r4h.u(parcel, readInt26);
                    } else if (c21 != 3) {
                        r4h.y(parcel, readInt26);
                    } else {
                        str2 = r4h.h(parcel, readInt26);
                    }
                }
                r4h.m(parcel, z34);
                return new f6g(i5, str2);
            case 26:
                int z35 = r4h.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 2) {
                        i4 = r4h.u(parcel, readInt27);
                    } else if (c22 != 3) {
                        r4h.y(parcel, readInt27);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) r4h.g(parcel, readInt27, ParcelFileDescriptor.CREATOR);
                    }
                }
                r4h.m(parcel, z35);
                return new p6g(i4, parcelFileDescriptor);
            case 27:
                int z36 = r4h.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c23 = (char) readInt28;
                    if (c23 == 2) {
                        i3 = r4h.u(parcel, readInt28);
                    } else if (c23 != 3) {
                        r4h.y(parcel, readInt28);
                    } else {
                        fjgVar = (fjg) r4h.g(parcel, readInt28, fjg.CREATOR);
                    }
                }
                r4h.m(parcel, z36);
                return new y6g(i3, fjgVar);
            case 28:
                int z37 = r4h.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c24 = (char) readInt29;
                    if (c24 == 2) {
                        i2 = r4h.u(parcel, readInt29);
                    } else if (c24 != 3) {
                        r4h.y(parcel, readInt29);
                    } else {
                        str = r4h.h(parcel, readInt29);
                    }
                }
                r4h.m(parcel, z37);
                return new i7g(i2, str);
            default:
                int z38 = r4h.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c25 = (char) readInt30;
                    if (c25 == 2) {
                        latLng = (LatLng) r4h.g(parcel, readInt30, LatLng.CREATOR);
                    } else if (c25 != 3) {
                        r4h.y(parcel, readInt30);
                    } else {
                        latLng2 = (LatLng) r4h.g(parcel, readInt30, LatLng.CREATOR);
                    }
                }
                r4h.m(parcel, z38);
                return new LatLngBounds(latLng, latLng2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new rzf[i];
            case 1:
                return new k0g[i];
            case 2:
                return new v0g[i];
            case 3:
                return new g1g[i];
            case 4:
                return new wra[i];
            case 5:
                return new s1g[i];
            case 6:
                return new zod[i];
            case 7:
                return new sge[i];
            case 8:
                return new e2g[i];
            case 9:
                return new fje[i];
            case 10:
                return new r2g[i];
            case 11:
                return new c3g[i];
            case 12:
                return new a4g[i];
            case 13:
                return new r70[i];
            case 14:
                return new kxf[i];
            case 15:
                return new oxf[i];
            case 16:
                return new ih0[i];
            case 17:
                return new a9g[i];
            case 18:
                return new zf1[i];
            case 19:
                return new Status[i];
            case 20:
                return new g4g[i];
            case 21:
                return new t4g[i];
            case 22:
                return new c5g[i];
            case 23:
                return new n5g[i];
            case 24:
                return new w5g[i];
            case 25:
                return new f6g[i];
            case 26:
                return new p6g[i];
            case 27:
                return new y6g[i];
            case 28:
                return new i7g[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
