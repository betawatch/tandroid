// default package

import android.graphics.Point;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.identity.intents.model.UserAddress;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wmg implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ wmg(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        JSONObject jSONObject;
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        int i2 = 0;
        int i3 = 0;
        boolean z3 = false;
        boolean z4 = false;
        int i4 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        wrg wrgVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        zmg zmgVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = z8i.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = z8i.h(parcel, readInt);
                    } else if (c != 2) {
                        z8i.y(parcel, readInt);
                    } else {
                        str13 = z8i.h(parcel, readInt);
                    }
                }
                z8i.m(parcel, z5);
                return new l23(str, str13);
            case 1:
                try {
                    return qz8.a(parcel.readString());
                } catch (pz8 e) {
                    o7f.i(e);
                    return null;
                }
            case 2:
                int z6 = z8i.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = z8i.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = z8i.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = z8i.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        z8i.y(parcel, readInt2);
                    } else {
                        str16 = z8i.h(parcel, readInt2);
                    }
                }
                z8i.m(parcel, z6);
                return new rz8(str14, bArr, str15, str16);
            case 3:
                int z7 = z8i.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = z8i.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = z8i.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        z8i.y(parcel, readInt3);
                    } else {
                        f3 = z8i.r(parcel, readInt3);
                    }
                }
                z8i.m(parcel, z7);
                return new zmg(f, f2, f3);
            case 4:
                int z8 = z8i.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = z8i.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        z8i.y(parcel, readInt4);
                    } else {
                        bundle = z8i.a(parcel, readInt4);
                    }
                }
                z8i.m(parcel, z8);
                fng fngVar = new fng();
                fngVar.a = str12;
                fngVar.b = bundle;
                return fngVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return be9.a(readString);
                } catch (ae9 e2) {
                    o7f.i(e2);
                    return null;
                }
            case 6:
                int z9 = z8i.z(parcel);
                zmg zmgVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        zmgVar = (zmg) z8i.g(parcel, readInt5, zmg.CREATOR);
                    } else if (c5 != 3) {
                        z8i.y(parcel, readInt5);
                    } else {
                        zmgVar2 = (zmg) z8i.g(parcel, readInt5, zmg.CREATOR);
                    }
                }
                z8i.m(parcel, z9);
                return new ong(zmgVar, zmgVar2);
            case 7:
                int z10 = z8i.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        z8i.y(parcel, readInt6);
                    } else {
                        str11 = z8i.h(parcel, readInt6);
                    }
                }
                z8i.m(parcel, z10);
                return new ung(str11);
            case 8:
                try {
                    return d1f.a(parcel.readString());
                } catch (e1f e3) {
                    o7f.i(e3);
                    return null;
                }
            case 9:
                int z11 = z8i.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = z8i.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        z8i.y(parcel, readInt7);
                    } else {
                        str17 = z8i.h(parcel, readInt7);
                    }
                }
                z8i.m(parcel, z11);
                return new f1f(str10, str17);
            case 10:
                try {
                    return yz.a(parcel.readString());
                } catch (xz e4) {
                    o7f.i(e4);
                    return null;
                }
            case 11:
                int z12 = z8i.z(parcel);
                String str18 = null;
                String str19 = null;
                String str20 = null;
                String str21 = null;
                String str22 = null;
                String str23 = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                String str27 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt8 = parcel.readInt();
                    boolean z13 = z;
                    switch ((char) readInt8) {
                        case 2:
                            str9 = z8i.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = z8i.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = z8i.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = z8i.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = z8i.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = z8i.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = z8i.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = z8i.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = z8i.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = z8i.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = z8i.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = z8i.h(parcel, readInt8);
                            break;
                        case 14:
                            z = z8i.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = z8i.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = z8i.h(parcel, readInt8);
                            break;
                        default:
                            z8i.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                z8i.m(parcel, z12);
                UserAddress userAddress = new UserAddress();
                userAddress.a = str9;
                userAddress.b = str18;
                userAddress.c = str19;
                userAddress.d = str20;
                userAddress.e = str21;
                userAddress.f = str22;
                userAddress.h = str23;
                userAddress.n = str24;
                userAddress.r = str25;
                userAddress.s = str26;
                userAddress.w = str27;
                userAddress.x = str28;
                userAddress.y = z;
                userAddress.H = str29;
                userAddress.I = str30;
                return userAddress;
            case 12:
                int z14 = z8i.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = z8i.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        z8i.y(parcel, readInt9);
                    } else {
                        str31 = z8i.h(parcel, readInt9);
                    }
                }
                z8i.m(parcel, z14);
                a54 a54Var = new a54();
                a54Var.a = str8;
                a54Var.b = str31;
                return a54Var;
            case 13:
                int z15 = z8i.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        z8i.y(parcel, readInt10);
                    } else {
                        str7 = z8i.h(parcel, readInt10);
                    }
                }
                z8i.m(parcel, z15);
                return new iig(str7);
            case 14:
                int z16 = z8i.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                kg0 kg0Var = null;
                ng0 ng0Var = null;
                og0 og0Var = null;
                qg0 qg0Var = null;
                pg0 pg0Var = null;
                lg0 lg0Var = null;
                byte[] bArr2 = null;
                ig0 ig0Var = null;
                hg0 hg0Var = null;
                jg0 jg0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    lg0 lg0Var2 = lg0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = z8i.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = z8i.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = z8i.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = z8i.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) z8i.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            kg0Var = (kg0) z8i.g(parcel, readInt11, kg0.CREATOR);
                            break;
                        case '\b':
                            ng0Var = (ng0) z8i.g(parcel, readInt11, ng0.CREATOR);
                            break;
                        case '\t':
                            og0Var = (og0) z8i.g(parcel, readInt11, og0.CREATOR);
                            break;
                        case '\n':
                            qg0Var = (qg0) z8i.g(parcel, readInt11, qg0.CREATOR);
                            break;
                        case 11:
                            pg0Var = (pg0) z8i.g(parcel, readInt11, pg0.CREATOR);
                            break;
                        case '\f':
                            lg0Var = (lg0) z8i.g(parcel, readInt11, lg0.CREATOR);
                            continue;
                        case '\r':
                            hg0Var = (hg0) z8i.g(parcel, readInt11, hg0.CREATOR);
                            break;
                        case 14:
                            ig0Var = (ig0) z8i.g(parcel, readInt11, ig0.CREATOR);
                            break;
                        case 15:
                            jg0Var = (jg0) z8i.g(parcel, readInt11, jg0.CREATOR);
                            break;
                        case 16:
                            bArr2 = z8i.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = z8i.n(parcel, readInt11);
                            break;
                        default:
                            z8i.y(parcel, readInt11);
                            break;
                    }
                    lg0Var = lg0Var2;
                }
                z8i.m(parcel, z16);
                rg0 rg0Var = new rg0();
                rg0Var.a = i4;
                rg0Var.b = str6;
                rg0Var.I = bArr2;
                rg0Var.c = str32;
                rg0Var.d = i5;
                rg0Var.e = pointArr;
                rg0Var.J = z17;
                rg0Var.f = kg0Var;
                rg0Var.h = ng0Var;
                rg0Var.n = og0Var;
                rg0Var.r = qg0Var;
                rg0Var.s = pg0Var;
                rg0Var.w = lg0Var;
                rg0Var.x = hg0Var;
                rg0Var.y = ig0Var;
                rg0Var.H = jg0Var;
                return rg0Var;
            case 15:
                int z18 = z8i.z(parcel);
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                String str37 = null;
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    switch ((char) readInt12) {
                        case 2:
                            str5 = z8i.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = z8i.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = z8i.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = z8i.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = z8i.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = z8i.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = z8i.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = z8i.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = z8i.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = z8i.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = z8i.h(parcel, readInt12);
                            break;
                        default:
                            z8i.y(parcel, readInt12);
                            break;
                    }
                }
                z8i.m(parcel, z18);
                lig ligVar = new lig();
                ligVar.a = str5;
                ligVar.b = str33;
                ligVar.c = str34;
                ligVar.d = str35;
                ligVar.e = str36;
                ligVar.f = str37;
                ligVar.h = str38;
                ligVar.n = str39;
                ligVar.r = str40;
                ligVar.s = z4;
                ligVar.w = str41;
                return ligVar;
            case 16:
                int z19 = z8i.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        z8i.y(parcel, readInt13);
                    } else {
                        str4 = z8i.h(parcel, readInt13);
                    }
                }
                z8i.m(parcel, z19);
                return new pig(str4);
            case 17:
                return new n0h(parcel.readStrongBinder());
            case 18:
                int z20 = z8i.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = z8i.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = z8i.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = z8i.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        z8i.y(parcel, readInt14);
                    } else {
                        z21 = z8i.n(parcel, readInt14);
                    }
                }
                z8i.m(parcel, z20);
                return new a94(j, str42, i6, z21);
            case 19:
                int z22 = z8i.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z23 = false;
                boolean z24 = false;
                boolean z25 = false;
                String str43 = null;
                String[] strArr = null;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            j2 = z8i.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = z8i.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = z8i.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = z8i.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = z8i.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = z8i.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = z8i.n(parcel, readInt15);
                            break;
                        default:
                            z8i.y(parcel, readInt15);
                            break;
                    }
                }
                z8i.m(parcel, z22);
                return new da(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = z8i.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        z8i.y(parcel, readInt16);
                    } else {
                        z3 = z8i.n(parcel, readInt16);
                    }
                }
                z8i.m(parcel, z26);
                return new qif(z3);
            case 21:
                try {
                    return rif.a(parcel.readString());
                } catch (qpg e5) {
                    o7f.i(e5);
                    return null;
                }
            case 22:
                int z27 = z8i.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        z8i.y(parcel, readInt17);
                    } else {
                        arrayList = z8i.l(parcel, readInt17, fkf.CREATOR);
                    }
                }
                z8i.m(parcel, z27);
                return new ekf(arrayList);
            case 23:
                int z28 = z8i.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = z8i.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        z8i.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        z8i.y(parcel, readInt18);
                    } else {
                        z8i.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                z8i.m(parcel, z28);
                return new fkf(i3, s, s2);
            case 24:
                int z29 = z8i.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        wrgVar = (wrg) z8i.g(parcel, readInt19, wrg.CREATOR);
                    } else if (c10 == 3) {
                        i2 = z8i.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = z8i.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        z8i.y(parcel, readInt19);
                    } else {
                        i8 = z8i.u(parcel, readInt19);
                    }
                }
                z8i.m(parcel, z29);
                return new dqg(wrgVar, i2, i7, i8);
            case 25:
                int z30 = z8i.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = z8i.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = z8i.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        z8i.y(parcel, readInt20);
                    } else {
                        str45 = z8i.h(parcel, readInt20);
                    }
                }
                z8i.m(parcel, z30);
                return new wrg(str3, str44, str45);
            case 26:
                int z31 = z8i.z(parcel);
                boolean z32 = false;
                l23 l23Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = z8i.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = z8i.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = z8i.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        z8i.y(parcel, readInt21);
                    } else {
                        l23Var = (l23) z8i.g(parcel, readInt21, l23.CREATOR);
                    }
                }
                z8i.m(parcel, z31);
                return new o36(z2, str2, z32, l23Var);
            case 27:
                int z33 = z8i.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        z8i.y(parcel, readInt22);
                    } else {
                        i = z8i.u(parcel, readInt22);
                    }
                }
                z8i.m(parcel, z33);
                return new atg(i);
            case 28:
                int z34 = z8i.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = z8i.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = z8i.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = z8i.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = z8i.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        z8i.y(parcel, readInt23);
                    } else {
                        str46 = z8i.h(parcel, readInt23);
                    }
                }
                z8i.m(parcel, z34);
                Pattern pattern = me1.a;
                if (str46 != null) {
                    try {
                        jSONObject = new JSONObject(str46);
                    } catch (JSONException unused) {
                    }
                    return new MediaError(str47, j4, num, str48, jSONObject);
                }
                jSONObject = null;
                return new MediaError(str47, j4, num, str48, jSONObject);
            default:
                int z35 = z8i.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                wu6 wu6Var = null;
                ArrayList arrayList2 = null;
                wte wteVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                lkf lkfVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = z8i.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = z8i.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = z8i.h(parcel, readInt24);
                            break;
                        case 5:
                            wu6Var = (wu6) z8i.g(parcel, readInt24, wu6.CREATOR);
                            break;
                        case 6:
                            j5 = z8i.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = z8i.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            wteVar = (wte) z8i.g(parcel, readInt24, wte.CREATOR);
                            break;
                        case '\t':
                            str51 = z8i.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = z8i.l(parcel, readInt24, da.CREATOR);
                            break;
                        case 11:
                            arrayList4 = z8i.l(parcel, readInt24, ca.CREATOR);
                            break;
                        case '\f':
                            str52 = z8i.h(parcel, readInt24);
                            break;
                        case '\r':
                            lkfVar = (lkf) z8i.g(parcel, readInt24, lkf.CREATOR);
                            break;
                        case 14:
                            j6 = z8i.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = z8i.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = z8i.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = z8i.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = z8i.h(parcel, readInt24);
                            break;
                        default:
                            z8i.y(parcel, readInt24);
                            break;
                    }
                }
                z8i.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, wu6Var, j5, arrayList2, wteVar, str51, arrayList3, arrayList4, str52, lkfVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new l23[i];
            case 1:
                return new qz8[i];
            case 2:
                return new rz8[i];
            case 3:
                return new zmg[i];
            case 4:
                return new fng[i];
            case 5:
                return new be9[i];
            case 6:
                return new ong[i];
            case 7:
                return new ung[i];
            case 8:
                return new d1f[i];
            case 9:
                return new f1f[i];
            case 10:
                return new yz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new a54[i];
            case 13:
                return new iig[i];
            case 14:
                return new rg0[i];
            case 15:
                return new lig[i];
            case 16:
                return new pig[i];
            case 17:
                return new n0h[i];
            case 18:
                return new a94[i];
            case 19:
                return new da[i];
            case 20:
                return new qif[i];
            case 21:
                return new rif[i];
            case 22:
                return new ekf[i];
            case 23:
                return new fkf[i];
            case 24:
                return new dqg[i];
            case 25:
                return new wrg[i];
            case 26:
                return new o36[i];
            case 27:
                return new atg[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
