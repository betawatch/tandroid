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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vjf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ vjf(byte b) {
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
        xof xofVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        yjf yjfVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = r4h.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = r4h.h(parcel, readInt);
                    } else if (c != 2) {
                        r4h.y(parcel, readInt);
                    } else {
                        str13 = r4h.h(parcel, readInt);
                    }
                }
                r4h.m(parcel, z5);
                return new x73(str, str13);
            case 1:
                try {
                    return pe9.a(parcel.readString());
                } catch (oe9 e) {
                    mvd.j(e);
                    return null;
                }
            case 2:
                int z6 = r4h.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = r4h.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = r4h.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = r4h.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        r4h.y(parcel, readInt2);
                    } else {
                        str16 = r4h.h(parcel, readInt2);
                    }
                }
                r4h.m(parcel, z6);
                return new qe9(str14, bArr, str15, str16);
            case 3:
                int z7 = r4h.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = r4h.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = r4h.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        r4h.y(parcel, readInt3);
                    } else {
                        f3 = r4h.r(parcel, readInt3);
                    }
                }
                r4h.m(parcel, z7);
                return new yjf(f, f2, f3);
            case 4:
                int z8 = r4h.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = r4h.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        r4h.y(parcel, readInt4);
                    } else {
                        bundle = r4h.a(parcel, readInt4);
                    }
                }
                r4h.m(parcel, z8);
                ekf ekfVar = new ekf();
                ekfVar.a = str12;
                ekfVar.b = bundle;
                return ekfVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return xt9.a(readString);
                } catch (wt9 e2) {
                    mvd.j(e2);
                    return null;
                }
            case 6:
                int z9 = r4h.z(parcel);
                yjf yjfVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        yjfVar = (yjf) r4h.g(parcel, readInt5, yjf.CREATOR);
                    } else if (c5 != 3) {
                        r4h.y(parcel, readInt5);
                    } else {
                        yjfVar2 = (yjf) r4h.g(parcel, readInt5, yjf.CREATOR);
                    }
                }
                r4h.m(parcel, z9);
                return new nkf(yjfVar, yjfVar2);
            case 7:
                int z10 = r4h.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        r4h.y(parcel, readInt6);
                    } else {
                        str11 = r4h.h(parcel, readInt6);
                    }
                }
                r4h.m(parcel, z10);
                return new tkf(str11);
            case 8:
                try {
                    return pwd.a(parcel.readString());
                } catch (qwd e3) {
                    mvd.j(e3);
                    return null;
                }
            case 9:
                int z11 = r4h.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = r4h.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        r4h.y(parcel, readInt7);
                    } else {
                        str17 = r4h.h(parcel, readInt7);
                    }
                }
                r4h.m(parcel, z11);
                return new rwd(str10, str17);
            case 10:
                try {
                    return s00.a(parcel.readString());
                } catch (r00 e4) {
                    mvd.j(e4);
                    return null;
                }
            case 11:
                int z12 = r4h.z(parcel);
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
                            str9 = r4h.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = r4h.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = r4h.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = r4h.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = r4h.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = r4h.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = r4h.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = r4h.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = r4h.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = r4h.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = r4h.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = r4h.h(parcel, readInt8);
                            break;
                        case 14:
                            z = r4h.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = r4h.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = r4h.h(parcel, readInt8);
                            break;
                        default:
                            r4h.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                r4h.m(parcel, z12);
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
                int z14 = r4h.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = r4h.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        r4h.y(parcel, readInt9);
                    } else {
                        str31 = r4h.h(parcel, readInt9);
                    }
                }
                r4h.m(parcel, z14);
                gc4 gc4Var = new gc4();
                gc4Var.a = str8;
                gc4Var.b = str31;
                return gc4Var;
            case 13:
                int z15 = r4h.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        r4h.y(parcel, readInt10);
                    } else {
                        str7 = r4h.h(parcel, readInt10);
                    }
                }
                r4h.m(parcel, z15);
                return new jff(str7);
            case 14:
                int z16 = r4h.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                kh0 kh0Var = null;
                nh0 nh0Var = null;
                oh0 oh0Var = null;
                qh0 qh0Var = null;
                ph0 ph0Var = null;
                lh0 lh0Var = null;
                byte[] bArr2 = null;
                ih0 ih0Var = null;
                hh0 hh0Var = null;
                jh0 jh0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    lh0 lh0Var2 = lh0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = r4h.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = r4h.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = r4h.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = r4h.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) r4h.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            kh0Var = (kh0) r4h.g(parcel, readInt11, kh0.CREATOR);
                            break;
                        case '\b':
                            nh0Var = (nh0) r4h.g(parcel, readInt11, nh0.CREATOR);
                            break;
                        case '\t':
                            oh0Var = (oh0) r4h.g(parcel, readInt11, oh0.CREATOR);
                            break;
                        case '\n':
                            qh0Var = (qh0) r4h.g(parcel, readInt11, qh0.CREATOR);
                            break;
                        case 11:
                            ph0Var = (ph0) r4h.g(parcel, readInt11, ph0.CREATOR);
                            break;
                        case '\f':
                            lh0Var = (lh0) r4h.g(parcel, readInt11, lh0.CREATOR);
                            continue;
                        case '\r':
                            hh0Var = (hh0) r4h.g(parcel, readInt11, hh0.CREATOR);
                            break;
                        case 14:
                            ih0Var = (ih0) r4h.g(parcel, readInt11, ih0.CREATOR);
                            break;
                        case 15:
                            jh0Var = (jh0) r4h.g(parcel, readInt11, jh0.CREATOR);
                            break;
                        case 16:
                            bArr2 = r4h.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = r4h.n(parcel, readInt11);
                            break;
                        default:
                            r4h.y(parcel, readInt11);
                            break;
                    }
                    lh0Var = lh0Var2;
                }
                r4h.m(parcel, z16);
                rh0 rh0Var = new rh0();
                rh0Var.a = i4;
                rh0Var.b = str6;
                rh0Var.I = bArr2;
                rh0Var.c = str32;
                rh0Var.d = i5;
                rh0Var.e = pointArr;
                rh0Var.J = z17;
                rh0Var.f = kh0Var;
                rh0Var.h = nh0Var;
                rh0Var.n = oh0Var;
                rh0Var.r = qh0Var;
                rh0Var.s = ph0Var;
                rh0Var.w = lh0Var;
                rh0Var.x = hh0Var;
                rh0Var.y = ih0Var;
                rh0Var.H = jh0Var;
                return rh0Var;
            case 15:
                int z18 = r4h.z(parcel);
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
                            str5 = r4h.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = r4h.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = r4h.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = r4h.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = r4h.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = r4h.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = r4h.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = r4h.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = r4h.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = r4h.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = r4h.h(parcel, readInt12);
                            break;
                        default:
                            r4h.y(parcel, readInt12);
                            break;
                    }
                }
                r4h.m(parcel, z18);
                mff mffVar = new mff();
                mffVar.a = str5;
                mffVar.b = str33;
                mffVar.c = str34;
                mffVar.d = str35;
                mffVar.e = str36;
                mffVar.f = str37;
                mffVar.h = str38;
                mffVar.n = str39;
                mffVar.r = str40;
                mffVar.s = z4;
                mffVar.w = str41;
                return mffVar;
            case 16:
                int z19 = r4h.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        r4h.y(parcel, readInt13);
                    } else {
                        str4 = r4h.h(parcel, readInt13);
                    }
                }
                r4h.m(parcel, z19);
                return new qff(str4);
            case 17:
                return new qxf(parcel.readStrongBinder());
            case 18:
                int z20 = r4h.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = r4h.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = r4h.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = r4h.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        r4h.y(parcel, readInt14);
                    } else {
                        z21 = r4h.n(parcel, readInt14);
                    }
                }
                r4h.m(parcel, z20);
                return new hg4(str42, i6, j, z21);
            case 19:
                int z22 = r4h.z(parcel);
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
                            j2 = r4h.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = r4h.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = r4h.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = r4h.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = r4h.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = r4h.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = r4h.n(parcel, readInt15);
                            break;
                        default:
                            r4h.y(parcel, readInt15);
                            break;
                    }
                }
                r4h.m(parcel, z22);
                return new da(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = r4h.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        r4h.y(parcel, readInt16);
                    } else {
                        z3 = r4h.n(parcel, readInt16);
                    }
                }
                r4h.m(parcel, z26);
                return new vee(z3);
            case 21:
                try {
                    return wee.a(parcel.readString());
                } catch (pmf e5) {
                    mvd.j(e5);
                    return null;
                }
            case 22:
                int z27 = r4h.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        r4h.y(parcel, readInt17);
                    } else {
                        arrayList = r4h.l(parcel, readInt17, mge.CREATOR);
                    }
                }
                r4h.m(parcel, z27);
                return new lge(arrayList);
            case 23:
                int z28 = r4h.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = r4h.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        r4h.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        r4h.y(parcel, readInt18);
                    } else {
                        r4h.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                r4h.m(parcel, z28);
                return new mge(i3, s, s2);
            case 24:
                int z29 = r4h.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        xofVar = (xof) r4h.g(parcel, readInt19, xof.CREATOR);
                    } else if (c10 == 3) {
                        i2 = r4h.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = r4h.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        r4h.y(parcel, readInt19);
                    } else {
                        i8 = r4h.u(parcel, readInt19);
                    }
                }
                r4h.m(parcel, z29);
                return new enf(xofVar, i2, i7, i8);
            case 25:
                int z30 = r4h.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = r4h.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = r4h.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        r4h.y(parcel, readInt20);
                    } else {
                        str45 = r4h.h(parcel, readInt20);
                    }
                }
                r4h.m(parcel, z30);
                return new xof(str3, str44, str45);
            case 26:
                int z31 = r4h.z(parcel);
                boolean z32 = false;
                x73 x73Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = r4h.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = r4h.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = r4h.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        r4h.y(parcel, readInt21);
                    } else {
                        x73Var = (x73) r4h.g(parcel, readInt21, x73.CREATOR);
                    }
                }
                r4h.m(parcel, z31);
                return new af6(z2, str2, z32, x73Var);
            case 27:
                int z33 = r4h.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        r4h.y(parcel, readInt22);
                    } else {
                        i = r4h.u(parcel, readInt22);
                    }
                }
                r4h.m(parcel, z33);
                return new bqf(i);
            case 28:
                int z34 = r4h.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = r4h.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = r4h.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = r4h.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = r4h.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        r4h.y(parcel, readInt23);
                    } else {
                        str46 = r4h.h(parcel, readInt23);
                    }
                }
                r4h.m(parcel, z34);
                Pattern pattern = og1.a;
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
                int z35 = r4h.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                e67 e67Var = null;
                ArrayList arrayList2 = null;
                zod zodVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                sge sgeVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = r4h.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = r4h.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = r4h.h(parcel, readInt24);
                            break;
                        case 5:
                            e67Var = (e67) r4h.g(parcel, readInt24, e67.CREATOR);
                            break;
                        case 6:
                            j5 = r4h.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = r4h.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            zodVar = (zod) r4h.g(parcel, readInt24, zod.CREATOR);
                            break;
                        case '\t':
                            str51 = r4h.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = r4h.l(parcel, readInt24, da.CREATOR);
                            break;
                        case 11:
                            arrayList4 = r4h.l(parcel, readInt24, ca.CREATOR);
                            break;
                        case '\f':
                            str52 = r4h.h(parcel, readInt24);
                            break;
                        case '\r':
                            sgeVar = (sge) r4h.g(parcel, readInt24, sge.CREATOR);
                            break;
                        case 14:
                            j6 = r4h.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = r4h.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = r4h.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = r4h.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = r4h.h(parcel, readInt24);
                            break;
                        default:
                            r4h.y(parcel, readInt24);
                            break;
                    }
                }
                r4h.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, e67Var, j5, arrayList2, zodVar, str51, arrayList3, arrayList4, str52, sgeVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x73[i];
            case 1:
                return new pe9[i];
            case 2:
                return new qe9[i];
            case 3:
                return new yjf[i];
            case 4:
                return new ekf[i];
            case 5:
                return new xt9[i];
            case 6:
                return new nkf[i];
            case 7:
                return new tkf[i];
            case 8:
                return new pwd[i];
            case 9:
                return new rwd[i];
            case 10:
                return new s00[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new gc4[i];
            case 13:
                return new jff[i];
            case 14:
                return new rh0[i];
            case 15:
                return new mff[i];
            case 16:
                return new qff[i];
            case 17:
                return new qxf[i];
            case 18:
                return new hg4[i];
            case 19:
                return new da[i];
            case 20:
                return new vee[i];
            case 21:
                return new wee[i];
            case 22:
                return new lge[i];
            case 23:
                return new mge[i];
            case 24:
                return new enf[i];
            case 25:
                return new xof[i];
            case 26:
                return new af6[i];
            case 27:
                return new bqf[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
