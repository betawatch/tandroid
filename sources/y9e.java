// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class y9e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ y9e(byte b) {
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
        m3f[] m3fVarArr = null;
        s0e s0eVar = null;
        String str5 = null;
        String str6 = null;
        ypd ypdVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = u4f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    u4f.y(parcel, parcel.readInt());
                }
                u4f.m(parcel, z3);
                return new kt5();
            case 1:
                int z4 = u4f.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                mf0 mf0Var = null;
                mf0 mf0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = u4f.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = u4f.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = u4f.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = u4f.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = u4f.h(parcel, readInt);
                            break;
                        case 7:
                            mf0Var = (mf0) u4f.g(parcel, readInt, mf0.CREATOR);
                            break;
                        case '\b':
                            mf0Var2 = (mf0) u4f.g(parcel, readInt, mf0.CREATOR);
                            break;
                        default:
                            u4f.y(parcel, readInt);
                            break;
                    }
                }
                u4f.m(parcel, z4);
                nf0 nf0Var = new nf0();
                nf0Var.a = str;
                nf0Var.b = str13;
                nf0Var.c = str14;
                nf0Var.d = str15;
                nf0Var.e = str16;
                nf0Var.f = mf0Var;
                nf0Var.h = mf0Var2;
                return nf0Var;
            case 2:
                int z5 = u4f.z(parcel);
                boolean z6 = true;
                mmf mmfVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                i94[] i94VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            mmfVar = (mmf) u4f.g(parcel, readInt2, mmf.CREATOR);
                            break;
                        case 3:
                            bArr2 = u4f.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = u4f.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = u4f.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = u4f.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = u4f.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = u4f.n(parcel, readInt2);
                            break;
                        case '\t':
                            i94VarArr = (i94[]) u4f.k(parcel, readInt2, i94.CREATOR);
                            break;
                        default:
                            u4f.y(parcel, readInt2);
                            break;
                    }
                }
                u4f.m(parcel, z5);
                return new u4e(mmfVar, bArr2, iArr, strArr, iArr2, bArr3, z6, i94VarArr);
            case 3:
                int z7 = u4f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = u4f.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = u4f.h(parcel, readInt3);
                    } else if (c != 4) {
                        u4f.y(parcel, readInt3);
                    } else {
                        arrayList3 = u4f.l(parcel, readInt3, w26.CREATOR);
                    }
                }
                u4f.m(parcel, z7);
                x26 x26Var = new x26();
                x26Var.a = str12;
                x26Var.b = str17;
                x26Var.c = arrayList3;
                return x26Var;
            case 4:
                int z8 = u4f.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = u4f.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = u4f.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        u4f.y(parcel, readInt4);
                    } else {
                        i15 = u4f.u(parcel, readInt4);
                    }
                }
                u4f.m(parcel, z8);
                return new gxe(str11, i, i15);
            case 5:
                int z9 = u4f.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = u4f.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = u4f.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = u4f.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        u4f.y(parcel, readInt5);
                    } else {
                        str18 = u4f.h(parcel, readInt5);
                    }
                }
                u4f.m(parcel, z9);
                return new pge(i14, str10, str18, bArr4);
            case 6:
                int z10 = u4f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = u4f.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        u4f.y(parcel, readInt6);
                    } else {
                        d2 = u4f.q(parcel, readInt6);
                    }
                }
                u4f.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = u4f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    u4f.y(parcel, parcel.readInt());
                }
                u4f.m(parcel, z11);
                return new lt5();
            case 8:
                int z12 = u4f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        u4f.y(parcel, readInt7);
                    } else {
                        str9 = u4f.h(parcel, readInt7);
                    }
                }
                u4f.m(parcel, z12);
                return new z9e(str9);
            case 9:
                int z13 = u4f.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = u4f.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = u4f.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = u4f.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        u4f.y(parcel, readInt8);
                    } else {
                        str20 = u4f.h(parcel, readInt8);
                    }
                }
                u4f.m(parcel, z13);
                qf0 qf0Var = new qf0();
                qf0Var.a = i13;
                qf0Var.b = str8;
                qf0Var.c = str19;
                qf0Var.d = str20;
                return qf0Var;
            case 10:
                int z14 = u4f.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = u4f.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = u4f.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = u4f.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        u4f.y(parcel, readInt9);
                    } else {
                        i16 = u4f.u(parcel, readInt9);
                    }
                }
                u4f.m(parcel, z14);
                de1 de1Var = new de1();
                de1Var.a = arrayList2;
                de1Var.b = z15;
                de1Var.c = z2;
                de1Var.d = i16;
                return de1Var;
            case 11:
                int z16 = u4f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        u4f.y(parcel, readInt10);
                    } else {
                        i12 = u4f.u(parcel, readInt10);
                    }
                }
                u4f.m(parcel, z16);
                return new bae(i12);
            case 12:
                int z17 = u4f.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = u4f.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        u4f.y(parcel, readInt11);
                    } else {
                        bArr6 = u4f.b(parcel, readInt11);
                    }
                }
                u4f.m(parcel, z17);
                return new eae(bArr5 == null ? null : xle.o(bArr5.length, bArr5), bArr6 != null ? xle.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = u4f.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = u4f.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = u4f.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = u4f.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        u4f.y(parcel, readInt12);
                    } else {
                        z19 = u4f.n(parcel, readInt12);
                    }
                }
                u4f.m(parcel, z18);
                return new hke(i11, str7, str21, z19);
            case 14:
                int z20 = u4f.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = u4f.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        u4f.y(parcel, readInt13);
                    } else {
                        ypdVar = (ypd) u4f.g(parcel, readInt13, ypd.CREATOR);
                    }
                }
                u4f.m(parcel, z20);
                return new tke(i10, ypdVar);
            case 15:
                int z21 = u4f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = u4f.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = u4f.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        u4f.y(parcel, readInt14);
                    } else {
                        j = u4f.w(parcel, readInt14);
                    }
                }
                u4f.m(parcel, z21);
                return new dle(j, str6, str22);
            case 16:
                int z22 = u4f.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = u4f.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        u4f.y(parcel, readInt15);
                    } else {
                        str5 = u4f.h(parcel, readInt15);
                    }
                }
                u4f.m(parcel, z22);
                return new rle(i9, str5);
            case 17:
                int z23 = u4f.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = u4f.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        u4f.y(parcel, readInt16);
                    } else {
                        s0eVar = (s0e) u4f.g(parcel, readInt16, s0e.CREATOR);
                    }
                }
                u4f.m(parcel, z23);
                return new dme(i8, s0eVar);
            case 18:
                int z24 = u4f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        u4f.y(parcel, readInt17);
                    } else {
                        i7 = u4f.u(parcel, readInt17);
                    }
                }
                u4f.m(parcel, z24);
                return new bne(i7);
            case 19:
                int z25 = u4f.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        m3fVarArr = (m3f[]) u4f.k(parcel, readInt18, m3f.CREATOR);
                    } else if (c13 == 2) {
                        str23 = u4f.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = u4f.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        u4f.y(parcel, readInt18);
                    } else {
                        account = (Account) u4f.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                u4f.m(parcel, z25);
                return new dhe(m3fVarArr, str23, z, account);
            case 20:
                int z26 = u4f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        u4f.y(parcel, readInt19);
                    } else {
                        status = (Status) u4f.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                u4f.m(parcel, z26);
                return new ehe(status);
            case 21:
                int z27 = u4f.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = u4f.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = u4f.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        u4f.y(parcel, readInt20);
                    } else {
                        i18 = u4f.u(parcel, readInt20);
                    }
                }
                u4f.m(parcel, z27);
                return new cq5(i6, i17, i18);
            case 22:
                int z28 = u4f.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        u4f.y(parcel, readInt21);
                    } else {
                        str4 = u4f.h(parcel, readInt21);
                    }
                }
                u4f.m(parcel, z28);
                return new lo6(str4);
            case 23:
                int z29 = u4f.z(parcel);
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
                            str24 = u4f.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = u4f.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = u4f.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = u4f.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = u4f.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = u4f.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = u4f.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = u4f.c(parcel, readInt22);
                            break;
                        default:
                            u4f.y(parcel, readInt22);
                            break;
                    }
                }
                u4f.m(parcel, z29);
                return new i94(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = u4f.z(parcel);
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
                            str3 = u4f.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = u4f.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = u4f.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = u4f.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = u4f.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = u4f.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = u4f.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = u4f.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = u4f.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = u4f.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = u4f.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = u4f.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = u4f.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = u4f.h(parcel, readInt23);
                            break;
                        default:
                            u4f.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                u4f.m(parcel, z30);
                pf0 pf0Var = new pf0();
                pf0Var.a = str3;
                pf0Var.b = str26;
                pf0Var.c = str27;
                pf0Var.d = str28;
                pf0Var.e = str29;
                pf0Var.f = str30;
                pf0Var.h = str31;
                pf0Var.n = str32;
                pf0Var.r = str33;
                pf0Var.s = str34;
                pf0Var.w = str35;
                pf0Var.x = str36;
                pf0Var.y = str37;
                pf0Var.E = str25;
                return pf0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = u4f.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = u4f.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = u4f.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        u4f.y(parcel, readInt24);
                    } else {
                        bArr = u4f.b(parcel, readInt24);
                    }
                }
                u4f.m(parcel, z31);
                return new zne(i5, i19, bArr);
            case 27:
                int z32 = u4f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = u4f.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        u4f.y(parcel, readInt25);
                    } else {
                        i20 = u4f.u(parcel, readInt25);
                    }
                }
                u4f.m(parcel, z32);
                return new loe(i4, i20);
            case 28:
                int z33 = u4f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = u4f.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = u4f.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        u4f.y(parcel, readInt26);
                    } else {
                        arrayList = u4f.l(parcel, readInt26, dle.CREATOR);
                    }
                }
                u4f.m(parcel, z33);
                return new dpe(i3, j, arrayList);
            default:
                int z34 = u4f.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = u4f.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = u4f.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = u4f.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        u4f.y(parcel, readInt27);
                    } else {
                        i2 = u4f.u(parcel, readInt27);
                    }
                }
                u4f.m(parcel, z34);
                return new kne(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new kt5[i];
            case 1:
                return new nf0[i];
            case 2:
                return new u4e[i];
            case 3:
                return new x26[i];
            case 4:
                return new gxe[i];
            case 5:
                return new pge[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new lt5[i];
            case 8:
                return new z9e[i];
            case 9:
                return new qf0[i];
            case 10:
                return new de1[i];
            case 11:
                return new bae[i];
            case 12:
                return new eae[i];
            case 13:
                return new hke[i];
            case 14:
                return new tke[i];
            case 15:
                return new dle[i];
            case 16:
                return new rle[i];
            case 17:
                return new dme[i];
            case 18:
                return new bne[i];
            case 19:
                return new dhe[i];
            case 20:
                return new ehe[i];
            case 21:
                return new cq5[i];
            case 22:
                return new lo6[i];
            case 23:
                return new i94[i];
            case 24:
                return new pf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new zne[i];
            case 27:
                return new loe[i];
            case 28:
                return new dpe[i];
            default:
                return new kne[i];
        }
    }
}
