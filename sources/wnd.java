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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wnd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ wnd(byte b) {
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
                int z = y0f.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        y0f.y(parcel, readInt);
                    } else {
                        i = y0f.u(parcel, readInt);
                    }
                }
                y0f.m(parcel, z);
                return new qnd(i);
            case 1:
                int z2 = y0f.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = y0f.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = y0f.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = y0f.n(parcel, readInt2);
                    } else if (c != 5) {
                        y0f.y(parcel, readInt2);
                    } else {
                        z4 = y0f.n(parcel, readInt2);
                    }
                }
                y0f.m(parcel, z2);
                return new mu6(j2, j3, z3, z4);
            case 2:
                int z5 = y0f.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) y0f.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = y0f.q(parcel, readInt3);
                            break;
                        case 4:
                            f = y0f.r(parcel, readInt3);
                            break;
                        case 5:
                            i = y0f.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = y0f.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = y0f.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = y0f.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = y0f.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = y0f.l(parcel, readInt3, q38.CREATOR);
                            break;
                        default:
                            y0f.y(parcel, readInt3);
                            break;
                    }
                }
                y0f.m(parcel, z5);
                hi2 hi2Var = new hi2();
                hi2Var.a = latLng;
                hi2Var.b = d;
                hi2Var.c = f;
                hi2Var.d = i;
                hi2Var.e = i2;
                hi2Var.f = f2;
                hi2Var.h = z6;
                hi2Var.n = z7;
                hi2Var.r = arrayList2;
                return hi2Var;
            case 3:
                int z8 = y0f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = y0f.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = y0f.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        y0f.y(parcel, readInt4);
                    } else {
                        i = y0f.u(parcel, readInt4);
                    }
                }
                y0f.m(parcel, z8);
                return new mf5(i, str9, bArr);
            case 4:
                int z9 = y0f.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) y0f.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        y0f.y(parcel, readInt5);
                    } else {
                        i = y0f.u(parcel, readInt5);
                    }
                }
                y0f.m(parcel, z9);
                return new kcd(pointFArr, i);
            case 5:
                int z10 = y0f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                fub fubVar = null;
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
                            str8 = y0f.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = y0f.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = y0f.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = y0f.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = y0f.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = y0f.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = y0f.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = y0f.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = y0f.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = y0f.l(parcel, readInt6, dwc.CREATOR);
                            break;
                        case '\f':
                            fubVar = (fub) y0f.g(parcel, readInt6, fub.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = y0f.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = y0f.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = y0f.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = y0f.l(parcel, readInt6, b06.CREATOR);
                            break;
                        case 17:
                            z11 = y0f.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = y0f.l(parcel, readInt6, idc.CREATOR);
                            break;
                        case 19:
                            arrayList8 = y0f.l(parcel, readInt6, aob.CREATOR);
                            break;
                        case 20:
                            arrayList9 = y0f.l(parcel, readInt6, idc.CREATOR);
                            break;
                        default:
                            y0f.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                y0f.m(parcel, z10);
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
                commonWalletObject.w = fubVar;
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
                int z12 = y0f.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = y0f.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = y0f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = y0f.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        y0f.y(parcel, readInt7);
                    } else {
                        z13 = y0f.n(parcel, readInt7);
                    }
                }
                y0f.m(parcel, z12);
                return new lq2(i, i3, i4, z13);
            case 7:
                int z14 = y0f.z(parcel);
                nfc nfcVar = null;
                j6e j6eVar = null;
                z40 z40Var = null;
                yje yjeVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        nfcVar = (nfc) y0f.g(parcel, readInt8, nfc.CREATOR);
                    } else if (c5 == 2) {
                        j6eVar = (j6e) y0f.g(parcel, readInt8, j6e.CREATOR);
                    } else if (c5 == 3) {
                        z40Var = (z40) y0f.g(parcel, readInt8, z40.CREATOR);
                    } else if (c5 == 4) {
                        yjeVar = (yje) y0f.g(parcel, readInt8, yje.CREATOR);
                    } else if (c5 != 5) {
                        y0f.y(parcel, readInt8);
                    } else {
                        str20 = y0f.h(parcel, readInt8);
                    }
                }
                y0f.m(parcel, z14);
                return new y40(nfcVar, j6eVar, z40Var, yjeVar, str20);
            case 8:
                int z15 = y0f.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = y0f.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = y0f.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = y0f.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = y0f.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        y0f.y(parcel, readInt9);
                    } else {
                        j6 = y0f.w(parcel, readInt9);
                    }
                }
                y0f.m(parcel, z15);
                return new aa(j4, j5, str21, str22, j6);
            case 9:
                int z16 = y0f.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                hv6 hv6Var = null;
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
                            mediaInfo = (MediaInfo) y0f.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            hv6Var = (hv6) y0f.g(parcel, readInt10, hv6.CREATOR);
                            break;
                        case 4:
                            bool = y0f.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = y0f.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = y0f.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = y0f.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = y0f.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = y0f.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = y0f.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = y0f.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = y0f.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = y0f.w(parcel, readInt10);
                            break;
                        default:
                            y0f.y(parcel, readInt10);
                            break;
                    }
                }
                y0f.m(parcel, z16);
                Pattern pattern = sd1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new ou6(mediaInfo, hv6Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new ou6(mediaInfo, hv6Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = y0f.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        y0f.y(parcel, readInt11);
                    } else {
                        i = y0f.u(parcel, readInt11);
                    }
                }
                y0f.m(parcel, z17);
                return new qpd(i);
            case 11:
                int z18 = y0f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = y0f.l(parcel, readInt12, h0d.CREATOR);
                    } else if (c7 == 3) {
                        bundle = y0f.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        y0f.y(parcel, readInt12);
                    } else {
                        i = y0f.u(parcel, readInt12);
                    }
                }
                y0f.m(parcel, z18);
                return new qu6(arrayList, bundle, i);
            case 12:
                int z19 = y0f.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = y0f.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = y0f.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = y0f.l(parcel, readInt13, qu6.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = y0f.l(parcel, readInt13, h0d.CREATOR);
                    } else if (c8 != 6) {
                        y0f.y(parcel, readInt13);
                    } else {
                        d = y0f.q(parcel, readInt13);
                    }
                }
                y0f.m(parcel, z19);
                gv6 gv6Var = new gv6();
                gv6Var.a = i;
                gv6Var.b = str7;
                gv6Var.c = arrayList10;
                gv6Var.d = arrayList11;
                gv6Var.e = d;
                return gv6Var;
            case 13:
                int z20 = y0f.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = y0f.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = y0f.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = y0f.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = y0f.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        y0f.y(parcel, readInt14);
                    } else {
                        z24 = y0f.n(parcel, readInt14);
                    }
                }
                y0f.m(parcel, z20);
                return new fqd(i5, z21, z22, z23, z24);
            case 14:
                int z25 = y0f.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                gv6 gv6Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = y0f.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = y0f.h(parcel, readInt15);
                            break;
                        case 4:
                            i = y0f.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = y0f.h(parcel, readInt15);
                            break;
                        case 6:
                            gv6Var2 = (gv6) y0f.g(parcel, readInt15, gv6.CREATOR);
                            break;
                        case 7:
                            i6 = y0f.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = y0f.l(parcel, readInt15, iv6.CREATOR);
                            break;
                        case '\t':
                            i7 = y0f.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = y0f.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = y0f.n(parcel, readInt15);
                            break;
                        default:
                            y0f.y(parcel, readInt15);
                            break;
                    }
                }
                y0f.m(parcel, z25);
                hv6 hv6Var2 = new hv6();
                hv6Var2.a = str6;
                hv6Var2.b = str28;
                hv6Var2.c = i;
                hv6Var2.d = str29;
                hv6Var2.e = gv6Var2;
                hv6Var2.f = i6;
                hv6Var2.h = arrayList12;
                hv6Var2.n = i7;
                hv6Var2.r = j;
                hv6Var2.s = z26;
                return hv6Var2;
            case 15:
                int z27 = y0f.z(parcel);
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
                            mediaInfo2 = (MediaInfo) y0f.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = y0f.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = y0f.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = y0f.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = y0f.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = y0f.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = y0f.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = y0f.h(parcel, readInt16);
                            break;
                        default:
                            y0f.y(parcel, readInt16);
                            break;
                    }
                }
                y0f.m(parcel, z27);
                return new iv6(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = y0f.z(parcel);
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
                aa aaVar = null;
                shc shcVar = null;
                mu6 mu6Var = null;
                hv6 hv6Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) y0f.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = y0f.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = y0f.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = y0f.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = y0f.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = y0f.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = y0f.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = y0f.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = y0f.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = y0f.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = y0f.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = y0f.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = y0f.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = y0f.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = y0f.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = y0f.l(parcel, readInt17, iv6.CREATOR);
                            break;
                        case 18:
                            z31 = y0f.n(parcel, readInt17);
                            break;
                        case 19:
                            aaVar = (aa) y0f.g(parcel, readInt17, aa.CREATOR);
                            break;
                        case 20:
                            shcVar = (shc) y0f.g(parcel, readInt17, shc.CREATOR);
                            break;
                        case 21:
                            mu6Var = (mu6) y0f.g(parcel, readInt17, mu6.CREATOR);
                            break;
                        case 22:
                            hv6Var3 = (hv6) y0f.g(parcel, readInt17, hv6.CREATOR);
                            break;
                        default:
                            y0f.y(parcel, readInt17);
                            break;
                    }
                }
                y0f.m(parcel, z29);
                return new n17(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, aaVar, shcVar, mu6Var, hv6Var3);
            case 17:
                int z32 = y0f.z(parcel);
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
                            j12 = y0f.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = y0f.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = y0f.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = y0f.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = y0f.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = y0f.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = y0f.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = y0f.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = y0f.h(parcel, readInt18);
                            break;
                        default:
                            y0f.y(parcel, readInt18);
                            break;
                    }
                }
                y0f.m(parcel, z32);
                Pattern pattern2 = sd1.a;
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
                int z33 = y0f.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = y0f.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = y0f.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        y0f.y(parcel, readInt19);
                    } else {
                        j13 = y0f.w(parcel, readInt19);
                    }
                }
                y0f.m(parcel, z33);
                return new hod(j13, j14, z34);
            case 19:
                int z35 = y0f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        y0f.y(parcel, readInt20);
                    } else {
                        str5 = y0f.h(parcel, readInt20);
                    }
                }
                y0f.m(parcel, z35);
                w54 w54Var = new w54();
                w54Var.a = str5;
                return w54Var;
            case 20:
                int z36 = y0f.z(parcel);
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
                            i = y0f.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = y0f.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = y0f.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = y0f.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = y0f.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = y0f.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = y0f.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = y0f.h(parcel, readInt21);
                            break;
                        default:
                            y0f.y(parcel, readInt21);
                            break;
                    }
                }
                y0f.m(parcel, z36);
                oe0 oe0Var = new oe0();
                oe0Var.a = i;
                oe0Var.b = i17;
                oe0Var.c = i18;
                oe0Var.d = i19;
                oe0Var.e = i20;
                oe0Var.f = i21;
                oe0Var.h = z37;
                oe0Var.n = str4;
                return oe0Var;
            case 21:
                int z38 = y0f.z(parcel);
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
                kcd[] kcdVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = y0f.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = y0f.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = y0f.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = y0f.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = y0f.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = y0f.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = y0f.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = y0f.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) y0f.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = y0f.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = y0f.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = y0f.r(parcel, readInt22);
                            break;
                        case '\r':
                            kcdVarArr = (kcd[]) y0f.k(parcel, readInt22, kcd.CREATOR);
                            break;
                        case 14:
                            f5 = y0f.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = y0f.r(parcel, readInt22);
                            break;
                        default:
                            y0f.y(parcel, readInt22);
                            break;
                    }
                }
                y0f.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, kcdVarArr, f13);
            case 22:
                int z39 = y0f.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = y0f.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        y0f.y(parcel, readInt23);
                    } else {
                        str37 = y0f.h(parcel, readInt23);
                    }
                }
                y0f.m(parcel, z39);
                a06 a06Var = new a06();
                a06Var.a = str3;
                a06Var.b = str37;
                return a06Var;
            case 23:
                int z40 = y0f.z(parcel);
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
                            str38 = y0f.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = y0f.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = y0f.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = y0f.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = y0f.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = y0f.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = y0f.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = y0f.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = y0f.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = y0f.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = y0f.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = y0f.j(parcel, readInt24);
                            break;
                        default:
                            y0f.y(parcel, readInt24);
                            break;
                    }
                }
                y0f.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = y0f.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                ajd ajdVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = y0f.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = y0f.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = y0f.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = y0f.h(parcel, readInt25);
                            break;
                        case 5:
                            ajdVar = (ajd) y0f.g(parcel, readInt25, ajd.CREATOR);
                            break;
                        case 6:
                            str47 = y0f.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = y0f.a(parcel, readInt25);
                            break;
                        default:
                            y0f.y(parcel, readInt25);
                            break;
                    }
                }
                y0f.m(parcel, z44);
                return new tod(str43, str44, str45, str46, ajdVar, str47, bundle2);
            case 25:
                int z45 = y0f.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = y0f.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        y0f.y(parcel, readInt26);
                    } else {
                        str2 = y0f.h(parcel, readInt26);
                    }
                }
                y0f.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = y0f.z(parcel);
                nb4 nb4Var = null;
                lkf lkfVar = null;
                kec kecVar = null;
                jpf jpfVar = null;
                ddd dddVar = null;
                pdd pddVar = null;
                umf umfVar = null;
                ied iedVar = null;
                e25 e25Var = null;
                mfd mfdVar = null;
                xhd xhdVar = null;
                ted tedVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            nb4Var = (nb4) y0f.g(parcel, readInt27, nb4.CREATOR);
                            break;
                        case 3:
                            lkfVar = (lkf) y0f.g(parcel, readInt27, lkf.CREATOR);
                            break;
                        case 4:
                            kecVar = (kec) y0f.g(parcel, readInt27, kec.CREATOR);
                            break;
                        case 5:
                            jpfVar = (jpf) y0f.g(parcel, readInt27, jpf.CREATOR);
                            break;
                        case 6:
                            dddVar = (ddd) y0f.g(parcel, readInt27, ddd.CREATOR);
                            break;
                        case 7:
                            pddVar = (pdd) y0f.g(parcel, readInt27, pdd.CREATOR);
                            break;
                        case '\b':
                            umfVar = (umf) y0f.g(parcel, readInt27, umf.CREATOR);
                            break;
                        case '\t':
                            iedVar = (ied) y0f.g(parcel, readInt27, ied.CREATOR);
                            break;
                        case '\n':
                            e25Var = (e25) y0f.g(parcel, readInt27, e25.CREATOR);
                            break;
                        case 11:
                            mfdVar = (mfd) y0f.g(parcel, readInt27, mfd.CREATOR);
                            break;
                        case '\f':
                            xhdVar = (xhd) y0f.g(parcel, readInt27, xhd.CREATOR);
                            break;
                        case '\r':
                            tedVar = (ted) y0f.g(parcel, readInt27, ted.CREATOR);
                            break;
                        default:
                            y0f.y(parcel, readInt27);
                            break;
                    }
                }
                y0f.m(parcel, z46);
                return new x40(nb4Var, lkfVar, kecVar, jpfVar, dddVar, pddVar, umfVar, iedVar, e25Var, mfdVar, xhdVar, tedVar);
            case 27:
                int z47 = y0f.z(parcel);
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
                            str48 = y0f.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = y0f.h(parcel, readInt28);
                            break;
                        case 4:
                            y0f.l(parcel, readInt28, h0d.CREATOR);
                            break;
                        case 5:
                            arrayList16 = y0f.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = y0f.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) y0f.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = y0f.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = y0f.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = y0f.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = y0f.o(parcel, readInt28);
                            break;
                        default:
                            y0f.y(parcel, readInt28);
                            break;
                    }
                }
                y0f.m(parcel, z47);
                return new wr(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = y0f.z(parcel);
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
                        locationRequest = (LocationRequest) y0f.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = y0f.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = y0f.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = y0f.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = y0f.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = y0f.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = y0f.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = y0f.w(parcel, readInt29);
                                break;
                            default:
                                y0f.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = y0f.l(parcel, readInt29, nj2.CREATOR);
                    }
                }
                y0f.m(parcel, z48);
                return new wvd(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = y0f.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = y0f.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        y0f.y(parcel, readInt30);
                    } else {
                        str55 = y0f.h(parcel, readInt30);
                    }
                }
                y0f.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new qnd[i];
            case 1:
                return new mu6[i];
            case 2:
                return new hi2[i];
            case 3:
                return new mf5[i];
            case 4:
                return new kcd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new lq2[i];
            case 7:
                return new y40[i];
            case 8:
                return new aa[i];
            case 9:
                return new ou6[i];
            case 10:
                return new qpd[i];
            case 11:
                return new qu6[i];
            case 12:
                return new gv6[i];
            case 13:
                return new fqd[i];
            case 14:
                return new hv6[i];
            case 15:
                return new iv6[i];
            case 16:
                return new n17[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new hod[i];
            case 19:
                return new w54[i];
            case 20:
                return new oe0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new a06[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new tod[i];
            case 25:
                return new Scope[i];
            case 26:
                return new x40[i];
            case 27:
                return new wr[i];
            case 28:
                return new wvd[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
