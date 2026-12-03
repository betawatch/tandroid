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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class z0e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ z0e(byte b) {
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
        hke hkeVar = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        s0e s0eVar = null;
        ArrayList arrayList = null;
        ConnectionConfiguration[] connectionConfigurationArr = null;
        ConnectionConfiguration connectionConfiguration = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        sf0 sf0Var = null;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        String str6 = null;
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        r5 = null;
        JSONObject jSONObject = null;
        zjd zjdVar = null;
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
                int z2 = u4f.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        uri = (Uri) u4f.g(parcel, readInt2, Uri.CREATOR);
                    } else if (c == 4) {
                        bundle = u4f.a(parcel, readInt2);
                    } else if (c != 5) {
                        u4f.y(parcel, readInt2);
                    } else {
                        bArr = u4f.b(parcel, readInt2);
                    }
                }
                u4f.m(parcel, z2);
                return new s0e(uri, bundle, bArr);
            case 1:
                int z3 = u4f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        i = u4f.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        u4f.y(parcel, readInt3);
                    } else {
                        i20 = u4f.u(parcel, readInt3);
                    }
                }
                u4f.m(parcel, z3);
                return new l1e(i, i20);
            case 2:
                int z4 = u4f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i19 = u4f.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        u4f.y(parcel, readInt4);
                    } else {
                        arrayList2 = u4f.l(parcel, readInt4, zjd.CREATOR);
                    }
                }
                u4f.m(parcel, z4);
                return new w1e(i19, arrayList2);
            case 3:
                int z5 = u4f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = u4f.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        u4f.y(parcel, readInt5);
                    } else {
                        zjdVar = (zjd) u4f.g(parcel, readInt5, zjd.CREATOR);
                    }
                }
                u4f.m(parcel, z5);
                return new h2e(i18, zjdVar);
            case 4:
                int z6 = u4f.z(parcel);
                ix6 ix6Var = null;
                String str7 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        ix6Var = (ix6) u4f.g(parcel, readInt6, ix6.CREATOR);
                    } else if (c5 != 3) {
                        u4f.y(parcel, readInt6);
                    } else {
                        str7 = u4f.h(parcel, readInt6);
                    }
                }
                u4f.m(parcel, z6);
                Pattern pattern = re1.a;
                if (str7 != null) {
                    try {
                        jSONObject = new JSONObject(str7);
                    } catch (JSONException unused) {
                    }
                }
                return new ufa(ix6Var, jSONObject);
            case 5:
                int z7 = u4f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        i17 = u4f.u(parcel, readInt7);
                    } else if (c6 != 3) {
                        u4f.y(parcel, readInt7);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) u4f.g(parcel, readInt7, ParcelFileDescriptor.CREATOR);
                    }
                }
                u4f.m(parcel, z7);
                return new t2e(i17, parcelFileDescriptor3);
            case 6:
                int z8 = u4f.z(parcel);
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
                            f = u4f.r(parcel, readInt8);
                            break;
                        case 3:
                            i21 = u4f.u(parcel, readInt8);
                            break;
                        case 4:
                            i22 = u4f.u(parcel, readInt8);
                            break;
                        case 5:
                            i23 = u4f.u(parcel, readInt8);
                            break;
                        case 6:
                            i24 = u4f.u(parcel, readInt8);
                            break;
                        case 7:
                            i25 = u4f.u(parcel, readInt8);
                            break;
                        case '\b':
                            i26 = u4f.u(parcel, readInt8);
                            break;
                        case '\t':
                            i27 = u4f.u(parcel, readInt8);
                            break;
                        case '\n':
                            str8 = u4f.h(parcel, readInt8);
                            break;
                        case 11:
                            i28 = u4f.u(parcel, readInt8);
                            break;
                        case '\f':
                            i29 = u4f.u(parcel, readInt8);
                            break;
                        case '\r':
                            str9 = u4f.h(parcel, readInt8);
                            break;
                        default:
                            u4f.y(parcel, readInt8);
                            break;
                    }
                }
                u4f.m(parcel, z8);
                return new rsb(f, i21, i22, i23, i24, i25, i26, i27, str8, i28, i29, str9);
            case 7:
                int z9 = u4f.z(parcel);
                String str10 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 2) {
                        str6 = u4f.h(parcel, readInt9);
                    } else if (c7 != 3) {
                        u4f.y(parcel, readInt9);
                    } else {
                        str10 = u4f.h(parcel, readInt9);
                    }
                }
                u4f.m(parcel, z9);
                return new ejc(str6, str10);
            case 8:
                int z10 = u4f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        i16 = u4f.u(parcel, readInt10);
                    } else if (c8 != 3) {
                        u4f.y(parcel, readInt10);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) u4f.g(parcel, readInt10, ParcelFileDescriptor.CREATOR);
                    }
                }
                u4f.m(parcel, z10);
                return new f3e(i16, parcelFileDescriptor2);
            case 9:
                int z11 = u4f.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = u4f.u(parcel, readInt11);
                    } else if (c9 == 3) {
                        i30 = u4f.u(parcel, readInt11);
                    } else if (c9 != 4) {
                        u4f.y(parcel, readInt11);
                    } else {
                        i31 = u4f.u(parcel, readInt11);
                    }
                }
                u4f.m(parcel, z11);
                return new dlc(i15, i30, i31);
            case 10:
                int z12 = u4f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = u4f.u(parcel, readInt12);
                    } else if (c10 != 3) {
                        u4f.y(parcel, readInt12);
                    } else {
                        z13 = u4f.n(parcel, readInt12);
                    }
                }
                u4f.m(parcel, z12);
                return new r3e(i14, z13);
            case 11:
                int z14 = u4f.z(parcel);
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = u4f.u(parcel, readInt13);
                    } else if (c11 == 3) {
                        z15 = u4f.n(parcel, readInt13);
                    } else if (c11 != 4) {
                        u4f.y(parcel, readInt13);
                    } else {
                        z16 = u4f.n(parcel, readInt13);
                    }
                }
                u4f.m(parcel, z14);
                return new c4e(i13, z15, z16);
            case 12:
                int z17 = u4f.z(parcel);
                boolean z18 = false;
                while (parcel.dataPosition() < z17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = u4f.u(parcel, readInt14);
                    } else if (c12 != 3) {
                        u4f.y(parcel, readInt14);
                    } else {
                        z18 = u4f.n(parcel, readInt14);
                    }
                }
                u4f.m(parcel, z17);
                return new a5e(i12, z18);
            case 13:
                int z19 = u4f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        u4f.y(parcel, readInt15);
                    } else {
                        z = u4f.n(parcel, readInt15);
                    }
                }
                u4f.m(parcel, z19);
                return new x50(z);
            case 14:
                int z20 = u4f.z(parcel);
                n2e n2eVar = v2e.b;
                b3e b3eVar = b3e.e;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                kyd kydVar = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z20) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = u4f.u(parcel, readInt16);
                            break;
                        case 2:
                            i33 = u4f.u(parcel, readInt16);
                            break;
                        case 3:
                            str11 = u4f.h(parcel, readInt16);
                            break;
                        case 4:
                            str12 = u4f.h(parcel, readInt16);
                            break;
                        case 5:
                            i34 = u4f.u(parcel, readInt16);
                            break;
                        case 6:
                            str13 = u4f.h(parcel, readInt16);
                            break;
                        case 7:
                            kydVar = (kyd) u4f.g(parcel, readInt16, kyd.CREATOR);
                            break;
                        case '\b':
                            b3eVar = u4f.l(parcel, readInt16, bb4.CREATOR);
                            break;
                        default:
                            u4f.y(parcel, readInt16);
                            break;
                    }
                }
                u4f.m(parcel, z20);
                return new kyd(i32, i33, str11, str12, str13, i34, b3eVar, kydVar);
            case 15:
                int z21 = u4f.z(parcel);
                long j = 0;
                ji5[] ji5VarArr = null;
                int i35 = 0;
                boolean z22 = false;
                while (true) {
                    long j2 = j;
                    while (parcel.dataPosition() < z21) {
                        readInt = parcel.readInt();
                        char c13 = (char) readInt;
                        if (c13 != 2) {
                            if (c13 == 3) {
                                ji5VarArr = (ji5[]) u4f.k(parcel, readInt, ji5.CREATOR);
                            } else if (c13 == 4) {
                                i35 = u4f.u(parcel, readInt);
                            } else if (c13 != 5) {
                                u4f.y(parcel, readInt);
                            } else {
                                z22 = u4f.n(parcel, readInt);
                            }
                        }
                    }
                    u4f.m(parcel, z21);
                    return new pyd(j2, ji5VarArr, i35, z22);
                    j = u4f.w(parcel, readInt);
                    break;
                }
                break;
            case 16:
                int z23 = u4f.z(parcel);
                String str14 = null;
                String str15 = null;
                tf0[] tf0VarArr = null;
                qf0[] qf0VarArr = null;
                String[] strArr = null;
                lf0[] lf0VarArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            sf0Var = (sf0) u4f.g(parcel, readInt17, sf0.CREATOR);
                            break;
                        case 3:
                            str14 = u4f.h(parcel, readInt17);
                            break;
                        case 4:
                            str15 = u4f.h(parcel, readInt17);
                            break;
                        case 5:
                            tf0VarArr = (tf0[]) u4f.k(parcel, readInt17, tf0.CREATOR);
                            break;
                        case 6:
                            qf0VarArr = (qf0[]) u4f.k(parcel, readInt17, qf0.CREATOR);
                            break;
                        case 7:
                            strArr = u4f.i(parcel, readInt17);
                            break;
                        case '\b':
                            lf0VarArr = (lf0[]) u4f.k(parcel, readInt17, lf0.CREATOR);
                            break;
                        default:
                            u4f.y(parcel, readInt17);
                            break;
                    }
                }
                u4f.m(parcel, z23);
                of0 of0Var = new of0();
                of0Var.a = sf0Var;
                of0Var.b = str14;
                of0Var.c = str15;
                of0Var.d = tf0VarArr;
                of0Var.e = qf0VarArr;
                of0Var.f = strArr;
                of0Var.h = lf0VarArr;
                return of0Var;
            case 17:
                int z24 = u4f.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z25 = false;
                boolean z26 = false;
                while (parcel.dataPosition() < z24) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            i11 = u4f.u(parcel, readInt18);
                            break;
                        case 3:
                            i36 = u4f.u(parcel, readInt18);
                            break;
                        case 4:
                            i37 = u4f.u(parcel, readInt18);
                            break;
                        case 5:
                            z25 = u4f.n(parcel, readInt18);
                            break;
                        case 6:
                            z26 = u4f.n(parcel, readInt18);
                            break;
                        case 7:
                            f2 = u4f.r(parcel, readInt18);
                            break;
                        default:
                            u4f.y(parcel, readInt18);
                            break;
                    }
                }
                u4f.m(parcel, z24);
                aae aaeVar = new aae();
                aaeVar.a = i11;
                aaeVar.b = i36;
                aaeVar.c = i37;
                aaeVar.d = z25;
                aaeVar.e = z26;
                aaeVar.f = f2;
                return aaeVar;
            case 18:
                int z27 = u4f.z(parcel);
                String str16 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str17 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        str5 = u4f.h(parcel, readInt19);
                    } else if (c14 == 2) {
                        str17 = u4f.h(parcel, readInt19);
                    } else if (c14 == 3) {
                        str16 = u4f.h(parcel, readInt19);
                    } else if (c14 == 4) {
                        i38 = u4f.u(parcel, readInt19);
                    } else if (c14 != 5) {
                        u4f.y(parcel, readInt19);
                    } else {
                        userAddress = (UserAddress) u4f.g(parcel, readInt19, UserAddress.CREATOR);
                    }
                }
                u4f.m(parcel, z27);
                ce1 ce1Var = new ce1();
                ce1Var.a = str5;
                ce1Var.b = str17;
                ce1Var.c = str16;
                ce1Var.d = i38;
                ce1Var.e = userAddress;
                return ce1Var;
            case 19:
                int z28 = u4f.z(parcel);
                PendingIntent pendingIntent = null;
                int i39 = 0;
                su2 su2Var = null;
                while (parcel.dataPosition() < z28) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i39 = u4f.u(parcel, readInt20);
                    } else if (c15 == 2) {
                        str4 = u4f.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) u4f.g(parcel, readInt20, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        u4f.y(parcel, readInt20);
                    } else {
                        su2Var = (su2) u4f.g(parcel, readInt20, su2.CREATOR);
                    }
                }
                u4f.m(parcel, z28);
                return new Status(i39, str4, pendingIntent, su2Var);
            case 20:
                int z29 = u4f.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c16 = (char) readInt21;
                    if (c16 == 2) {
                        i10 = u4f.u(parcel, readInt21);
                    } else if (c16 != 3) {
                        u4f.y(parcel, readInt21);
                    } else {
                        str3 = u4f.h(parcel, readInt21);
                    }
                }
                u4f.m(parcel, z29);
                return new g5e(i10, str3);
            case 21:
                int z30 = u4f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c17 = (char) readInt22;
                    if (c17 == 2) {
                        i9 = u4f.u(parcel, readInt22);
                    } else if (c17 != 3) {
                        u4f.y(parcel, readInt22);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) u4f.g(parcel, readInt22, ConnectionConfiguration.CREATOR);
                    }
                }
                u4f.m(parcel, z30);
                return new t5e(i9, connectionConfiguration);
            case 22:
                int z31 = u4f.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c18 = (char) readInt23;
                    if (c18 == 2) {
                        i8 = u4f.u(parcel, readInt23);
                    } else if (c18 != 3) {
                        u4f.y(parcel, readInt23);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) u4f.k(parcel, readInt23, ConnectionConfiguration.CREATOR);
                    }
                }
                u4f.m(parcel, z31);
                return new c6e(i8, connectionConfigurationArr);
            case 23:
                int z32 = u4f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 2) {
                        i7 = u4f.u(parcel, readInt24);
                    } else if (c19 != 3) {
                        u4f.y(parcel, readInt24);
                    } else {
                        arrayList = u4f.l(parcel, readInt24, hke.CREATOR);
                    }
                }
                u4f.m(parcel, z32);
                return new n6e(i7, arrayList);
            case 24:
                int z33 = u4f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c20 = (char) readInt25;
                    if (c20 == 2) {
                        i6 = u4f.u(parcel, readInt25);
                    } else if (c20 != 3) {
                        u4f.y(parcel, readInt25);
                    } else {
                        s0eVar = (s0e) u4f.g(parcel, readInt25, s0e.CREATOR);
                    }
                }
                u4f.m(parcel, z33);
                return new w6e(i6, s0eVar);
            case 25:
                int z34 = u4f.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c21 = (char) readInt26;
                    if (c21 == 2) {
                        i5 = u4f.u(parcel, readInt26);
                    } else if (c21 != 3) {
                        u4f.y(parcel, readInt26);
                    } else {
                        str2 = u4f.h(parcel, readInt26);
                    }
                }
                u4f.m(parcel, z34);
                return new f7e(i5, str2);
            case 26:
                int z35 = u4f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 2) {
                        i4 = u4f.u(parcel, readInt27);
                    } else if (c22 != 3) {
                        u4f.y(parcel, readInt27);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) u4f.g(parcel, readInt27, ParcelFileDescriptor.CREATOR);
                    }
                }
                u4f.m(parcel, z35);
                return new p7e(i4, parcelFileDescriptor);
            case 27:
                int z36 = u4f.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c23 = (char) readInt28;
                    if (c23 == 2) {
                        i3 = u4f.u(parcel, readInt28);
                    } else if (c23 != 3) {
                        u4f.y(parcel, readInt28);
                    } else {
                        hkeVar = (hke) u4f.g(parcel, readInt28, hke.CREATOR);
                    }
                }
                u4f.m(parcel, z36);
                return new y7e(i3, hkeVar);
            case 28:
                int z37 = u4f.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c24 = (char) readInt29;
                    if (c24 == 2) {
                        i2 = u4f.u(parcel, readInt29);
                    } else if (c24 != 3) {
                        u4f.y(parcel, readInt29);
                    } else {
                        str = u4f.h(parcel, readInt29);
                    }
                }
                u4f.m(parcel, z37);
                return new i8e(i2, str);
            default:
                int z38 = u4f.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c25 = (char) readInt30;
                    if (c25 == 2) {
                        latLng = (LatLng) u4f.g(parcel, readInt30, LatLng.CREATOR);
                    } else if (c25 != 3) {
                        u4f.y(parcel, readInt30);
                    } else {
                        latLng2 = (LatLng) u4f.g(parcel, readInt30, LatLng.CREATOR);
                    }
                }
                u4f.m(parcel, z38);
                return new LatLngBounds(latLng, latLng2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new s0e[i];
            case 1:
                return new l1e[i];
            case 2:
                return new w1e[i];
            case 3:
                return new h2e[i];
            case 4:
                return new ufa[i];
            case 5:
                return new t2e[i];
            case 6:
                return new rsb[i];
            case 7:
                return new ejc[i];
            case 8:
                return new f3e[i];
            case 9:
                return new dlc[i];
            case 10:
                return new r3e[i];
            case 11:
                return new c4e[i];
            case 12:
                return new a5e[i];
            case 13:
                return new x50[i];
            case 14:
                return new kyd[i];
            case 15:
                return new pyd[i];
            case 16:
                return new of0[i];
            case 17:
                return new aae[i];
            case 18:
                return new ce1[i];
            case 19:
                return new Status[i];
            case 20:
                return new g5e[i];
            case 21:
                return new t5e[i];
            case 22:
                return new c6e[i];
            case 23:
                return new n6e[i];
            case 24:
                return new w6e[i];
            case 25:
                return new f7e[i];
            case 26:
                return new p7e[i];
            case 27:
                return new y7e[i];
            case 28:
                return new i8e[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
