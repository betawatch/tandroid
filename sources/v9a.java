// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class v9a implements Runnable {
    public final /* synthetic */ v8a H;
    public final /* synthetic */ long I;
    public final /* synthetic */ long J;
    public final /* synthetic */ long K;
    public final /* synthetic */ ha7 L;
    public final /* synthetic */ boolean M;
    public final /* synthetic */ Object N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ l5 e;
    public final /* synthetic */ z77 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ z77 n;
    public final /* synthetic */ z77 r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ int w;
    public final /* synthetic */ e0d x;
    public final /* synthetic */ nu1 y;

    public /* synthetic */ v9a(int i, int i2, long j, long j2, long j3, long j4, l5 l5Var, nu1 nu1Var, z77 z77Var, z77 z77Var2, z77 z77Var3, ha7 ha7Var, v8a v8aVar, e0d e0dVar, bmf bmfVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, boolean z, boolean z2, boolean z3) {
        this.N = bmfVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = l5Var;
        this.O = str2;
        this.P = photo;
        this.Q = charSequence;
        this.f = z77Var;
        this.h = z;
        this.n = z77Var2;
        this.r = z77Var3;
        this.R = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = e0dVar;
        this.y = nu1Var;
        this.H = v8aVar;
        this.I = j2;
        this.J = j3;
        this.K = j4;
        this.L = ha7Var;
        this.M = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0472  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        Object[] objArr;
        File file;
        boolean z2;
        String str;
        final int i;
        l5 l5Var;
        boolean z3;
        String str2;
        TLRPC.TL_document tL_document;
        final bmf bmfVar;
        final TLRPC.TL_document tL_document2;
        Bitmap bitmap;
        final String str3;
        String str4;
        TLRPC.PhotoSize m;
        boolean z4;
        String str5;
        qvb qvbVar;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        Object obj = this.R;
        Object obj2 = this.Q;
        Object obj3 = this.P;
        Object obj4 = this.O;
        Object obj5 = this.N;
        switch (b) {
            case 0:
                woc wocVar = (woc) obj5;
                TLRPC.TL_document tL_document3 = (TLRPC.TL_document) obj4;
                HashMap hashMap = (HashMap) obj3;
                gba gbaVar = (gba) obj2;
                tn8 tn8Var = (tn8) obj;
                z77 z77Var = this.f;
                l5 l5Var2 = this.e;
                String str6 = this.b;
                if (z77Var != null || wocVar != null) {
                    hba.B(l5Var2.a).s(z77Var, wocVar, null, null, tL_document3, str6, null, hashMap, false, gbaVar.u, null);
                    break;
                } else {
                    fba f = fba.f(tL_document3, null, str6, this.c, this.n, this.r, gbaVar.d, gbaVar.i, hashMap, this.h, this.d, this.w, 0, null, gbaVar.u);
                    f.H = this.x;
                    f.J = this.y;
                    f.K = this.H;
                    if (this.s) {
                        f.Q = this.I;
                    }
                    f.L = this.M;
                    f.S = this.J;
                    f.T = this.K;
                    f.V = this.L;
                    f.k = gbaVar.B;
                    f.j = tn8Var;
                    hba.B(l5Var2.a).q0(f);
                    break;
                }
            default:
                bmf bmfVar2 = (bmf) obj5;
                String str7 = (String) obj4;
                TLRPC.Photo photo = (TLRPC.Photo) obj3;
                CharSequence charSequence = (CharSequence) obj2;
                final ArrayList arrayList = (ArrayList) obj;
                String str8 = this.b;
                if (bmfVar2 == null) {
                    bmfVar2 = hba.n(0L, str8);
                }
                final long j = this.c;
                boolean B = nth.B(j);
                if (bmfVar2 == null || !bmfVar2.s) {
                    z = false;
                    objArr = false;
                } else {
                    objArr = false;
                    z = true;
                }
                l5 l5Var3 = this.e;
                final z77 z77Var2 = this.f;
                final z77 z77Var3 = this.n;
                long j2 = 0;
                final z77 z77Var4 = this.r;
                final boolean z5 = this.s;
                Object[] objArr2 = objArr;
                final int i5 = this.w;
                final e0d e0dVar = this.x;
                final nu1 nu1Var = this.y;
                final v8a v8aVar = this.H;
                final long j3 = this.J;
                final long j4 = this.K;
                final ha7 ha7Var = this.L;
                if (bmfVar2 == null && !str8.endsWith("mp4") && !z) {
                    hba.T(l5Var3, str8, str8, null, null, j, z77Var3, z77Var4, e0dVar, nu1Var, arrayList, z77Var2, null, false, charSequence, z5, i5, null, this.M, v8aVar, 0L, false, j3, j4, ha7Var, null, -1);
                    break;
                } else {
                    File file2 = new File(str8);
                    StringBuilder t = of4.t(str8);
                    t.append(file2.length());
                    t.append("_");
                    t.append(file2.lastModified());
                    String sb = t.toString();
                    if (bmfVar2 != null) {
                        if (!z) {
                            StringBuilder sb2 = new StringBuilder(sb);
                            sb2.append(bmfVar2.r);
                            sb2.append("_");
                            sb2.append(bmfVar2.a);
                            sb2.append("_");
                            sb2.append(bmfVar2.b);
                            sb2.append(bmfVar2.u ? "_m" : "");
                            sb = sb2.toString();
                            if (bmfVar2.k != bmfVar2.h) {
                                StringBuilder l = c50.l(sb, "_");
                                l.append(bmfVar2.k);
                                sb = l.toString();
                            }
                        }
                        long j5 = bmfVar2.a;
                        if (j5 >= 0) {
                            j2 = j5;
                        }
                    }
                    long j6 = j2;
                    int i6 = this.d;
                    if (!B && i6 == 0 && (bmfVar2 == null || (bmfVar2.B == null && bmfVar2.C == null && bmfVar2.H == null && bmfVar2.I == null))) {
                        wi7 c0 = wi7.c0(l5Var3.a);
                        if (B) {
                            file = file2;
                            i4 = 5;
                        } else {
                            file = file2;
                            i4 = 2;
                        }
                        Object[] i0 = c0.i0(i4, sb);
                        if (i0 != null) {
                            Object obj6 = i0[objArr2 == true ? 1 : 0];
                            if (obj6 instanceof TLRPC.TL_document) {
                                TLRPC.TL_document tL_document4 = (TLRPC.TL_document) obj6;
                                String str9 = (String) i0[1];
                                i = i6;
                                str = "_";
                                z2 = z;
                                hba.v(l5Var3, B, tL_document4, str8, null, j6, false);
                                l5Var = l5Var3;
                                z3 = B;
                                str8 = str8;
                                tL_document = tL_document4;
                                str2 = str9;
                                if (tL_document != null) {
                                    bitmap = hba.r(str8, j6, null, false);
                                    if (bitmap == null) {
                                        bitmap = hba.q(1, str8);
                                    }
                                    int i7 = (z3 || i != 0) ? 90 : 320;
                                    float f2 = i7;
                                    TLRPC.PhotoSize V = sq5.V(bitmap, f2, f2, i7 > 90 ? 80 : 55, z3);
                                    if (bitmap == null || V == null) {
                                        z4 = z2;
                                        str5 = null;
                                    } else {
                                        z4 = z2;
                                        if (!z4) {
                                            str5 = null;
                                            bitmap = null;
                                        } else if (z3) {
                                            bitmap = Bitmap.createScaledBitmap(bitmap, 90, 90, true);
                                            Utilities.blurBitmap(bitmap, 7);
                                            Utilities.blurBitmap(bitmap, 7);
                                            Utilities.blurBitmap(bitmap, 7);
                                            StringBuilder sb3 = new StringBuilder();
                                            sb3.append(V.location.volume_id);
                                            sb3.append(str);
                                            str5 = String.format(loa.l(sb3, V.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (pm.u / pm.p)), Integer.valueOf((int) (pm.u / pm.p)));
                                        } else {
                                            Utilities.blurBitmap(bitmap, 3);
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append(V.location.volume_id);
                                            sb4.append(str);
                                            str5 = String.format(loa.l(sb4, V.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (pm.u / pm.p)), Integer.valueOf((int) (pm.u / pm.p)));
                                        }
                                    }
                                    TLRPC.TL_document tL_document5 = new TLRPC.TL_document();
                                    if (V != null) {
                                        tL_document5.thumbs.add(V);
                                        tL_document5.flags |= 1;
                                    }
                                    tL_document5.file_reference = new byte[0];
                                    tL_document5.mime_type = "video/mp4";
                                    zhf.h(l5Var.a).u(false);
                                    if (!z3) {
                                        qvbVar = new qvb();
                                        qvbVar.supports_streaming = true;
                                    } else if (gg7.w1(l5Var.a).c1(Integer.valueOf((int) (j & 4294967295L))) != null) {
                                        qvbVar = new TLRPC.TL_documentAttributeVideo_layer159();
                                    }
                                    qvbVar.round_message = z4;
                                    if (z4 && !z3 && bmfVar2 != null) {
                                        qvbVar.display_metadata = bmfVar2.t;
                                    }
                                    tL_document5.attributes.add(qvbVar);
                                    if (bmfVar2 != null) {
                                        if (bmfVar2.P) {
                                            qvbVar.w = bmfVar2.k;
                                            qvbVar.h = bmfVar2.l;
                                            qvbVar.duration = bmfVar2.r / 1000.0d;
                                            tL_document5.size = bmfVar2.q;
                                        } else if (bmfVar2.b()) {
                                            if (bmfVar2.u) {
                                                tL_document5.attributes.add(new kvb());
                                                hba.w(str8, qvbVar, bmfVar2);
                                                bmfVar2.h = qvbVar.w;
                                                bmfVar2.i = qvbVar.h;
                                            } else {
                                                qvbVar.duration = bmfVar2.r / 1000.0d;
                                            }
                                            int i8 = bmfVar2.g;
                                            wr6 wr6Var = bmfVar2.I;
                                            if (wr6Var != null) {
                                                i2 = wr6Var.i;
                                                i3 = wr6Var.j;
                                            } else {
                                                i2 = bmfVar2.k;
                                                i3 = bmfVar2.l;
                                            }
                                            if (i8 == 90 || i8 == 270) {
                                                qvbVar.w = i3;
                                                qvbVar.h = i2;
                                            } else {
                                                qvbVar.w = i2;
                                                qvbVar.h = i3;
                                            }
                                            tL_document5.size = bmfVar2.q;
                                        }
                                        str3 = str5;
                                        tL_document2 = tL_document5;
                                        bmfVar = bmfVar2;
                                    }
                                    if (file.exists()) {
                                        tL_document5.size = (int) file.length();
                                    }
                                    hba.w(str8, qvbVar, null);
                                    str3 = str5;
                                    tL_document2 = tL_document5;
                                    bmfVar = bmfVar2;
                                } else {
                                    boolean z6 = z2;
                                    String str10 = str;
                                    if (tL_document.thumbs.isEmpty()) {
                                        Bitmap r = hba.r(str8, j6, null, false);
                                        Bitmap q = r == null ? hba.q(1, str8) : r;
                                        int i9 = (z3 || i != 0) ? 90 : 320;
                                        float f3 = i9;
                                        TLRPC.PhotoSize V2 = sq5.V(q, f3, f3, i9 > 90 ? 80 : 55, z3);
                                        if (q == null || V2 == null) {
                                            bmfVar = bmfVar2;
                                        } else if (z6) {
                                            if (z3) {
                                                q = Bitmap.createScaledBitmap(q, 90, 90, true);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                StringBuilder sb5 = new StringBuilder();
                                                sb5.append(V2.location.volume_id);
                                                sb5.append(str10);
                                                str4 = String.format(loa.l(sb5, V2.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (pm.u / pm.p)), Integer.valueOf((int) (pm.u / pm.p)));
                                                bmfVar = bmfVar2;
                                            } else {
                                                Utilities.blurBitmap(q, 3);
                                                StringBuilder sb6 = new StringBuilder();
                                                bmfVar = bmfVar2;
                                                sb6.append(V2.location.volume_id);
                                                sb6.append(str10);
                                                str4 = String.format(loa.l(sb6, V2.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (pm.u / pm.p)), Integer.valueOf((int) (pm.u / pm.p)));
                                            }
                                            if (V2 != null) {
                                                tL_document.thumbs.add(V2);
                                                tL_document.flags |= 1;
                                            }
                                            str3 = str4;
                                            tL_document2 = tL_document;
                                            bitmap = q;
                                        } else {
                                            bmfVar = bmfVar2;
                                            q = null;
                                        }
                                        str4 = null;
                                        if (V2 != null) {
                                        }
                                        str3 = str4;
                                        tL_document2 = tL_document;
                                        bitmap = q;
                                    } else {
                                        bmfVar = bmfVar2;
                                        tL_document2 = tL_document;
                                        bitmap = null;
                                        str3 = null;
                                    }
                                }
                                m = sq5.m(str7);
                                if (m == null && photo != null) {
                                    m = new pq5(photo);
                                }
                                if (bmfVar != null && bmfVar.b()) {
                                    File file3 = new File(le4.B(4), "-2147483648_" + oia.p() + ".mp4");
                                    oia.z();
                                    str8 = file3.getAbsolutePath();
                                }
                                final String str11 = str8;
                                final HashMap hashMap2 = new HashMap();
                                final String charSequence2 = charSequence != null ? charSequence.toString() : "";
                                hashMap2.put("originalPath", sb);
                                if (str2 != null) {
                                    hashMap2.put("parentObject", str2);
                                }
                                final boolean z7 = this.h;
                                final long j7 = this.I;
                                final TLRPC.PhotoSize photoSize = m;
                                final String str12 = str2;
                                final l5 l5Var4 = l5Var;
                                final Bitmap bitmap2 = bitmap;
                                pm.h3(new Runnable() { // from class: daa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str13;
                                        Bitmap bitmap3 = bitmap2;
                                        if (bitmap3 != null && (str13 = str3) != null) {
                                            sq5.z().L(new BitmapDrawable(bitmap3), str13, false);
                                        }
                                        z77 z77Var5 = z77Var2;
                                        l5 l5Var5 = l5Var4;
                                        bmf bmfVar3 = bmfVar;
                                        TLRPC.TL_document tL_document6 = tL_document2;
                                        String str14 = str11;
                                        TLRPC.PhotoSize photoSize2 = photoSize;
                                        HashMap hashMap3 = hashMap2;
                                        boolean z8 = z7;
                                        String str15 = str12;
                                        if (z77Var5 != null) {
                                            hba.B(l5Var5.a).s(z77Var5, null, null, bmfVar3, tL_document6, str14, photoSize2, hashMap3, false, z8, str15);
                                            return;
                                        }
                                        fba f4 = fba.f(tL_document6, bmfVar3, str14, j, z77Var3, z77Var4, charSequence2, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                                        f4.H = e0dVar;
                                        f4.J = nu1Var;
                                        f4.K = v8aVar;
                                        f4.Q = j7;
                                        f4.o = photoSize2;
                                        f4.S = j3;
                                        f4.T = j4;
                                        f4.V = ha7Var;
                                        f4.L = false;
                                        hba.B(l5Var5.a).q0(f4);
                                    }
                                });
                                break;
                            }
                        }
                    } else {
                        file = file2;
                    }
                    z2 = z;
                    str = "_";
                    i = i6;
                    l5Var = l5Var3;
                    z3 = B;
                    str2 = null;
                    tL_document = null;
                    if (tL_document != null) {
                    }
                    m = sq5.m(str7);
                    if (m == null) {
                        m = new pq5(photo);
                    }
                    if (bmfVar != null) {
                        File file32 = new File(le4.B(4), "-2147483648_" + oia.p() + ".mp4");
                        oia.z();
                        str8 = file32.getAbsolutePath();
                    }
                    final String str112 = str8;
                    final HashMap hashMap22 = new HashMap();
                    final String charSequence22 = charSequence != null ? charSequence.toString() : "";
                    hashMap22.put("originalPath", sb);
                    if (str2 != null) {
                    }
                    final boolean z72 = this.h;
                    final long j72 = this.I;
                    final TLRPC.PhotoSize photoSize2 = m;
                    final String str122 = str2;
                    final l5 l5Var42 = l5Var;
                    final Bitmap bitmap22 = bitmap;
                    pm.h3(new Runnable() { // from class: daa
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str13;
                            Bitmap bitmap3 = bitmap22;
                            if (bitmap3 != null && (str13 = str3) != null) {
                                sq5.z().L(new BitmapDrawable(bitmap3), str13, false);
                            }
                            z77 z77Var5 = z77Var2;
                            l5 l5Var5 = l5Var42;
                            bmf bmfVar3 = bmfVar;
                            TLRPC.TL_document tL_document6 = tL_document2;
                            String str14 = str112;
                            TLRPC.PhotoSize photoSize22 = photoSize2;
                            HashMap hashMap3 = hashMap22;
                            boolean z8 = z72;
                            String str15 = str122;
                            if (z77Var5 != null) {
                                hba.B(l5Var5.a).s(z77Var5, null, null, bmfVar3, tL_document6, str14, photoSize22, hashMap3, false, z8, str15);
                                return;
                            }
                            fba f4 = fba.f(tL_document6, bmfVar3, str14, j, z77Var3, z77Var4, charSequence22, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                            f4.H = e0dVar;
                            f4.J = nu1Var;
                            f4.K = v8aVar;
                            f4.Q = j72;
                            f4.o = photoSize22;
                            f4.S = j3;
                            f4.T = j4;
                            f4.V = ha7Var;
                            f4.L = false;
                            hba.B(l5Var5.a).q0(f4);
                        }
                    });
                }
                break;
        }
    }

    public /* synthetic */ v9a(z77 z77Var, woc wocVar, l5 l5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, gba gbaVar, long j, z77 z77Var2, z77 z77Var3, boolean z, int i, int i2, e0d e0dVar, nu1 nu1Var, v8a v8aVar, boolean z2, long j2, boolean z3, long j3, long j4, ha7 ha7Var, tn8 tn8Var) {
        this.f = z77Var;
        this.N = wocVar;
        this.e = l5Var;
        this.O = tL_document;
        this.b = str;
        this.P = hashMap;
        this.Q = gbaVar;
        this.c = j;
        this.n = z77Var2;
        this.r = z77Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = e0dVar;
        this.y = nu1Var;
        this.H = v8aVar;
        this.s = z2;
        this.I = j2;
        this.M = z3;
        this.J = j3;
        this.K = j4;
        this.L = ha7Var;
        this.R = tn8Var;
    }
}
