// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xpe implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ xpe(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long j = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        boolean z2 = false;
        int i13 = 0;
        int i14 = 0;
        String str = null;
        String str2 = null;
        ArrayList arrayList = null;
        byte[] bArr = null;
        String str3 = null;
        String str4 = null;
        Status status = null;
        kjf[] kjfVarArr = null;
        rge rgeVar = null;
        String str5 = null;
        String str6 = null;
        w5e w5eVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = llf.z(parcel);
                while (parcel.dataPosition() < z3) {
                    llf.y(parcel, parcel.readInt());
                }
                llf.m(parcel, z3);
                return new z16();
            case 1:
                int z4 = llf.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                jh0 jh0Var = null;
                jh0 jh0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = llf.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = llf.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = llf.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = llf.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = llf.h(parcel, readInt);
                            break;
                        case 7:
                            jh0Var = (jh0) llf.g(parcel, readInt, jh0.CREATOR);
                            break;
                        case '\b':
                            jh0Var2 = (jh0) llf.g(parcel, readInt, jh0.CREATOR);
                            break;
                        default:
                            llf.y(parcel, readInt);
                            break;
                    }
                }
                llf.m(parcel, z4);
                kh0 kh0Var = new kh0();
                kh0Var.a = str;
                kh0Var.b = str13;
                kh0Var.c = str14;
                kh0Var.d = str15;
                kh0Var.e = str16;
                kh0Var.f = jh0Var;
                kh0Var.h = jh0Var2;
                return kh0Var;
            case 2:
                int z5 = llf.z(parcel);
                boolean z6 = true;
                i2g i2gVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                ne4[] ne4VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            i2gVar = (i2g) llf.g(parcel, readInt2, i2g.CREATOR);
                            break;
                        case 3:
                            bArr2 = llf.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = llf.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = llf.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = llf.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = llf.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = llf.n(parcel, readInt2);
                            break;
                        case '\t':
                            ne4VarArr = (ne4[]) llf.k(parcel, readInt2, ne4.CREATOR);
                            break;
                        default:
                            llf.y(parcel, readInt2);
                            break;
                    }
                }
                llf.m(parcel, z5);
                return new uke(i2gVar, bArr2, iArr, strArr, iArr2, bArr3, z6, ne4VarArr);
            case 3:
                int z7 = llf.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = llf.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = llf.h(parcel, readInt3);
                    } else if (c != 4) {
                        llf.y(parcel, readInt3);
                    } else {
                        arrayList3 = llf.l(parcel, readInt3, yb6.CREATOR);
                    }
                }
                llf.m(parcel, z7);
                zb6 zb6Var = new zb6();
                zb6Var.a = str12;
                zb6Var.b = str17;
                zb6Var.c = arrayList3;
                return zb6Var;
            case 4:
                int z8 = llf.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = llf.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = llf.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        llf.y(parcel, readInt4);
                    } else {
                        i15 = llf.u(parcel, readInt4);
                    }
                }
                llf.m(parcel, z8);
                return new edf(str11, i, i15);
            case 5:
                int z9 = llf.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = llf.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = llf.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = llf.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        llf.y(parcel, readInt5);
                    } else {
                        str18 = llf.h(parcel, readInt5);
                    }
                }
                llf.m(parcel, z9);
                return new owe(i14, str10, str18, bArr4);
            case 6:
                int z10 = llf.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = llf.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        llf.y(parcel, readInt6);
                    } else {
                        d2 = llf.q(parcel, readInt6);
                    }
                }
                llf.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = llf.z(parcel);
                while (parcel.dataPosition() < z11) {
                    llf.y(parcel, parcel.readInt());
                }
                llf.m(parcel, z11);
                return new a26();
            case 8:
                int z12 = llf.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        llf.y(parcel, readInt7);
                    } else {
                        str9 = llf.h(parcel, readInt7);
                    }
                }
                llf.m(parcel, z12);
                return new ype(str9);
            case 9:
                int z13 = llf.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = llf.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = llf.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = llf.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        llf.y(parcel, readInt8);
                    } else {
                        str20 = llf.h(parcel, readInt8);
                    }
                }
                llf.m(parcel, z13);
                nh0 nh0Var = new nh0();
                nh0Var.a = i13;
                nh0Var.b = str8;
                nh0Var.c = str19;
                nh0Var.d = str20;
                return nh0Var;
            case 10:
                int z14 = llf.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = llf.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = llf.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = llf.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        llf.y(parcel, readInt9);
                    } else {
                        i16 = llf.u(parcel, readInt9);
                    }
                }
                llf.m(parcel, z14);
                fg1 fg1Var = new fg1();
                fg1Var.a = arrayList2;
                fg1Var.b = z15;
                fg1Var.c = z2;
                fg1Var.d = i16;
                return fg1Var;
            case 11:
                int z16 = llf.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        llf.y(parcel, readInt10);
                    } else {
                        i12 = llf.u(parcel, readInt10);
                    }
                }
                llf.m(parcel, z16);
                return new aqe(i12);
            case 12:
                int z17 = llf.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = llf.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        llf.y(parcel, readInt11);
                    } else {
                        bArr6 = llf.b(parcel, readInt11);
                    }
                }
                llf.m(parcel, z17);
                return new dqe(bArr5 == null ? null : v1f.o(bArr5.length, bArr5), bArr6 != null ? v1f.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = llf.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = llf.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = llf.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = llf.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        llf.y(parcel, readInt12);
                    } else {
                        z19 = llf.n(parcel, readInt12);
                    }
                }
                llf.m(parcel, z18);
                return new f0f(i11, str7, str21, z19);
            case 14:
                int z20 = llf.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = llf.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        llf.y(parcel, readInt13);
                    } else {
                        w5eVar = (w5e) llf.g(parcel, readInt13, w5e.CREATOR);
                    }
                }
                llf.m(parcel, z20);
                return new r0f(i10, w5eVar);
            case 15:
                int z21 = llf.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = llf.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = llf.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        llf.y(parcel, readInt14);
                    } else {
                        j = llf.w(parcel, readInt14);
                    }
                }
                llf.m(parcel, z21);
                return new b1f(j, str6, str22);
            case 16:
                int z22 = llf.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = llf.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        llf.y(parcel, readInt15);
                    } else {
                        str5 = llf.h(parcel, readInt15);
                    }
                }
                llf.m(parcel, z22);
                return new p1f(i9, str5);
            case 17:
                int z23 = llf.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = llf.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        llf.y(parcel, readInt16);
                    } else {
                        rgeVar = (rge) llf.g(parcel, readInt16, rge.CREATOR);
                    }
                }
                llf.m(parcel, z23);
                return new b2f(i8, rgeVar);
            case 18:
                int z24 = llf.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        llf.y(parcel, readInt17);
                    } else {
                        i7 = llf.u(parcel, readInt17);
                    }
                }
                llf.m(parcel, z24);
                return new z2f(i7);
            case 19:
                int z25 = llf.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        kjfVarArr = (kjf[]) llf.k(parcel, readInt18, kjf.CREATOR);
                    } else if (c13 == 2) {
                        str23 = llf.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = llf.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        llf.y(parcel, readInt18);
                    } else {
                        account = (Account) llf.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                llf.m(parcel, z25);
                return new cxe(kjfVarArr, str23, z, account);
            case 20:
                int z26 = llf.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        llf.y(parcel, readInt19);
                    } else {
                        status = (Status) llf.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                llf.m(parcel, z26);
                return new dxe(status);
            case 21:
                int z27 = llf.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = llf.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = llf.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        llf.y(parcel, readInt20);
                    } else {
                        i18 = llf.u(parcel, readInt20);
                    }
                }
                llf.m(parcel, z27);
                return new ry5(i6, i17, i18);
            case 22:
                int z28 = llf.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        llf.y(parcel, readInt21);
                    } else {
                        str4 = llf.h(parcel, readInt21);
                    }
                }
                llf.m(parcel, z28);
                return new vx6(str4);
            case 23:
                int z29 = llf.z(parcel);
                String str24 = null;
                byte[] bArr7 = null;
                byte[][] bArr8 = null;
                byte[][] bArr9 = null;
                byte[][] bArr10 = null;
                byte[][] bArr11 = null;
                int[] iArr3 = null;
                byte[][] bArr12 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 2:
                            str24 = llf.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = llf.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = llf.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = llf.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = llf.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = llf.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = llf.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = llf.c(parcel, readInt22);
                            break;
                        default:
                            llf.y(parcel, readInt22);
                            break;
                    }
                }
                llf.m(parcel, z29);
                return new ne4(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = llf.z(parcel);
                String str25 = null;
                String str26 = null;
                String str27 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                String str37 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    String str38 = str37;
                    switch ((char) readInt23) {
                        case 2:
                            str3 = llf.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = llf.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = llf.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = llf.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = llf.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = llf.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = llf.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = llf.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = llf.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = llf.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = llf.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = llf.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = llf.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = llf.h(parcel, readInt23);
                            break;
                        default:
                            llf.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                llf.m(parcel, z30);
                mh0 mh0Var = new mh0();
                mh0Var.a = str3;
                mh0Var.b = str26;
                mh0Var.c = str27;
                mh0Var.d = str28;
                mh0Var.e = str29;
                mh0Var.f = str30;
                mh0Var.h = str31;
                mh0Var.n = str32;
                mh0Var.r = str33;
                mh0Var.s = str34;
                mh0Var.w = str35;
                mh0Var.x = str36;
                mh0Var.y = str37;
                mh0Var.H = str25;
                return mh0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = llf.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = llf.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = llf.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        llf.y(parcel, readInt24);
                    } else {
                        bArr = llf.b(parcel, readInt24);
                    }
                }
                llf.m(parcel, z31);
                return new x3f(i5, i19, bArr);
            case 27:
                int z32 = llf.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = llf.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        llf.y(parcel, readInt25);
                    } else {
                        i20 = llf.u(parcel, readInt25);
                    }
                }
                llf.m(parcel, z32);
                return new j4f(i4, i20);
            case 28:
                int z33 = llf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = llf.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = llf.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        llf.y(parcel, readInt26);
                    } else {
                        arrayList = llf.l(parcel, readInt26, b1f.CREATOR);
                    }
                }
                llf.m(parcel, z33);
                return new b5f(i3, j, arrayList);
            default:
                int z34 = llf.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = llf.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = llf.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = llf.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        llf.y(parcel, readInt27);
                    } else {
                        i2 = llf.u(parcel, readInt27);
                    }
                }
                llf.m(parcel, z34);
                return new i3f(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new z16[i];
            case 1:
                return new kh0[i];
            case 2:
                return new uke[i];
            case 3:
                return new zb6[i];
            case 4:
                return new edf[i];
            case 5:
                return new owe[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new a26[i];
            case 8:
                return new ype[i];
            case 9:
                return new nh0[i];
            case 10:
                return new fg1[i];
            case 11:
                return new aqe[i];
            case 12:
                return new dqe[i];
            case 13:
                return new f0f[i];
            case 14:
                return new r0f[i];
            case 15:
                return new b1f[i];
            case 16:
                return new p1f[i];
            case 17:
                return new b2f[i];
            case 18:
                return new z2f[i];
            case 19:
                return new cxe[i];
            case 20:
                return new dxe[i];
            case 21:
                return new ry5[i];
            case 22:
                return new vx6[i];
            case 23:
                return new ne4[i];
            case 24:
                return new mh0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new x3f[i];
            case 27:
                return new j4f[i];
            case 28:
                return new b5f[i];
            default:
                return new i3f[i];
        }
    }
}
