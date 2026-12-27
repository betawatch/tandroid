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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zgf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ zgf(byte b) {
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
        vt vtVar = null;
        bg1 bg1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = e6h.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = e6h.u(parcel, readInt);
                    } else if (c != 3) {
                        e6h.y(parcel, readInt);
                    } else {
                        strArr = e6h.i(parcel, readInt);
                    }
                }
                e6h.m(parcel, z7);
                fh0 fh0Var = new fh0();
                fh0Var.a = i;
                fh0Var.b = strArr;
                return fh0Var;
            case 1:
                int z8 = e6h.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        e6h.y(parcel, readInt2);
                    } else {
                        intent = (Intent) e6h.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                e6h.m(parcel, z8);
                return new eo2(intent);
            case 2:
                int z9 = e6h.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = e6h.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = e6h.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) e6h.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = e6h.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        e6h.y(parcel, readInt3);
                    } else {
                        num = e6h.v(parcel, readInt3);
                    }
                }
                e6h.m(parcel, z9);
                return new nx2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = e6h.z(parcel);
                tq6 tq6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) e6h.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        e6h.y(parcel, readInt4);
                    } else {
                        tq6Var = (tq6) e6h.g(parcel, readInt4, tq6.CREATOR);
                    }
                }
                e6h.m(parcel, z10);
                return new sq6(status, tq6Var);
            case 4:
                int z11 = e6h.z(parcel);
                ag1 ag1Var = null;
                UserAddress userAddress = null;
                uj8 uj8Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = e6h.h(parcel, readInt5);
                            break;
                        case 2:
                            ag1Var = (ag1) e6h.g(parcel, readInt5, ag1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) e6h.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            uj8Var = (uj8) e6h.g(parcel, readInt5, uj8.CREATOR);
                            break;
                        case 5:
                            str11 = e6h.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = e6h.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = e6h.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = e6h.a(parcel, readInt5);
                            break;
                        default:
                            e6h.y(parcel, readInt5);
                            break;
                    }
                }
                e6h.m(parcel, z11);
                li8 li8Var = new li8();
                li8Var.a = str9;
                li8Var.b = ag1Var;
                li8Var.c = userAddress;
                li8Var.d = uj8Var;
                li8Var.e = str11;
                li8Var.f = bundle2;
                li8Var.h = str12;
                li8Var.n = bundle3;
                return li8Var;
            case 5:
                int z12 = e6h.z(parcel);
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
                            arrayList2 = e6h.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = e6h.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = e6h.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = e6h.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = e6h.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = e6h.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = e6h.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = e6h.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = e6h.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = e6h.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = e6h.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = e6h.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = e6h.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = e6h.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = e6h.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = e6h.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = e6h.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = e6h.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = e6h.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = e6h.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = e6h.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = e6h.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = e6h.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = e6h.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = e6h.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = e6h.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = e6h.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = e6h.u(parcel, readInt6);
                            break;
                        case e38.S /* 30 */:
                            i34 = e6h.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = e6h.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = e6h.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = e6h.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = e6h.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = e6h.n(parcel, readInt6);
                            break;
                        default:
                            e6h.y(parcel, readInt6);
                            break;
                    }
                }
                e6h.m(parcel, z12);
                return new k48(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = e6h.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = e6h.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = e6h.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        e6h.y(parcel, readInt7);
                    } else {
                        z17 = e6h.n(parcel, readInt7);
                    }
                }
                e6h.m(parcel, z15);
                return new uth(i7, z16, z17);
            case 7:
                int z18 = e6h.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        e6h.y(parcel, readInt8);
                    } else {
                        z6 = e6h.n(parcel, readInt8);
                    }
                }
                e6h.m(parcel, z18);
                return new pth(z6);
            case 8:
                int z19 = e6h.z(parcel);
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
                            z20 = e6h.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = e6h.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = e6h.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = e6h.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = e6h.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = e6h.n(parcel, readInt9);
                            break;
                        default:
                            e6h.y(parcel, readInt9);
                            break;
                    }
                }
                e6h.m(parcel, z19);
                return new tq6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = e6h.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                q2b q2bVar = null;
                ArrayList arrayList3 = null;
                vj8 vj8Var = null;
                n6e n6eVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = e6h.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = e6h.n(parcel, readInt10);
                            break;
                        case 3:
                            bg1Var = (bg1) e6h.g(parcel, readInt10, bg1.CREATOR);
                            break;
                        case 4:
                            z28 = e6h.n(parcel, readInt10);
                            break;
                        case 5:
                            q2bVar = (q2b) e6h.g(parcel, readInt10, q2b.CREATOR);
                            break;
                        case 6:
                            arrayList3 = e6h.e(parcel, readInt10);
                            break;
                        case 7:
                            vj8Var = (vj8) e6h.g(parcel, readInt10, vj8.CREATOR);
                            break;
                        case '\b':
                            n6eVar = (n6e) e6h.g(parcel, readInt10, n6e.CREATOR);
                            break;
                        case '\t':
                            z = e6h.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = e6h.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = e6h.a(parcel, readInt10);
                            break;
                        default:
                            e6h.y(parcel, readInt10);
                            break;
                    }
                }
                e6h.m(parcel, z26);
                mi8 mi8Var = new mi8();
                mi8Var.a = z5;
                mi8Var.b = z27;
                mi8Var.c = bg1Var;
                mi8Var.d = z28;
                mi8Var.e = q2bVar;
                mi8Var.f = arrayList3;
                mi8Var.h = vj8Var;
                mi8Var.n = n6eVar;
                mi8Var.r = z;
                mi8Var.s = str14;
                mi8Var.w = bundle4;
                return mi8Var;
            case 10:
                int z29 = e6h.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                cmf cmfVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = e6h.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = e6h.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = e6h.u(parcel, readInt11);
                            break;
                        case 5:
                            vtVar = (vt) e6h.g(parcel, readInt11, vt.CREATOR);
                            break;
                        case 6:
                            i38 = e6h.u(parcel, readInt11);
                            break;
                        case 7:
                            cmfVar = (cmf) e6h.g(parcel, readInt11, cmf.CREATOR);
                            break;
                        case '\b':
                            d2 = e6h.q(parcel, readInt11);
                            break;
                        default:
                            e6h.y(parcel, readInt11);
                            break;
                    }
                }
                e6h.m(parcel, z29);
                rhf rhfVar = new rhf();
                rhfVar.a = d;
                rhfVar.b = z4;
                rhfVar.c = i37;
                rhfVar.d = vtVar;
                rhfVar.e = i38;
                rhfVar.f = cmfVar;
                rhfVar.h = d2;
                return rhfVar;
            case 11:
                int z30 = e6h.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        e6h.y(parcel, readInt12);
                    } else {
                        j = e6h.w(parcel, readInt12);
                    }
                }
                e6h.m(parcel, z30);
                return new shf(j);
            case 12:
                int z31 = e6h.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = e6h.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = e6h.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = e6h.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        e6h.y(parcel, readInt13);
                    } else {
                        j4 = e6h.w(parcel, readInt13);
                    }
                }
                e6h.m(parcel, z31);
                return new aif(i39, i40, j3, j4);
            case 13:
                int z32 = e6h.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = e6h.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        e6h.y(parcel, readInt14);
                    } else {
                        str8 = e6h.h(parcel, readInt14);
                    }
                }
                e6h.m(parcel, z32);
                uj8 uj8Var2 = new uj8();
                uj8Var2.a = i6;
                uj8Var2.b = str8;
                return uj8Var2;
            case 14:
                int z33 = e6h.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        e6h.y(parcel, readInt15);
                    } else {
                        z3 = e6h.n(parcel, readInt15);
                    }
                }
                e6h.m(parcel, z33);
                return new dif(z3);
            case 15:
                int z34 = e6h.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = e6h.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        e6h.y(parcel, readInt16);
                    } else {
                        bundle = e6h.a(parcel, readInt16);
                    }
                }
                e6h.m(parcel, z34);
                vj8 vj8Var2 = new vj8();
                vj8Var2.a = i5;
                vj8Var2.b = bundle;
                return vj8Var2;
            case 16:
                int z35 = e6h.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        e6h.y(parcel, readInt17);
                    } else {
                        z2 = e6h.n(parcel, readInt17);
                    }
                }
                e6h.m(parcel, z35);
                return new wc5(z2);
            case 17:
                int z36 = e6h.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = e6h.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = e6h.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = e6h.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = e6h.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        e6h.y(parcel, readInt18);
                    } else {
                        i43 = e6h.u(parcel, readInt18);
                    }
                }
                e6h.m(parcel, z36);
                return new h4a(i41, i42, i43, z37, z38);
            case 18:
                int z39 = e6h.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        e6h.y(parcel, readInt19);
                    } else {
                        str7 = e6h.h(parcel, readInt19);
                    }
                }
                e6h.m(parcel, z39);
                return new uif(str7);
            case 19:
                int z40 = e6h.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = e6h.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = e6h.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = e6h.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        e6h.y(parcel, readInt20);
                    } else {
                        i4 = e6h.u(parcel, readInt20);
                    }
                }
                e6h.m(parcel, z40);
                return new fjf(bArr2 == null ? null : kmg.o(bArr2.length, bArr2), bArr3 == null ? null : kmg.o(bArr3.length, bArr3), bArr4 != null ? kmg.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = e6h.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = e6h.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = e6h.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = e6h.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        e6h.y(parcel, readInt21);
                    } else {
                        i44 = e6h.u(parcel, readInt21);
                    }
                }
                e6h.m(parcel, z41);
                return new njf(i3, i44, str6, str15);
            case 21:
                int z42 = e6h.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        e6h.y(parcel, readInt22);
                    } else {
                        bArr = e6h.c(parcel, readInt22);
                    }
                }
                e6h.m(parcel, z42);
                return new yjf(bArr);
            case 22:
                int z43 = e6h.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        e6h.y(parcel, readInt23);
                    } else {
                        arrayList = e6h.j(parcel, readInt23);
                    }
                }
                e6h.m(parcel, z43);
                q2b q2bVar2 = new q2b();
                q2bVar2.a = arrayList;
                return q2bVar2;
            case 23:
                int z44 = e6h.z(parcel);
                nf9 nf9Var = null;
                qf9 qf9Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                w70 w70Var = null;
                Integer num2 = null;
                dyd dydVar = null;
                String str16 = null;
                p70 p70Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            nf9Var = (nf9) e6h.g(parcel, readInt24, nf9.CREATOR);
                            break;
                        case 3:
                            qf9Var = (qf9) e6h.g(parcel, readInt24, qf9.CREATOR);
                            break;
                        case 4:
                            bArr5 = e6h.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = e6h.l(parcel, readInt24, mf9.CREATOR);
                            break;
                        case 6:
                            int x = e6h.x(parcel, readInt24);
                            if (x != 0) {
                                e6h.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = e6h.l(parcel, readInt24, lf9.CREATOR);
                            break;
                        case '\b':
                            w70Var = (w70) e6h.g(parcel, readInt24, w70.CREATOR);
                            break;
                        case '\t':
                            num2 = e6h.v(parcel, readInt24);
                            break;
                        case '\n':
                            dydVar = (dyd) e6h.g(parcel, readInt24, dyd.CREATOR);
                            break;
                        case 11:
                            str16 = e6h.h(parcel, readInt24);
                            break;
                        case '\f':
                            p70Var = (p70) e6h.g(parcel, readInt24, p70.CREATOR);
                            break;
                        case '\r':
                            str17 = e6h.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) e6h.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            e6h.y(parcel, readInt24);
                            break;
                    }
                }
                e6h.m(parcel, z44);
                return new kf9(nf9Var, qf9Var, bArr5, arrayList4, d3, arrayList5, w70Var, num2, dydVar, str16, p70Var, str17, resultReceiver);
            case 24:
                int z45 = e6h.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                t70 t70Var = null;
                s70 s70Var = null;
                u70 u70Var = null;
                q70 q70Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = e6h.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = e6h.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = e6h.b(parcel, readInt25);
                            break;
                        case 4:
                            t70Var = (t70) e6h.g(parcel, readInt25, t70.CREATOR);
                            break;
                        case 5:
                            s70Var = (s70) e6h.g(parcel, readInt25, s70.CREATOR);
                            break;
                        case 6:
                            u70Var = (u70) e6h.g(parcel, readInt25, u70.CREATOR);
                            break;
                        case 7:
                            q70Var = (q70) e6h.g(parcel, readInt25, q70.CREATOR);
                            break;
                        case '\b':
                            str20 = e6h.h(parcel, readInt25);
                            break;
                        case '\t':
                            e6h.h(parcel, readInt25);
                            break;
                        default:
                            e6h.y(parcel, readInt25);
                            break;
                    }
                }
                e6h.m(parcel, z45);
                return new if9(str18, str19, bArr6, t70Var, s70Var, u70Var, q70Var, str20);
            case 25:
                int z46 = e6h.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = e6h.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = e6h.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        e6h.y(parcel, readInt26);
                    } else {
                        str21 = e6h.h(parcel, readInt26);
                    }
                }
                e6h.m(parcel, z46);
                n6e n6eVar2 = new n6e();
                n6eVar2.a = i2;
                n6eVar2.b = str5;
                n6eVar2.c = str21;
                return n6eVar2;
            case 26:
                int z47 = e6h.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = e6h.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        e6h.y(parcel, readInt27);
                    } else {
                        arrayList6 = e6h.l(parcel, readInt27, ukg.CREATOR);
                    }
                }
                e6h.m(parcel, z47);
                return new rkf(str4, arrayList6);
            case 27:
                int z48 = e6h.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = e6h.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = e6h.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        e6h.y(parcel, readInt28);
                    } else {
                        arrayList7 = e6h.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                e6h.m(parcel, z48);
                return new lf9(str3, bArr7, arrayList7);
            case 28:
                int z49 = e6h.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = e6h.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        e6h.y(parcel, readInt29);
                    } else {
                        num3 = e6h.v(parcel, readInt29);
                    }
                }
                e6h.m(parcel, z49);
                return new mf9(str2, num3.intValue());
            default:
                int z50 = e6h.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = e6h.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = e6h.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        e6h.y(parcel, readInt30);
                    } else {
                        str23 = e6h.h(parcel, readInt30);
                    }
                }
                e6h.m(parcel, z50);
                return new nf9(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new fh0[i];
            case 1:
                return new eo2[i];
            case 2:
                return new nx2[i];
            case 3:
                return new sq6[i];
            case 4:
                return new li8[i];
            case 5:
                return new k48[i];
            case 6:
                return new uth[i];
            case 7:
                return new pth[i];
            case 8:
                return new tq6[i];
            case 9:
                return new mi8[i];
            case 10:
                return new rhf[i];
            case 11:
                return new shf[i];
            case 12:
                return new aif[i];
            case 13:
                return new uj8[i];
            case 14:
                return new dif[i];
            case 15:
                return new vj8[i];
            case 16:
                return new wc5[i];
            case 17:
                return new h4a[i];
            case 18:
                return new uif[i];
            case 19:
                return new fjf[i];
            case 20:
                return new njf[i];
            case 21:
                return new yjf[i];
            case 22:
                return new q2b[i];
            case 23:
                return new kf9[i];
            case 24:
                return new if9[i];
            case 25:
                return new n6e[i];
            case 26:
                return new rkf[i];
            case 27:
                return new lf9[i];
            case 28:
                return new mf9[i];
            default:
                return new nf9[i];
        }
    }
}
