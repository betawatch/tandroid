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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vkd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ vkd(byte b) {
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
        zpd zpdVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        ykd ykdVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = v4f.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = v4f.h(parcel, readInt);
                    } else if (c != 2) {
                        v4f.y(parcel, readInt);
                    } else {
                        str13 = v4f.h(parcel, readInt);
                    }
                }
                v4f.m(parcel, z5);
                return new e53(str, str13);
            case 1:
                try {
                    return l39.a(parcel.readString());
                } catch (k39 e) {
                    knb.h(e);
                    return null;
                }
            case 2:
                int z6 = v4f.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = v4f.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = v4f.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = v4f.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        v4f.y(parcel, readInt2);
                    } else {
                        str16 = v4f.h(parcel, readInt2);
                    }
                }
                v4f.m(parcel, z6);
                return new m39(str14, bArr, str15, str16);
            case 3:
                int z7 = v4f.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = v4f.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = v4f.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        v4f.y(parcel, readInt3);
                    } else {
                        f3 = v4f.r(parcel, readInt3);
                    }
                }
                v4f.m(parcel, z7);
                return new ykd(f, f2, f3);
            case 4:
                int z8 = v4f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = v4f.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        v4f.y(parcel, readInt4);
                    } else {
                        bundle = v4f.a(parcel, readInt4);
                    }
                }
                v4f.m(parcel, z8);
                eld eldVar = new eld();
                eldVar.a = str12;
                eldVar.b = bundle;
                return eldVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return aj9.a(readString);
                } catch (zi9 e2) {
                    knb.h(e2);
                    return null;
                }
            case 6:
                int z9 = v4f.z(parcel);
                ykd ykdVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        ykdVar = (ykd) v4f.g(parcel, readInt5, ykd.CREATOR);
                    } else if (c5 != 3) {
                        v4f.y(parcel, readInt5);
                    } else {
                        ykdVar2 = (ykd) v4f.g(parcel, readInt5, ykd.CREATOR);
                    }
                }
                v4f.m(parcel, z9);
                return new nld(ykdVar, ykdVar2);
            case 7:
                int z10 = v4f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        v4f.y(parcel, readInt6);
                    } else {
                        str11 = v4f.h(parcel, readInt6);
                    }
                }
                v4f.m(parcel, z10);
                return new tld(str11);
            case 8:
                try {
                    return xzb.a(parcel.readString());
                } catch (yzb e3) {
                    knb.h(e3);
                    return null;
                }
            case 9:
                int z11 = v4f.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = v4f.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        v4f.y(parcel, readInt7);
                    } else {
                        str17 = v4f.h(parcel, readInt7);
                    }
                }
                v4f.m(parcel, z11);
                return new zzb(str10, str17);
            case 10:
                try {
                    return cz.a(parcel.readString());
                } catch (bz e4) {
                    knb.h(e4);
                    return null;
                }
            case 11:
                int z12 = v4f.z(parcel);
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
                            str9 = v4f.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = v4f.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = v4f.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = v4f.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = v4f.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = v4f.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = v4f.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = v4f.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = v4f.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = v4f.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = v4f.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = v4f.h(parcel, readInt8);
                            break;
                        case 14:
                            z = v4f.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = v4f.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = v4f.h(parcel, readInt8);
                            break;
                        default:
                            v4f.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                v4f.m(parcel, z12);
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
                userAddress.E = str29;
                userAddress.F = str30;
                return userAddress;
            case 12:
                int z14 = v4f.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = v4f.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        v4f.y(parcel, readInt9);
                    } else {
                        str31 = v4f.h(parcel, readInt9);
                    }
                }
                v4f.m(parcel, z14);
                n74 n74Var = new n74();
                n74Var.a = str8;
                n74Var.b = str31;
                return n74Var;
            case 13:
                int z15 = v4f.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        v4f.y(parcel, readInt10);
                    } else {
                        str7 = v4f.h(parcel, readInt10);
                    }
                }
                v4f.m(parcel, z15);
                return new dgd(str7);
            case 14:
                int z16 = v4f.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                pf0 pf0Var = null;
                sf0 sf0Var = null;
                tf0 tf0Var = null;
                vf0 vf0Var = null;
                uf0 uf0Var = null;
                qf0 qf0Var = null;
                byte[] bArr2 = null;
                nf0 nf0Var = null;
                mf0 mf0Var = null;
                of0 of0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    qf0 qf0Var2 = qf0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = v4f.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = v4f.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = v4f.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = v4f.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) v4f.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            pf0Var = (pf0) v4f.g(parcel, readInt11, pf0.CREATOR);
                            break;
                        case '\b':
                            sf0Var = (sf0) v4f.g(parcel, readInt11, sf0.CREATOR);
                            break;
                        case '\t':
                            tf0Var = (tf0) v4f.g(parcel, readInt11, tf0.CREATOR);
                            break;
                        case '\n':
                            vf0Var = (vf0) v4f.g(parcel, readInt11, vf0.CREATOR);
                            break;
                        case 11:
                            uf0Var = (uf0) v4f.g(parcel, readInt11, uf0.CREATOR);
                            break;
                        case '\f':
                            qf0Var = (qf0) v4f.g(parcel, readInt11, qf0.CREATOR);
                            continue;
                        case '\r':
                            mf0Var = (mf0) v4f.g(parcel, readInt11, mf0.CREATOR);
                            break;
                        case 14:
                            nf0Var = (nf0) v4f.g(parcel, readInt11, nf0.CREATOR);
                            break;
                        case 15:
                            of0Var = (of0) v4f.g(parcel, readInt11, of0.CREATOR);
                            break;
                        case 16:
                            bArr2 = v4f.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = v4f.n(parcel, readInt11);
                            break;
                        default:
                            v4f.y(parcel, readInt11);
                            break;
                    }
                    qf0Var = qf0Var2;
                }
                v4f.m(parcel, z16);
                wf0 wf0Var = new wf0();
                wf0Var.a = i4;
                wf0Var.b = str6;
                wf0Var.F = bArr2;
                wf0Var.c = str32;
                wf0Var.d = i5;
                wf0Var.e = pointArr;
                wf0Var.G = z17;
                wf0Var.f = pf0Var;
                wf0Var.h = sf0Var;
                wf0Var.n = tf0Var;
                wf0Var.r = vf0Var;
                wf0Var.s = uf0Var;
                wf0Var.w = qf0Var;
                wf0Var.x = mf0Var;
                wf0Var.y = nf0Var;
                wf0Var.E = of0Var;
                return wf0Var;
            case 15:
                int z18 = v4f.z(parcel);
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
                            str5 = v4f.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = v4f.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = v4f.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = v4f.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = v4f.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = v4f.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = v4f.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = v4f.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = v4f.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = v4f.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = v4f.h(parcel, readInt12);
                            break;
                        default:
                            v4f.y(parcel, readInt12);
                            break;
                    }
                }
                v4f.m(parcel, z18);
                ggd ggdVar = new ggd();
                ggdVar.a = str5;
                ggdVar.b = str33;
                ggdVar.c = str34;
                ggdVar.d = str35;
                ggdVar.e = str36;
                ggdVar.f = str37;
                ggdVar.h = str38;
                ggdVar.n = str39;
                ggdVar.r = str40;
                ggdVar.s = z4;
                ggdVar.w = str41;
                return ggdVar;
            case 16:
                int z19 = v4f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        v4f.y(parcel, readInt13);
                    } else {
                        str4 = v4f.h(parcel, readInt13);
                    }
                }
                v4f.m(parcel, z19);
                return new lgd(str4);
            case 17:
                return new syd(parcel.readStrongBinder());
            case 18:
                int z20 = v4f.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = v4f.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = v4f.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = v4f.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        v4f.y(parcel, readInt14);
                    } else {
                        z21 = v4f.n(parcel, readInt14);
                    }
                }
                v4f.m(parcel, z20);
                return new bb4(str42, i6, j, z21);
            case 19:
                int z22 = v4f.z(parcel);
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
                            j2 = v4f.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = v4f.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = v4f.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = v4f.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = v4f.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = v4f.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = v4f.n(parcel, readInt15);
                            break;
                        default:
                            v4f.y(parcel, readInt15);
                            break;
                    }
                }
                v4f.m(parcel, z22);
                return new aa(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = v4f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        v4f.y(parcel, readInt16);
                    } else {
                        z3 = v4f.n(parcel, readInt16);
                    }
                }
                v4f.m(parcel, z26);
                return new uhc(z3);
            case 21:
                try {
                    return vhc.a(parcel.readString());
                } catch (qnd e5) {
                    knb.h(e5);
                    return null;
                }
            case 22:
                int z27 = v4f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        v4f.y(parcel, readInt17);
                    } else {
                        arrayList = v4f.l(parcel, readInt17, yic.CREATOR);
                    }
                }
                v4f.m(parcel, z27);
                return new xic(arrayList);
            case 23:
                int z28 = v4f.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = v4f.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        v4f.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        v4f.y(parcel, readInt18);
                    } else {
                        v4f.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                v4f.m(parcel, z28);
                return new yic(i3, s, s2);
            case 24:
                int z29 = v4f.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        zpdVar = (zpd) v4f.g(parcel, readInt19, zpd.CREATOR);
                    } else if (c10 == 3) {
                        i2 = v4f.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = v4f.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        v4f.y(parcel, readInt19);
                    } else {
                        i8 = v4f.u(parcel, readInt19);
                    }
                }
                v4f.m(parcel, z29);
                return new god(zpdVar, i2, i7, i8);
            case 25:
                int z30 = v4f.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = v4f.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = v4f.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        v4f.y(parcel, readInt20);
                    } else {
                        str45 = v4f.h(parcel, readInt20);
                    }
                }
                v4f.m(parcel, z30);
                return new zpd(str3, str44, str45);
            case 26:
                int z31 = v4f.z(parcel);
                boolean z32 = false;
                e53 e53Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = v4f.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = v4f.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = v4f.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        v4f.y(parcel, readInt21);
                    } else {
                        e53Var = (e53) v4f.g(parcel, readInt21, e53.CREATOR);
                    }
                }
                v4f.m(parcel, z31);
                return new c66(z2, str2, z32, e53Var);
            case 27:
                int z33 = v4f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        v4f.y(parcel, readInt22);
                    } else {
                        i = v4f.u(parcel, readInt22);
                    }
                }
                v4f.m(parcel, z33);
                return new crd(i);
            case 28:
                int z34 = v4f.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = v4f.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = v4f.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = v4f.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = v4f.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        v4f.y(parcel, readInt23);
                    } else {
                        str46 = v4f.h(parcel, readInt23);
                    }
                }
                v4f.m(parcel, z34);
                Pattern pattern = qe1.a;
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
                int z35 = v4f.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                jx6 jx6Var = null;
                ArrayList arrayList2 = null;
                rsb rsbVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                ejc ejcVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = v4f.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = v4f.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = v4f.h(parcel, readInt24);
                            break;
                        case 5:
                            jx6Var = (jx6) v4f.g(parcel, readInt24, jx6.CREATOR);
                            break;
                        case 6:
                            j5 = v4f.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = v4f.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            rsbVar = (rsb) v4f.g(parcel, readInt24, rsb.CREATOR);
                            break;
                        case '\t':
                            str51 = v4f.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = v4f.l(parcel, readInt24, aa.CREATOR);
                            break;
                        case 11:
                            arrayList4 = v4f.l(parcel, readInt24, z9.CREATOR);
                            break;
                        case '\f':
                            str52 = v4f.h(parcel, readInt24);
                            break;
                        case '\r':
                            ejcVar = (ejc) v4f.g(parcel, readInt24, ejc.CREATOR);
                            break;
                        case 14:
                            j6 = v4f.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = v4f.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = v4f.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = v4f.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = v4f.h(parcel, readInt24);
                            break;
                        default:
                            v4f.y(parcel, readInt24);
                            break;
                    }
                }
                v4f.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, jx6Var, j5, arrayList2, rsbVar, str51, arrayList3, arrayList4, str52, ejcVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new e53[i];
            case 1:
                return new l39[i];
            case 2:
                return new m39[i];
            case 3:
                return new ykd[i];
            case 4:
                return new eld[i];
            case 5:
                return new aj9[i];
            case 6:
                return new nld[i];
            case 7:
                return new tld[i];
            case 8:
                return new xzb[i];
            case 9:
                return new zzb[i];
            case 10:
                return new cz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new n74[i];
            case 13:
                return new dgd[i];
            case 14:
                return new wf0[i];
            case 15:
                return new ggd[i];
            case 16:
                return new lgd[i];
            case 17:
                return new syd[i];
            case 18:
                return new bb4[i];
            case 19:
                return new aa[i];
            case 20:
                return new uhc[i];
            case 21:
                return new vhc[i];
            case 22:
                return new xic[i];
            case 23:
                return new yic[i];
            case 24:
                return new god[i];
            case 25:
                return new zpd[i];
            case 26:
                return new c66[i];
            case 27:
                return new crd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
