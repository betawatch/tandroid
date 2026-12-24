// default package

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.identity.intents.model.UserAddress;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ynd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ynd(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long j = 0;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        boolean z3 = false;
        int i6 = 0;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i7 = 0;
        String[] strArr = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        ArrayList arrayList = null;
        byte[][] bArr = null;
        String str6 = null;
        String str7 = null;
        Bundle bundle = null;
        String str8 = null;
        vs vsVar = null;
        me1 me1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = tcf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = tcf.u(parcel, readInt);
                    } else if (c != 3) {
                        tcf.y(parcel, readInt);
                    } else {
                        strArr = tcf.i(parcel, readInt);
                    }
                }
                tcf.m(parcel, z7);
                wf0 wf0Var = new wf0();
                wf0Var.a = i;
                wf0Var.b = strArr;
                return wf0Var;
            case 1:
                int z8 = tcf.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        tcf.y(parcel, readInt2);
                    } else {
                        intent = (Intent) tcf.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                tcf.m(parcel, z8);
                return new gm2(intent);
            case 2:
                int z9 = tcf.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = tcf.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = tcf.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) tcf.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = tcf.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        tcf.y(parcel, readInt3);
                    } else {
                        num = tcf.v(parcel, readInt3);
                    }
                }
                tcf.m(parcel, z9);
                return new kv2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = tcf.z(parcel);
                yk6 yk6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) tcf.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        tcf.y(parcel, readInt4);
                    } else {
                        yk6Var = (yk6) tcf.g(parcel, readInt4, yk6.CREATOR);
                    }
                }
                tcf.m(parcel, z10);
                return new xk6(status, yk6Var);
            case 4:
                int z11 = tcf.z(parcel);
                le1 le1Var = null;
                UserAddress userAddress = null;
                kd8 kd8Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = tcf.h(parcel, readInt5);
                            break;
                        case 2:
                            le1Var = (le1) tcf.g(parcel, readInt5, le1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) tcf.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            kd8Var = (kd8) tcf.g(parcel, readInt5, kd8.CREATOR);
                            break;
                        case 5:
                            str11 = tcf.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = tcf.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = tcf.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = tcf.a(parcel, readInt5);
                            break;
                        default:
                            tcf.y(parcel, readInt5);
                            break;
                    }
                }
                tcf.m(parcel, z11);
                cc8 cc8Var = new cc8();
                cc8Var.a = str9;
                cc8Var.b = le1Var;
                cc8Var.c = userAddress;
                cc8Var.d = kd8Var;
                cc8Var.e = str11;
                cc8Var.f = bundle2;
                cc8Var.h = str12;
                cc8Var.n = bundle3;
                return cc8Var;
            case 5:
                int z12 = tcf.z(parcel);
                long j2 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                int i30 = 0;
                int i31 = 0;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                int i35 = 0;
                int i36 = 0;
                boolean z13 = false;
                boolean z14 = false;
                ArrayList arrayList2 = null;
                int[] iArr = null;
                String str13 = null;
                IBinder iBinder = null;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 2:
                            arrayList2 = tcf.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = tcf.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = tcf.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = tcf.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = tcf.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = tcf.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = tcf.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = tcf.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = tcf.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = tcf.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = tcf.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = tcf.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = tcf.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = tcf.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = tcf.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = tcf.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = tcf.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = tcf.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = tcf.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = tcf.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = tcf.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = tcf.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = tcf.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = tcf.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = tcf.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = tcf.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = tcf.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = tcf.u(parcel, readInt6);
                            break;
                        case xw7.S /* 30 */:
                            i34 = tcf.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = tcf.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = tcf.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = tcf.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = tcf.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = tcf.n(parcel, readInt6);
                            break;
                        default:
                            tcf.y(parcel, readInt6);
                            break;
                    }
                }
                tcf.m(parcel, z12);
                return new dy7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = tcf.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = tcf.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = tcf.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        tcf.y(parcel, readInt7);
                    } else {
                        z17 = tcf.n(parcel, readInt7);
                    }
                }
                tcf.m(parcel, z15);
                return new d1g(i7, z16, z17);
            case 7:
                int z18 = tcf.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        tcf.y(parcel, readInt8);
                    } else {
                        z6 = tcf.n(parcel, readInt8);
                    }
                }
                tcf.m(parcel, z18);
                return new y0g(z6);
            case 8:
                int z19 = tcf.z(parcel);
                boolean z20 = false;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                boolean z25 = false;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 1:
                            z20 = tcf.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = tcf.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = tcf.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = tcf.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = tcf.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = tcf.n(parcel, readInt9);
                            break;
                        default:
                            tcf.y(parcel, readInt9);
                            break;
                    }
                }
                tcf.m(parcel, z19);
                return new yk6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = tcf.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                iva ivaVar = null;
                ArrayList arrayList3 = null;
                ld8 ld8Var = null;
                kfc kfcVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = tcf.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = tcf.n(parcel, readInt10);
                            break;
                        case 3:
                            me1Var = (me1) tcf.g(parcel, readInt10, me1.CREATOR);
                            break;
                        case 4:
                            z28 = tcf.n(parcel, readInt10);
                            break;
                        case 5:
                            ivaVar = (iva) tcf.g(parcel, readInt10, iva.CREATOR);
                            break;
                        case 6:
                            arrayList3 = tcf.e(parcel, readInt10);
                            break;
                        case 7:
                            ld8Var = (ld8) tcf.g(parcel, readInt10, ld8.CREATOR);
                            break;
                        case '\b':
                            kfcVar = (kfc) tcf.g(parcel, readInt10, kfc.CREATOR);
                            break;
                        case '\t':
                            z = tcf.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = tcf.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = tcf.a(parcel, readInt10);
                            break;
                        default:
                            tcf.y(parcel, readInt10);
                            break;
                    }
                }
                tcf.m(parcel, z26);
                dc8 dc8Var = new dc8();
                dc8Var.a = z5;
                dc8Var.b = z27;
                dc8Var.c = me1Var;
                dc8Var.d = z28;
                dc8Var.e = ivaVar;
                dc8Var.f = arrayList3;
                dc8Var.h = ld8Var;
                dc8Var.n = kfcVar;
                dc8Var.r = z;
                dc8Var.s = str14;
                dc8Var.w = bundle4;
                return dc8Var;
            case 10:
                int z29 = tcf.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                htd htdVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = tcf.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = tcf.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = tcf.u(parcel, readInt11);
                            break;
                        case 5:
                            vsVar = (vs) tcf.g(parcel, readInt11, vs.CREATOR);
                            break;
                        case 6:
                            i38 = tcf.u(parcel, readInt11);
                            break;
                        case 7:
                            htdVar = (htd) tcf.g(parcel, readInt11, htd.CREATOR);
                            break;
                        case '\b':
                            d2 = tcf.q(parcel, readInt11);
                            break;
                        default:
                            tcf.y(parcel, readInt11);
                            break;
                    }
                }
                tcf.m(parcel, z29);
                rod rodVar = new rod();
                rodVar.a = d;
                rodVar.b = z4;
                rodVar.c = i37;
                rodVar.d = vsVar;
                rodVar.e = i38;
                rodVar.f = htdVar;
                rodVar.h = d2;
                return rodVar;
            case 11:
                int z30 = tcf.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        tcf.y(parcel, readInt12);
                    } else {
                        j = tcf.w(parcel, readInt12);
                    }
                }
                tcf.m(parcel, z30);
                return new sod(j);
            case 12:
                int z31 = tcf.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = tcf.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = tcf.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = tcf.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        tcf.y(parcel, readInt13);
                    } else {
                        j4 = tcf.w(parcel, readInt13);
                    }
                }
                tcf.m(parcel, z31);
                return new apd(i39, i40, j3, j4);
            case 13:
                int z32 = tcf.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = tcf.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        tcf.y(parcel, readInt14);
                    } else {
                        str8 = tcf.h(parcel, readInt14);
                    }
                }
                tcf.m(parcel, z32);
                kd8 kd8Var2 = new kd8();
                kd8Var2.a = i6;
                kd8Var2.b = str8;
                return kd8Var2;
            case 14:
                int z33 = tcf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        tcf.y(parcel, readInt15);
                    } else {
                        z3 = tcf.n(parcel, readInt15);
                    }
                }
                tcf.m(parcel, z33);
                return new epd(z3);
            case 15:
                int z34 = tcf.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = tcf.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        tcf.y(parcel, readInt16);
                    } else {
                        bundle = tcf.a(parcel, readInt16);
                    }
                }
                tcf.m(parcel, z34);
                ld8 ld8Var2 = new ld8();
                ld8Var2.a = i5;
                ld8Var2.b = bundle;
                return ld8Var2;
            case 16:
                int z35 = tcf.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        tcf.y(parcel, readInt17);
                    } else {
                        z2 = tcf.n(parcel, readInt17);
                    }
                }
                tcf.m(parcel, z35);
                return new n75(z2);
            case 17:
                int z36 = tcf.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = tcf.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = tcf.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = tcf.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = tcf.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        tcf.y(parcel, readInt18);
                    } else {
                        i43 = tcf.u(parcel, readInt18);
                    }
                }
                tcf.m(parcel, z36);
                return new wx9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = tcf.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        tcf.y(parcel, readInt19);
                    } else {
                        str7 = tcf.h(parcel, readInt19);
                    }
                }
                tcf.m(parcel, z39);
                return new xpd(str7);
            case 19:
                int z40 = tcf.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = tcf.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = tcf.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = tcf.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        tcf.y(parcel, readInt20);
                    } else {
                        i4 = tcf.u(parcel, readInt20);
                    }
                }
                tcf.m(parcel, z40);
                return new iqd(bArr2 == null ? null : ste.o(bArr2.length, bArr2), bArr3 == null ? null : ste.o(bArr3.length, bArr3), bArr4 != null ? ste.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = tcf.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = tcf.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = tcf.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = tcf.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        tcf.y(parcel, readInt21);
                    } else {
                        i44 = tcf.u(parcel, readInt21);
                    }
                }
                tcf.m(parcel, z41);
                return new qqd(i3, i44, str6, str15);
            case 21:
                int z42 = tcf.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        tcf.y(parcel, readInt22);
                    } else {
                        bArr = tcf.c(parcel, readInt22);
                    }
                }
                tcf.m(parcel, z42);
                return new brd(bArr);
            case 22:
                int z43 = tcf.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        tcf.y(parcel, readInt23);
                    } else {
                        arrayList = tcf.j(parcel, readInt23);
                    }
                }
                tcf.m(parcel, z43);
                iva ivaVar2 = new iva();
                ivaVar2.a = arrayList;
                return ivaVar2;
            case 23:
                int z44 = tcf.z(parcel);
                a99 a99Var = null;
                d99 d99Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                n60 n60Var = null;
                Integer num2 = null;
                c7c c7cVar = null;
                String str16 = null;
                g60 g60Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            a99Var = (a99) tcf.g(parcel, readInt24, a99.CREATOR);
                            break;
                        case 3:
                            d99Var = (d99) tcf.g(parcel, readInt24, d99.CREATOR);
                            break;
                        case 4:
                            bArr5 = tcf.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = tcf.l(parcel, readInt24, z89.CREATOR);
                            break;
                        case 6:
                            int x = tcf.x(parcel, readInt24);
                            if (x != 0) {
                                tcf.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = tcf.l(parcel, readInt24, y89.CREATOR);
                            break;
                        case '\b':
                            n60Var = (n60) tcf.g(parcel, readInt24, n60.CREATOR);
                            break;
                        case '\t':
                            num2 = tcf.v(parcel, readInt24);
                            break;
                        case '\n':
                            c7cVar = (c7c) tcf.g(parcel, readInt24, c7c.CREATOR);
                            break;
                        case 11:
                            str16 = tcf.h(parcel, readInt24);
                            break;
                        case '\f':
                            g60Var = (g60) tcf.g(parcel, readInt24, g60.CREATOR);
                            break;
                        case '\r':
                            str17 = tcf.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) tcf.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            tcf.y(parcel, readInt24);
                            break;
                    }
                }
                tcf.m(parcel, z44);
                return new x89(a99Var, d99Var, bArr5, arrayList4, d3, arrayList5, n60Var, num2, c7cVar, str16, g60Var, str17, resultReceiver);
            case 24:
                int z45 = tcf.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                k60 k60Var = null;
                j60 j60Var = null;
                l60 l60Var = null;
                h60 h60Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = tcf.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = tcf.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = tcf.b(parcel, readInt25);
                            break;
                        case 4:
                            k60Var = (k60) tcf.g(parcel, readInt25, k60.CREATOR);
                            break;
                        case 5:
                            j60Var = (j60) tcf.g(parcel, readInt25, j60.CREATOR);
                            break;
                        case 6:
                            l60Var = (l60) tcf.g(parcel, readInt25, l60.CREATOR);
                            break;
                        case 7:
                            h60Var = (h60) tcf.g(parcel, readInt25, h60.CREATOR);
                            break;
                        case '\b':
                            str20 = tcf.h(parcel, readInt25);
                            break;
                        case '\t':
                            tcf.h(parcel, readInt25);
                            break;
                        default:
                            tcf.y(parcel, readInt25);
                            break;
                    }
                }
                tcf.m(parcel, z45);
                return new v89(str18, str19, bArr6, k60Var, j60Var, l60Var, h60Var, str20);
            case 25:
                int z46 = tcf.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = tcf.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = tcf.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        tcf.y(parcel, readInt26);
                    } else {
                        str21 = tcf.h(parcel, readInt26);
                    }
                }
                tcf.m(parcel, z46);
                kfc kfcVar2 = new kfc();
                kfcVar2.a = i2;
                kfcVar2.b = str5;
                kfcVar2.c = str21;
                return kfcVar2;
            case 26:
                int z47 = tcf.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = tcf.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        tcf.y(parcel, readInt27);
                    } else {
                        arrayList6 = tcf.l(parcel, readInt27, cse.CREATOR);
                    }
                }
                tcf.m(parcel, z47);
                return new urd(str4, arrayList6);
            case 27:
                int z48 = tcf.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = tcf.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = tcf.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        tcf.y(parcel, readInt28);
                    } else {
                        arrayList7 = tcf.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                tcf.m(parcel, z48);
                return new y89(str3, bArr7, arrayList7);
            case 28:
                int z49 = tcf.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = tcf.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        tcf.y(parcel, readInt29);
                    } else {
                        num3 = tcf.v(parcel, readInt29);
                    }
                }
                tcf.m(parcel, z49);
                return new z89(str2, num3.intValue());
            default:
                int z50 = tcf.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = tcf.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = tcf.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        tcf.y(parcel, readInt30);
                    } else {
                        str23 = tcf.h(parcel, readInt30);
                    }
                }
                tcf.m(parcel, z50);
                return new a99(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new wf0[i];
            case 1:
                return new gm2[i];
            case 2:
                return new kv2[i];
            case 3:
                return new xk6[i];
            case 4:
                return new cc8[i];
            case 5:
                return new dy7[i];
            case 6:
                return new d1g[i];
            case 7:
                return new y0g[i];
            case 8:
                return new yk6[i];
            case 9:
                return new dc8[i];
            case 10:
                return new rod[i];
            case 11:
                return new sod[i];
            case 12:
                return new apd[i];
            case 13:
                return new kd8[i];
            case 14:
                return new epd[i];
            case 15:
                return new ld8[i];
            case 16:
                return new n75[i];
            case 17:
                return new wx9[i];
            case 18:
                return new xpd[i];
            case 19:
                return new iqd[i];
            case 20:
                return new qqd[i];
            case 21:
                return new brd[i];
            case 22:
                return new iva[i];
            case 23:
                return new x89[i];
            case 24:
                return new v89[i];
            case 25:
                return new kfc[i];
            case 26:
                return new urd[i];
            case 27:
                return new y89[i];
            case 28:
                return new z89[i];
            default:
                return new a99[i];
        }
    }
}
