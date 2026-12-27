// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y8g implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ y8g(byte b) {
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
        k2h[] k2hVarArr = null;
        rzf rzfVar = null;
        String str5 = null;
        String str6 = null;
        xof xofVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = r4h.z(parcel);
                while (parcel.dataPosition() < z3) {
                    r4h.y(parcel, parcel.readInt());
                }
                r4h.m(parcel, z3);
                return new t16();
            case 1:
                int z4 = r4h.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                gh0 gh0Var = null;
                gh0 gh0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = r4h.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = r4h.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = r4h.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = r4h.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = r4h.h(parcel, readInt);
                            break;
                        case 7:
                            gh0Var = (gh0) r4h.g(parcel, readInt, gh0.CREATOR);
                            break;
                        case '\b':
                            gh0Var2 = (gh0) r4h.g(parcel, readInt, gh0.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt);
                            break;
                    }
                }
                r4h.m(parcel, z4);
                hh0 hh0Var = new hh0();
                hh0Var.a = str;
                hh0Var.b = str13;
                hh0Var.c = str14;
                hh0Var.d = str15;
                hh0Var.e = str16;
                hh0Var.f = gh0Var;
                hh0Var.h = gh0Var2;
                return hh0Var;
            case 2:
                int z5 = r4h.z(parcel);
                boolean z6 = true;
                ilh ilhVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                he4[] he4VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            ilhVar = (ilh) r4h.g(parcel, readInt2, ilh.CREATOR);
                            break;
                        case 3:
                            bArr2 = r4h.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = r4h.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = r4h.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = r4h.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = r4h.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = r4h.n(parcel, readInt2);
                            break;
                        case '\t':
                            he4VarArr = (he4[]) r4h.k(parcel, readInt2, he4.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt2);
                            break;
                    }
                }
                r4h.m(parcel, z5);
                return new u3g(ilhVar, bArr2, iArr, strArr, iArr2, bArr3, z6, he4VarArr);
            case 3:
                int z7 = r4h.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = r4h.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = r4h.h(parcel, readInt3);
                    } else if (c != 4) {
                        r4h.y(parcel, readInt3);
                    } else {
                        arrayList3 = r4h.l(parcel, readInt3, rb6.CREATOR);
                    }
                }
                r4h.m(parcel, z7);
                sb6 sb6Var = new sb6();
                sb6Var.a = str12;
                sb6Var.b = str17;
                sb6Var.c = arrayList3;
                return sb6Var;
            case 4:
                int z8 = r4h.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = r4h.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = r4h.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        r4h.y(parcel, readInt4);
                    } else {
                        i15 = r4h.u(parcel, readInt4);
                    }
                }
                r4h.m(parcel, z8);
                return new ewg(str11, i, i15);
            case 5:
                int z9 = r4h.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = r4h.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = r4h.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = r4h.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        r4h.y(parcel, readInt5);
                    } else {
                        str18 = r4h.h(parcel, readInt5);
                    }
                }
                r4h.m(parcel, z9);
                return new ofg(i14, str10, str18, bArr4);
            case 6:
                int z10 = r4h.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = r4h.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        r4h.y(parcel, readInt6);
                    } else {
                        d2 = r4h.q(parcel, readInt6);
                    }
                }
                r4h.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = r4h.z(parcel);
                while (parcel.dataPosition() < z11) {
                    r4h.y(parcel, parcel.readInt());
                }
                r4h.m(parcel, z11);
                return new u16();
            case 8:
                int z12 = r4h.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        r4h.y(parcel, readInt7);
                    } else {
                        str9 = r4h.h(parcel, readInt7);
                    }
                }
                r4h.m(parcel, z12);
                return new z8g(str9);
            case 9:
                int z13 = r4h.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = r4h.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = r4h.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = r4h.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        r4h.y(parcel, readInt8);
                    } else {
                        str20 = r4h.h(parcel, readInt8);
                    }
                }
                r4h.m(parcel, z13);
                kh0 kh0Var = new kh0();
                kh0Var.a = i13;
                kh0Var.b = str8;
                kh0Var.c = str19;
                kh0Var.d = str20;
                return kh0Var;
            case 10:
                int z14 = r4h.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = r4h.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = r4h.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = r4h.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        r4h.y(parcel, readInt9);
                    } else {
                        i16 = r4h.u(parcel, readInt9);
                    }
                }
                r4h.m(parcel, z14);
                ag1 ag1Var = new ag1();
                ag1Var.a = arrayList2;
                ag1Var.b = z15;
                ag1Var.c = z2;
                ag1Var.d = i16;
                return ag1Var;
            case 11:
                int z16 = r4h.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        r4h.y(parcel, readInt10);
                    } else {
                        i12 = r4h.u(parcel, readInt10);
                    }
                }
                r4h.m(parcel, z16);
                return new b9g(i12);
            case 12:
                int z17 = r4h.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = r4h.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        r4h.y(parcel, readInt11);
                    } else {
                        bArr6 = r4h.b(parcel, readInt11);
                    }
                }
                r4h.m(parcel, z17);
                return new e9g(bArr5 == null ? null : vkg.o(bArr5.length, bArr5), bArr6 != null ? vkg.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = r4h.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = r4h.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = r4h.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = r4h.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        r4h.y(parcel, readInt12);
                    } else {
                        z19 = r4h.n(parcel, readInt12);
                    }
                }
                r4h.m(parcel, z18);
                return new fjg(i11, str7, str21, z19);
            case 14:
                int z20 = r4h.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = r4h.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        r4h.y(parcel, readInt13);
                    } else {
                        xofVar = (xof) r4h.g(parcel, readInt13, xof.CREATOR);
                    }
                }
                r4h.m(parcel, z20);
                return new rjg(i10, xofVar);
            case 15:
                int z21 = r4h.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = r4h.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = r4h.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        r4h.y(parcel, readInt14);
                    } else {
                        j = r4h.w(parcel, readInt14);
                    }
                }
                r4h.m(parcel, z21);
                return new bkg(j, str6, str22);
            case 16:
                int z22 = r4h.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = r4h.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        r4h.y(parcel, readInt15);
                    } else {
                        str5 = r4h.h(parcel, readInt15);
                    }
                }
                r4h.m(parcel, z22);
                return new pkg(i9, str5);
            case 17:
                int z23 = r4h.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = r4h.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        r4h.y(parcel, readInt16);
                    } else {
                        rzfVar = (rzf) r4h.g(parcel, readInt16, rzf.CREATOR);
                    }
                }
                r4h.m(parcel, z23);
                return new blg(i8, rzfVar);
            case 18:
                int z24 = r4h.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        r4h.y(parcel, readInt17);
                    } else {
                        i7 = r4h.u(parcel, readInt17);
                    }
                }
                r4h.m(parcel, z24);
                return new zlg(i7);
            case 19:
                int z25 = r4h.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        k2hVarArr = (k2h[]) r4h.k(parcel, readInt18, k2h.CREATOR);
                    } else if (c13 == 2) {
                        str23 = r4h.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = r4h.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        r4h.y(parcel, readInt18);
                    } else {
                        account = (Account) r4h.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                r4h.m(parcel, z25);
                return new cgg(k2hVarArr, str23, z, account);
            case 20:
                int z26 = r4h.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        r4h.y(parcel, readInt19);
                    } else {
                        status = (Status) r4h.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                r4h.m(parcel, z26);
                return new dgg(status);
            case 21:
                int z27 = r4h.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = r4h.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = r4h.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        r4h.y(parcel, readInt20);
                    } else {
                        i18 = r4h.u(parcel, readInt20);
                    }
                }
                r4h.m(parcel, z27);
                return new ky5(i6, i17, i18);
            case 22:
                int z28 = r4h.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        r4h.y(parcel, readInt21);
                    } else {
                        str4 = r4h.h(parcel, readInt21);
                    }
                }
                r4h.m(parcel, z28);
                return new px6(str4);
            case 23:
                int z29 = r4h.z(parcel);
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
                            str24 = r4h.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = r4h.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = r4h.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = r4h.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = r4h.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = r4h.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = r4h.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = r4h.c(parcel, readInt22);
                            break;
                        default:
                            r4h.y(parcel, readInt22);
                            break;
                    }
                }
                r4h.m(parcel, z29);
                return new he4(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = r4h.z(parcel);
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
                            str3 = r4h.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = r4h.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = r4h.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = r4h.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = r4h.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = r4h.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = r4h.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = r4h.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = r4h.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = r4h.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = r4h.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = r4h.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = r4h.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = r4h.h(parcel, readInt23);
                            break;
                        default:
                            r4h.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                r4h.m(parcel, z30);
                jh0 jh0Var = new jh0();
                jh0Var.a = str3;
                jh0Var.b = str26;
                jh0Var.c = str27;
                jh0Var.d = str28;
                jh0Var.e = str29;
                jh0Var.f = str30;
                jh0Var.h = str31;
                jh0Var.n = str32;
                jh0Var.r = str33;
                jh0Var.s = str34;
                jh0Var.w = str35;
                jh0Var.x = str36;
                jh0Var.y = str37;
                jh0Var.H = str25;
                return jh0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = r4h.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = r4h.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = r4h.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        r4h.y(parcel, readInt24);
                    } else {
                        bArr = r4h.b(parcel, readInt24);
                    }
                }
                r4h.m(parcel, z31);
                return new xmg(i5, i19, bArr);
            case 27:
                int z32 = r4h.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = r4h.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        r4h.y(parcel, readInt25);
                    } else {
                        i20 = r4h.u(parcel, readInt25);
                    }
                }
                r4h.m(parcel, z32);
                return new jng(i4, i20);
            case 28:
                int z33 = r4h.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = r4h.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = r4h.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        r4h.y(parcel, readInt26);
                    } else {
                        arrayList = r4h.l(parcel, readInt26, bkg.CREATOR);
                    }
                }
                r4h.m(parcel, z33);
                return new bog(i3, j, arrayList);
            default:
                int z34 = r4h.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = r4h.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = r4h.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = r4h.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        r4h.y(parcel, readInt27);
                    } else {
                        i2 = r4h.u(parcel, readInt27);
                    }
                }
                r4h.m(parcel, z34);
                return new img(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new t16[i];
            case 1:
                return new hh0[i];
            case 2:
                return new u3g[i];
            case 3:
                return new sb6[i];
            case 4:
                return new ewg[i];
            case 5:
                return new ofg[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new u16[i];
            case 8:
                return new z8g[i];
            case 9:
                return new kh0[i];
            case 10:
                return new ag1[i];
            case 11:
                return new b9g[i];
            case 12:
                return new e9g[i];
            case 13:
                return new fjg[i];
            case 14:
                return new rjg[i];
            case 15:
                return new bkg[i];
            case 16:
                return new pkg[i];
            case 17:
                return new blg[i];
            case 18:
                return new zlg[i];
            case 19:
                return new cgg[i];
            case 20:
                return new dgg[i];
            case 21:
                return new ky5[i];
            case 22:
                return new px6[i];
            case 23:
                return new he4[i];
            case 24:
                return new jh0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new xmg[i];
            case 27:
                return new jng[i];
            case 28:
                return new bog[i];
            default:
                return new img[i];
        }
    }
}
