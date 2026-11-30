// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class w7e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ w7e(byte b) {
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
        m1f[] m1fVarArr = null;
        qyd qydVar = null;
        String str5 = null;
        String str6 = null;
        und undVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = t2f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    t2f.y(parcel, parcel.readInt());
                }
                t2f.m(parcel, z3);
                return new sr5();
            case 1:
                int z4 = t2f.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                oe0 oe0Var = null;
                oe0 oe0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = t2f.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = t2f.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = t2f.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = t2f.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = t2f.h(parcel, readInt);
                            break;
                        case 7:
                            oe0Var = (oe0) t2f.g(parcel, readInt, oe0.CREATOR);
                            break;
                        case '\b':
                            oe0Var2 = (oe0) t2f.g(parcel, readInt, oe0.CREATOR);
                            break;
                        default:
                            t2f.y(parcel, readInt);
                            break;
                    }
                }
                t2f.m(parcel, z4);
                pe0 pe0Var = new pe0();
                pe0Var.a = str;
                pe0Var.b = str13;
                pe0Var.c = str14;
                pe0Var.d = str15;
                pe0Var.e = str16;
                pe0Var.f = oe0Var;
                pe0Var.h = oe0Var2;
                return pe0Var;
            case 2:
                int z5 = t2f.z(parcel);
                boolean z6 = true;
                kkf kkfVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                r74[] r74VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            kkfVar = (kkf) t2f.g(parcel, readInt2, kkf.CREATOR);
                            break;
                        case 3:
                            bArr2 = t2f.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = t2f.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = t2f.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = t2f.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = t2f.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = t2f.n(parcel, readInt2);
                            break;
                        case '\t':
                            r74VarArr = (r74[]) t2f.k(parcel, readInt2, r74.CREATOR);
                            break;
                        default:
                            t2f.y(parcel, readInt2);
                            break;
                    }
                }
                t2f.m(parcel, z5);
                return new s2e(kkfVar, bArr2, iArr, strArr, iArr2, bArr3, z6, r74VarArr);
            case 3:
                int z7 = t2f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = t2f.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = t2f.h(parcel, readInt3);
                    } else if (c != 4) {
                        t2f.y(parcel, readInt3);
                    } else {
                        arrayList3 = t2f.l(parcel, readInt3, d16.CREATOR);
                    }
                }
                t2f.m(parcel, z7);
                e16 e16Var = new e16();
                e16Var.a = str12;
                e16Var.b = str17;
                e16Var.c = arrayList3;
                return e16Var;
            case 4:
                int z8 = t2f.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = t2f.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = t2f.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        t2f.y(parcel, readInt4);
                    } else {
                        i15 = t2f.u(parcel, readInt4);
                    }
                }
                t2f.m(parcel, z8);
                return new gve(str11, i, i15);
            case 5:
                int z9 = t2f.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = t2f.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = t2f.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = t2f.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        t2f.y(parcel, readInt5);
                    } else {
                        str18 = t2f.h(parcel, readInt5);
                    }
                }
                t2f.m(parcel, z9);
                return new oee(i14, str10, str18, bArr4);
            case 6:
                int z10 = t2f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = t2f.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        t2f.y(parcel, readInt6);
                    } else {
                        d2 = t2f.q(parcel, readInt6);
                    }
                }
                t2f.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = t2f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    t2f.y(parcel, parcel.readInt());
                }
                t2f.m(parcel, z11);
                return new tr5();
            case 8:
                int z12 = t2f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        t2f.y(parcel, readInt7);
                    } else {
                        str9 = t2f.h(parcel, readInt7);
                    }
                }
                t2f.m(parcel, z12);
                return new x7e(str9);
            case 9:
                int z13 = t2f.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = t2f.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = t2f.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = t2f.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        t2f.y(parcel, readInt8);
                    } else {
                        str20 = t2f.h(parcel, readInt8);
                    }
                }
                t2f.m(parcel, z13);
                se0 se0Var = new se0();
                se0Var.a = i13;
                se0Var.b = str8;
                se0Var.c = str19;
                se0Var.d = str20;
                return se0Var;
            case 10:
                int z14 = t2f.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = t2f.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = t2f.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = t2f.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        t2f.y(parcel, readInt9);
                    } else {
                        i16 = t2f.u(parcel, readInt9);
                    }
                }
                t2f.m(parcel, z14);
                ed1 ed1Var = new ed1();
                ed1Var.a = arrayList2;
                ed1Var.b = z15;
                ed1Var.c = z2;
                ed1Var.d = i16;
                return ed1Var;
            case 11:
                int z16 = t2f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        t2f.y(parcel, readInt10);
                    } else {
                        i12 = t2f.u(parcel, readInt10);
                    }
                }
                t2f.m(parcel, z16);
                return new z7e(i12);
            case 12:
                int z17 = t2f.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = t2f.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        t2f.y(parcel, readInt11);
                    } else {
                        bArr6 = t2f.b(parcel, readInt11);
                    }
                }
                t2f.m(parcel, z17);
                return new d8e(bArr5 == null ? null : wje.o(bArr5.length, bArr5), bArr6 != null ? wje.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = t2f.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = t2f.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = t2f.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = t2f.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        t2f.y(parcel, readInt12);
                    } else {
                        z19 = t2f.n(parcel, readInt12);
                    }
                }
                t2f.m(parcel, z18);
                return new gie(i11, str7, str21, z19);
            case 14:
                int z20 = t2f.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = t2f.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        t2f.y(parcel, readInt13);
                    } else {
                        undVar = (und) t2f.g(parcel, readInt13, und.CREATOR);
                    }
                }
                t2f.m(parcel, z20);
                return new sie(i10, undVar);
            case 15:
                int z21 = t2f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = t2f.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = t2f.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        t2f.y(parcel, readInt14);
                    } else {
                        j = t2f.w(parcel, readInt14);
                    }
                }
                t2f.m(parcel, z21);
                return new cje(j, str6, str22);
            case 16:
                int z22 = t2f.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = t2f.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        t2f.y(parcel, readInt15);
                    } else {
                        str5 = t2f.h(parcel, readInt15);
                    }
                }
                t2f.m(parcel, z22);
                return new qje(i9, str5);
            case 17:
                int z23 = t2f.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = t2f.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        t2f.y(parcel, readInt16);
                    } else {
                        qydVar = (qyd) t2f.g(parcel, readInt16, qyd.CREATOR);
                    }
                }
                t2f.m(parcel, z23);
                return new cke(i8, qydVar);
            case 18:
                int z24 = t2f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        t2f.y(parcel, readInt17);
                    } else {
                        i7 = t2f.u(parcel, readInt17);
                    }
                }
                t2f.m(parcel, z24);
                return new ale(i7);
            case 19:
                int z25 = t2f.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        m1fVarArr = (m1f[]) t2f.k(parcel, readInt18, m1f.CREATOR);
                    } else if (c13 == 2) {
                        str23 = t2f.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = t2f.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        t2f.y(parcel, readInt18);
                    } else {
                        account = (Account) t2f.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                t2f.m(parcel, z25);
                return new cfe(m1fVarArr, str23, z, account);
            case 20:
                int z26 = t2f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        t2f.y(parcel, readInt19);
                    } else {
                        status = (Status) t2f.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                t2f.m(parcel, z26);
                return new dfe(status);
            case 21:
                int z27 = t2f.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = t2f.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = t2f.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        t2f.y(parcel, readInt20);
                    } else {
                        i18 = t2f.u(parcel, readInt20);
                    }
                }
                t2f.m(parcel, z27);
                return new ko5(i6, i17, i18);
            case 22:
                int z28 = t2f.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        t2f.y(parcel, readInt21);
                    } else {
                        str4 = t2f.h(parcel, readInt21);
                    }
                }
                t2f.m(parcel, z28);
                return new tm6(str4);
            case 23:
                int z29 = t2f.z(parcel);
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
                            str24 = t2f.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = t2f.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = t2f.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = t2f.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = t2f.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = t2f.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = t2f.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = t2f.c(parcel, readInt22);
                            break;
                        default:
                            t2f.y(parcel, readInt22);
                            break;
                    }
                }
                t2f.m(parcel, z29);
                return new r74(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = t2f.z(parcel);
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
                            str3 = t2f.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = t2f.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = t2f.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = t2f.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = t2f.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = t2f.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = t2f.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = t2f.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = t2f.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = t2f.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = t2f.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = t2f.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = t2f.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = t2f.h(parcel, readInt23);
                            break;
                        default:
                            t2f.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                t2f.m(parcel, z30);
                re0 re0Var = new re0();
                re0Var.a = str3;
                re0Var.b = str26;
                re0Var.c = str27;
                re0Var.d = str28;
                re0Var.e = str29;
                re0Var.f = str30;
                re0Var.h = str31;
                re0Var.n = str32;
                re0Var.r = str33;
                re0Var.s = str34;
                re0Var.w = str35;
                re0Var.x = str36;
                re0Var.y = str37;
                re0Var.E = str25;
                return re0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = t2f.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = t2f.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = t2f.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        t2f.y(parcel, readInt24);
                    } else {
                        bArr = t2f.b(parcel, readInt24);
                    }
                }
                t2f.m(parcel, z31);
                return new yle(i5, i19, bArr);
            case 27:
                int z32 = t2f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = t2f.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        t2f.y(parcel, readInt25);
                    } else {
                        i20 = t2f.u(parcel, readInt25);
                    }
                }
                t2f.m(parcel, z32);
                return new kme(i4, i20);
            case 28:
                int z33 = t2f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = t2f.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = t2f.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        t2f.y(parcel, readInt26);
                    } else {
                        arrayList = t2f.l(parcel, readInt26, cje.CREATOR);
                    }
                }
                t2f.m(parcel, z33);
                return new cne(i3, j, arrayList);
            default:
                int z34 = t2f.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = t2f.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = t2f.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = t2f.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        t2f.y(parcel, readInt27);
                    } else {
                        i2 = t2f.u(parcel, readInt27);
                    }
                }
                t2f.m(parcel, z34);
                return new jle(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new sr5[i];
            case 1:
                return new pe0[i];
            case 2:
                return new s2e[i];
            case 3:
                return new e16[i];
            case 4:
                return new gve[i];
            case 5:
                return new oee[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new tr5[i];
            case 8:
                return new x7e[i];
            case 9:
                return new se0[i];
            case 10:
                return new ed1[i];
            case 11:
                return new z7e[i];
            case 12:
                return new d8e[i];
            case 13:
                return new gie[i];
            case 14:
                return new sie[i];
            case 15:
                return new cje[i];
            case 16:
                return new qje[i];
            case 17:
                return new cke[i];
            case 18:
                return new ale[i];
            case 19:
                return new cfe[i];
            case 20:
                return new dfe[i];
            case 21:
                return new ko5[i];
            case 22:
                return new tm6[i];
            case 23:
                return new r74[i];
            case 24:
                return new re0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new yle[i];
            case 27:
                return new kme[i];
            case 28:
                return new cne[i];
            default:
                return new jle[i];
        }
    }
}
