// default package

import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zvd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ zvd(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        float f = 0.0f;
        double d = 0.0d;
        long j = 0;
        int i = 0;
        LatLng latLng = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        ArrayList arrayList = null;
        String str8 = null;
        PointF[] pointFArr = null;
        String str9 = null;
        switch (this.a) {
            case 0:
                int z = l9f.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        l9f.y(parcel, readInt);
                    } else {
                        i = l9f.u(parcel, readInt);
                    }
                }
                l9f.m(parcel, z);
                return new tvd(i);
            case 1:
                int z2 = l9f.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = l9f.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = l9f.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = l9f.n(parcel, readInt2);
                    } else if (c != 5) {
                        l9f.y(parcel, readInt2);
                    } else {
                        z4 = l9f.n(parcel, readInt2);
                    }
                }
                l9f.m(parcel, z2);
                return new nz6(j2, j3, z3, z4);
            case 2:
                int z5 = l9f.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) l9f.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = l9f.q(parcel, readInt3);
                            break;
                        case 4:
                            f = l9f.r(parcel, readInt3);
                            break;
                        case 5:
                            i = l9f.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = l9f.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = l9f.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = l9f.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = l9f.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = l9f.l(parcel, readInt3, ia8.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt3);
                            break;
                    }
                }
                l9f.m(parcel, z5);
                jk2 jk2Var = new jk2();
                jk2Var.a = latLng;
                jk2Var.b = d;
                jk2Var.c = f;
                jk2Var.d = i;
                jk2Var.e = i2;
                jk2Var.f = f2;
                jk2Var.h = z6;
                jk2Var.n = z7;
                jk2Var.r = arrayList2;
                return jk2Var;
            case 3:
                int z8 = l9f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = l9f.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = l9f.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        l9f.y(parcel, readInt4);
                    } else {
                        i = l9f.u(parcel, readInt4);
                    }
                }
                l9f.m(parcel, z8);
                return new xk5(i, str9, bArr);
            case 4:
                int z9 = l9f.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) l9f.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        l9f.y(parcel, readInt5);
                    } else {
                        i = l9f.u(parcel, readInt5);
                    }
                }
                l9f.m(parcel, z9);
                return new nkd(pointFArr, i);
            case 5:
                int z10 = l9f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                w1c w1cVar = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    String str19 = str12;
                    switch ((char) readInt6) {
                        case 2:
                            str8 = l9f.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = l9f.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = l9f.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = l9f.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = l9f.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = l9f.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = l9f.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = l9f.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = l9f.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = l9f.l(parcel, readInt6, y3d.CREATOR);
                            break;
                        case '\f':
                            w1cVar = (w1c) l9f.g(parcel, readInt6, w1c.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = l9f.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = l9f.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = l9f.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = l9f.l(parcel, readInt6, m56.CREATOR);
                            break;
                        case 17:
                            z11 = l9f.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = l9f.l(parcel, readInt6, wkc.CREATOR);
                            break;
                        case 19:
                            arrayList8 = l9f.l(parcel, readInt6, pvb.CREATOR);
                            break;
                        case 20:
                            arrayList9 = l9f.l(parcel, readInt6, wkc.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                l9f.m(parcel, z10);
                CommonWalletObject commonWalletObject = new CommonWalletObject();
                commonWalletObject.a = str8;
                commonWalletObject.b = str13;
                commonWalletObject.c = str14;
                commonWalletObject.d = str15;
                commonWalletObject.e = str16;
                commonWalletObject.f = str17;
                commonWalletObject.h = str11;
                commonWalletObject.n = str10;
                commonWalletObject.r = i;
                commonWalletObject.s = arrayList3;
                commonWalletObject.w = w1cVar;
                commonWalletObject.x = arrayList4;
                commonWalletObject.y = str12;
                commonWalletObject.E = str18;
                commonWalletObject.F = arrayList6;
                commonWalletObject.G = z11;
                commonWalletObject.H = arrayList7;
                commonWalletObject.I = arrayList8;
                commonWalletObject.J = arrayList9;
                return commonWalletObject;
            case 6:
                int z12 = l9f.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = l9f.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = l9f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = l9f.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        l9f.y(parcel, readInt7);
                    } else {
                        z13 = l9f.n(parcel, readInt7);
                    }
                }
                l9f.m(parcel, z12);
                return new ns2(i, i3, i4, z13);
            case 7:
                int z14 = l9f.z(parcel);
                enc encVar = null;
                nee neeVar = null;
                i60 i60Var = null;
                bse bseVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        encVar = (enc) l9f.g(parcel, readInt8, enc.CREATOR);
                    } else if (c5 == 2) {
                        neeVar = (nee) l9f.g(parcel, readInt8, nee.CREATOR);
                    } else if (c5 == 3) {
                        i60Var = (i60) l9f.g(parcel, readInt8, i60.CREATOR);
                    } else if (c5 == 4) {
                        bseVar = (bse) l9f.g(parcel, readInt8, bse.CREATOR);
                    } else if (c5 != 5) {
                        l9f.y(parcel, readInt8);
                    } else {
                        str20 = l9f.h(parcel, readInt8);
                    }
                }
                l9f.m(parcel, z14);
                return new h60(encVar, neeVar, i60Var, bseVar, str20);
            case 8:
                int z15 = l9f.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = l9f.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = l9f.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = l9f.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = l9f.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        l9f.y(parcel, readInt9);
                    } else {
                        j6 = l9f.w(parcel, readInt9);
                    }
                }
                l9f.m(parcel, z15);
                return new ea(j4, j5, str21, str22, j6);
            case 9:
                int z16 = l9f.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                i07 i07Var = null;
                Boolean bool = null;
                long[] jArr = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                String str27 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 2:
                            mediaInfo = (MediaInfo) l9f.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i07Var = (i07) l9f.g(parcel, readInt10, i07.CREATOR);
                            break;
                        case 4:
                            bool = l9f.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = l9f.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = l9f.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = l9f.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = l9f.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = l9f.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = l9f.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = l9f.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = l9f.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = l9f.w(parcel, readInt10);
                            break;
                        default:
                            l9f.y(parcel, readInt10);
                            break;
                    }
                }
                l9f.m(parcel, z16);
                Pattern pattern = ef1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new pz6(mediaInfo, i07Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new pz6(mediaInfo, i07Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = l9f.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        l9f.y(parcel, readInt11);
                    } else {
                        i = l9f.u(parcel, readInt11);
                    }
                }
                l9f.m(parcel, z17);
                return new txd(i);
            case 11:
                int z18 = l9f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = l9f.l(parcel, readInt12, l8d.CREATOR);
                    } else if (c7 == 3) {
                        bundle = l9f.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        l9f.y(parcel, readInt12);
                    } else {
                        i = l9f.u(parcel, readInt12);
                    }
                }
                l9f.m(parcel, z18);
                return new rz6(arrayList, bundle, i);
            case 12:
                int z19 = l9f.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = l9f.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = l9f.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = l9f.l(parcel, readInt13, rz6.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = l9f.l(parcel, readInt13, l8d.CREATOR);
                    } else if (c8 != 6) {
                        l9f.y(parcel, readInt13);
                    } else {
                        d = l9f.q(parcel, readInt13);
                    }
                }
                l9f.m(parcel, z19);
                h07 h07Var = new h07();
                h07Var.a = i;
                h07Var.b = str7;
                h07Var.c = arrayList10;
                h07Var.d = arrayList11;
                h07Var.e = d;
                return h07Var;
            case 13:
                int z20 = l9f.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = l9f.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = l9f.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = l9f.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = l9f.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        l9f.y(parcel, readInt14);
                    } else {
                        z24 = l9f.n(parcel, readInt14);
                    }
                }
                l9f.m(parcel, z20);
                return new jyd(i5, z21, z22, z23, z24);
            case 14:
                int z25 = l9f.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                h07 h07Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = l9f.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = l9f.h(parcel, readInt15);
                            break;
                        case 4:
                            i = l9f.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = l9f.h(parcel, readInt15);
                            break;
                        case 6:
                            h07Var2 = (h07) l9f.g(parcel, readInt15, h07.CREATOR);
                            break;
                        case 7:
                            i6 = l9f.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = l9f.l(parcel, readInt15, j07.CREATOR);
                            break;
                        case '\t':
                            i7 = l9f.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = l9f.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = l9f.n(parcel, readInt15);
                            break;
                        default:
                            l9f.y(parcel, readInt15);
                            break;
                    }
                }
                l9f.m(parcel, z25);
                i07 i07Var2 = new i07();
                i07Var2.a = str6;
                i07Var2.b = str28;
                i07Var2.c = i;
                i07Var2.d = str29;
                i07Var2.e = h07Var2;
                i07Var2.f = i6;
                i07Var2.h = arrayList12;
                i07Var2.n = i7;
                i07Var2.r = j;
                i07Var2.s = z26;
                return i07Var2;
            case 15:
                int z27 = l9f.z(parcel);
                double d3 = 0.0d;
                double d4 = 0.0d;
                double d5 = 0.0d;
                int i8 = 0;
                boolean z28 = false;
                MediaInfo mediaInfo2 = null;
                long[] jArr2 = null;
                String str30 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            mediaInfo2 = (MediaInfo) l9f.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = l9f.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = l9f.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = l9f.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = l9f.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = l9f.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = l9f.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = l9f.h(parcel, readInt16);
                            break;
                        default:
                            l9f.y(parcel, readInt16);
                            break;
                    }
                }
                l9f.m(parcel, z27);
                return new j07(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = l9f.z(parcel);
                double d6 = 0.0d;
                double d7 = 0.0d;
                long j9 = 0;
                long j10 = 0;
                long j11 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                boolean z30 = false;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                boolean z31 = false;
                MediaInfo mediaInfo3 = null;
                long[] jArr3 = null;
                String str31 = null;
                ArrayList arrayList13 = null;
                ea eaVar = null;
                kpc kpcVar = null;
                nz6 nz6Var = null;
                i07 i07Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) l9f.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = l9f.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = l9f.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = l9f.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = l9f.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = l9f.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = l9f.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = l9f.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = l9f.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = l9f.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = l9f.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = l9f.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = l9f.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = l9f.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = l9f.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = l9f.l(parcel, readInt17, j07.CREATOR);
                            break;
                        case 18:
                            z31 = l9f.n(parcel, readInt17);
                            break;
                        case 19:
                            eaVar = (ea) l9f.g(parcel, readInt17, ea.CREATOR);
                            break;
                        case 20:
                            kpcVar = (kpc) l9f.g(parcel, readInt17, kpc.CREATOR);
                            break;
                        case 21:
                            nz6Var = (nz6) l9f.g(parcel, readInt17, nz6.CREATOR);
                            break;
                        case 22:
                            i07Var3 = (i07) l9f.g(parcel, readInt17, i07.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt17);
                            break;
                    }
                }
                l9f.m(parcel, z29);
                return new n67(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, eaVar, kpcVar, nz6Var, i07Var3);
            case 17:
                int z32 = l9f.z(parcel);
                long j12 = 0;
                int i15 = 0;
                int i16 = 0;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                ArrayList arrayList14 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            j12 = l9f.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = l9f.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = l9f.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = l9f.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = l9f.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = l9f.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = l9f.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = l9f.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = l9f.h(parcel, readInt18);
                            break;
                        default:
                            l9f.y(parcel, readInt18);
                            break;
                    }
                }
                l9f.m(parcel, z32);
                Pattern pattern2 = ef1.a;
                if (str32 != null) {
                    try {
                        jSONObject2 = new JSONObject(str32);
                    } catch (JSONException unused2) {
                    }
                    return new MediaTrack(j12, i15, str33, str34, str35, str36, i16, arrayList14, jSONObject2);
                }
                jSONObject2 = null;
                return new MediaTrack(j12, i15, str33, str34, str35, str36, i16, arrayList14, jSONObject2);
            case 18:
                int z33 = l9f.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = l9f.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = l9f.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        l9f.y(parcel, readInt19);
                    } else {
                        j13 = l9f.w(parcel, readInt19);
                    }
                }
                l9f.m(parcel, z33);
                return new kwd(j13, j14, z34);
            case 19:
                int z35 = l9f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        l9f.y(parcel, readInt20);
                    } else {
                        str5 = l9f.h(parcel, readInt20);
                    }
                }
                l9f.m(parcel, z35);
                l84 l84Var = new l84();
                l84Var.a = str5;
                return l84Var;
            case 20:
                int z36 = l9f.z(parcel);
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                boolean z37 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            i = l9f.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = l9f.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = l9f.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = l9f.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = l9f.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = l9f.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = l9f.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = l9f.h(parcel, readInt21);
                            break;
                        default:
                            l9f.y(parcel, readInt21);
                            break;
                    }
                }
                l9f.m(parcel, z36);
                xf0 xf0Var = new xf0();
                xf0Var.a = i;
                xf0Var.b = i17;
                xf0Var.c = i18;
                xf0Var.d = i19;
                xf0Var.e = i20;
                xf0Var.f = i21;
                xf0Var.h = z37;
                xf0Var.n = str4;
                return xf0Var;
            case 21:
                int z38 = l9f.z(parcel);
                float f3 = Float.MAX_VALUE;
                float f4 = Float.MAX_VALUE;
                float f5 = Float.MAX_VALUE;
                float f6 = 0.0f;
                float f7 = 0.0f;
                float f8 = 0.0f;
                float f9 = 0.0f;
                float f10 = 0.0f;
                float f11 = 0.0f;
                float f12 = 0.0f;
                float f13 = -1.0f;
                int i22 = 0;
                int i23 = 0;
                LandmarkParcel[] landmarkParcelArr = null;
                nkd[] nkdVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = l9f.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = l9f.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = l9f.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = l9f.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = l9f.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = l9f.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = l9f.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = l9f.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) l9f.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = l9f.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = l9f.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = l9f.r(parcel, readInt22);
                            break;
                        case '\r':
                            nkdVarArr = (nkd[]) l9f.k(parcel, readInt22, nkd.CREATOR);
                            break;
                        case 14:
                            f5 = l9f.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = l9f.r(parcel, readInt22);
                            break;
                        default:
                            l9f.y(parcel, readInt22);
                            break;
                    }
                }
                l9f.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, nkdVarArr, f13);
            case 22:
                int z39 = l9f.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = l9f.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        l9f.y(parcel, readInt23);
                    } else {
                        str37 = l9f.h(parcel, readInt23);
                    }
                }
                l9f.m(parcel, z39);
                l56 l56Var = new l56();
                l56Var.a = str3;
                l56Var.b = str37;
                return l56Var;
            case 23:
                int z40 = l9f.z(parcel);
                int i24 = 0;
                int i25 = 0;
                boolean z41 = false;
                boolean z42 = false;
                boolean z43 = false;
                int i26 = 0;
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                String str42 = null;
                ArrayList arrayList15 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str38 = l9f.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = l9f.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = l9f.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = l9f.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = l9f.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = l9f.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = l9f.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = l9f.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = l9f.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = l9f.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = l9f.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = l9f.j(parcel, readInt24);
                            break;
                        default:
                            l9f.y(parcel, readInt24);
                            break;
                    }
                }
                l9f.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = l9f.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                erd erdVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = l9f.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = l9f.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = l9f.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = l9f.h(parcel, readInt25);
                            break;
                        case 5:
                            erdVar = (erd) l9f.g(parcel, readInt25, erd.CREATOR);
                            break;
                        case 6:
                            str47 = l9f.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = l9f.a(parcel, readInt25);
                            break;
                        default:
                            l9f.y(parcel, readInt25);
                            break;
                    }
                }
                l9f.m(parcel, z44);
                return new wwd(str43, str44, str45, str46, erdVar, str47, bundle2);
            case 25:
                int z45 = l9f.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = l9f.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        l9f.y(parcel, readInt26);
                    } else {
                        str2 = l9f.h(parcel, readInt26);
                    }
                }
                l9f.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = l9f.z(parcel);
                qe4 qe4Var = null;
                osf osfVar = null;
                zlc zlcVar = null;
                mxf mxfVar = null;
                gld gldVar = null;
                sld sldVar = null;
                xuf xufVar = null;
                lmd lmdVar = null;
                c75 c75Var = null;
                pnd pndVar = null;
                bqd bqdVar = null;
                wmd wmdVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            qe4Var = (qe4) l9f.g(parcel, readInt27, qe4.CREATOR);
                            break;
                        case 3:
                            osfVar = (osf) l9f.g(parcel, readInt27, osf.CREATOR);
                            break;
                        case 4:
                            zlcVar = (zlc) l9f.g(parcel, readInt27, zlc.CREATOR);
                            break;
                        case 5:
                            mxfVar = (mxf) l9f.g(parcel, readInt27, mxf.CREATOR);
                            break;
                        case 6:
                            gldVar = (gld) l9f.g(parcel, readInt27, gld.CREATOR);
                            break;
                        case 7:
                            sldVar = (sld) l9f.g(parcel, readInt27, sld.CREATOR);
                            break;
                        case '\b':
                            xufVar = (xuf) l9f.g(parcel, readInt27, xuf.CREATOR);
                            break;
                        case '\t':
                            lmdVar = (lmd) l9f.g(parcel, readInt27, lmd.CREATOR);
                            break;
                        case '\n':
                            c75Var = (c75) l9f.g(parcel, readInt27, c75.CREATOR);
                            break;
                        case 11:
                            pndVar = (pnd) l9f.g(parcel, readInt27, pnd.CREATOR);
                            break;
                        case '\f':
                            bqdVar = (bqd) l9f.g(parcel, readInt27, bqd.CREATOR);
                            break;
                        case '\r':
                            wmdVar = (wmd) l9f.g(parcel, readInt27, wmd.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt27);
                            break;
                    }
                }
                l9f.m(parcel, z46);
                return new g60(qe4Var, osfVar, zlcVar, mxfVar, gldVar, sldVar, xufVar, lmdVar, c75Var, pndVar, bqdVar, wmdVar);
            case 27:
                int z47 = l9f.z(parcel);
                String str48 = null;
                String str49 = null;
                ArrayList arrayList16 = null;
                String str50 = null;
                Uri uri = null;
                String str51 = null;
                String str52 = null;
                Boolean bool2 = null;
                Boolean bool3 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt28 = parcel.readInt();
                    switch ((char) readInt28) {
                        case 2:
                            str48 = l9f.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = l9f.h(parcel, readInt28);
                            break;
                        case 4:
                            l9f.l(parcel, readInt28, l8d.CREATOR);
                            break;
                        case 5:
                            arrayList16 = l9f.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = l9f.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) l9f.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = l9f.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = l9f.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = l9f.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = l9f.o(parcel, readInt28);
                            break;
                        default:
                            l9f.y(parcel, readInt28);
                            break;
                    }
                }
                l9f.m(parcel, z47);
                return new vs(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = l9f.z(parcel);
                long j15 = Long.MAX_VALUE;
                boolean z49 = false;
                boolean z50 = false;
                boolean z51 = false;
                boolean z52 = false;
                LocationRequest locationRequest = null;
                ArrayList arrayList17 = null;
                String str53 = null;
                String str54 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt29 = parcel.readInt();
                    char c13 = (char) readInt29;
                    if (c13 == 1) {
                        locationRequest = (LocationRequest) l9f.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = l9f.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = l9f.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = l9f.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = l9f.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = l9f.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = l9f.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = l9f.w(parcel, readInt29);
                                break;
                            default:
                                l9f.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = l9f.l(parcel, readInt29, pl2.CREATOR);
                    }
                }
                l9f.m(parcel, z48);
                return new b4e(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = l9f.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = l9f.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        l9f.y(parcel, readInt30);
                    } else {
                        str55 = l9f.h(parcel, readInt30);
                    }
                }
                l9f.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new tvd[i];
            case 1:
                return new nz6[i];
            case 2:
                return new jk2[i];
            case 3:
                return new xk5[i];
            case 4:
                return new nkd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new ns2[i];
            case 7:
                return new h60[i];
            case 8:
                return new ea[i];
            case 9:
                return new pz6[i];
            case 10:
                return new txd[i];
            case 11:
                return new rz6[i];
            case 12:
                return new h07[i];
            case 13:
                return new jyd[i];
            case 14:
                return new i07[i];
            case 15:
                return new j07[i];
            case 16:
                return new n67[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new kwd[i];
            case 19:
                return new l84[i];
            case 20:
                return new xf0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new l56[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new wwd[i];
            case 25:
                return new Scope[i];
            case 26:
                return new g60[i];
            case 27:
                return new vs[i];
            case 28:
                return new b4e[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
