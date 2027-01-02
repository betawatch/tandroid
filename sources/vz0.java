// default package

import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
import android.text.TextUtils;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vz0 implements ipf {
    public final /* synthetic */ byte a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;

    public vz0(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.d = new Object();
                this.e = new cu(0);
                break;
            default:
                this.d = ByteBuffer.allocateDirect(2048).order(ByteOrder.nativeOrder());
                this.e = new float[4];
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0180 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vz0 e(int i, String str) {
        int i2;
        int i3;
        int i4;
        hd7 hd7Var;
        int i5;
        int i6;
        int i7;
        int i8;
        hd7 hd7Var2;
        int[] iArr;
        int indexOf;
        int i9;
        int indexOf2;
        String str2 = str;
        hd7 hd7Var3 = null;
        if (str2 == null) {
            return null;
        }
        int i10 = 0;
        int i11 = 1;
        if (!str2.startsWith("@") || (indexOf2 = str2.indexOf("^")) < 0) {
            i2 = 0;
        } else {
            i2 = Utilities.A(str2.substring(1, indexOf2)).intValue();
            str2 = str2.substring(indexOf2 + 1);
        }
        vz0 vz0Var = new vz0(i, i2);
        String[] split = str2.split(";");
        int i12 = 0;
        while (i12 < split.length) {
            String str3 = split[i12];
            if (str3 == null || str3.isEmpty() || str3.charAt(i10) != '#') {
                i3 = i10;
                i4 = i11;
            } else {
                boolean z = (str3.length() <= i11 || str3.charAt(i11) != 'H') ? i10 : i11;
                int i13 = z != 0 ? 2 : i11;
                if (str3.length() <= i13 || str3.charAt(i13) != '[' || (indexOf = str3.indexOf(93)) <= i13) {
                    i6 = i10;
                    i7 = i6;
                } else {
                    String substring = str3.substring(i13 + 1, indexOf);
                    if (substring.contains(",")) {
                        String[] split2 = substring.split(",");
                        i7 = Utilities.A(split2[i10]).intValue();
                        i9 = Utilities.A(split2[i11]).intValue();
                    } else {
                        i7 = Utilities.A(substring).intValue();
                        i9 = i10;
                    }
                    int i14 = indexOf + 1;
                    i6 = i9;
                    i13 = i14;
                }
                int indexOf3 = str3.indexOf(123);
                if (indexOf3 < 0) {
                    hd7Var = hd7Var3;
                    i3 = i10;
                    i5 = i11;
                } else {
                    try {
                        hd7Var2 = new hd7();
                        i3 = i10;
                    } catch (Exception e) {
                        e = e;
                        i3 = i10;
                    }
                    try {
                        iArr = hd7Var2.h;
                        i8 = i11;
                    } catch (Exception e2) {
                        e = e2;
                        i8 = i11;
                        boolean z2 = i8;
                        xc4.g(e, z2);
                        i4 = z2;
                        hd7Var = null;
                        i5 = i4;
                        if (hd7Var != null) {
                        }
                        i12++;
                        i11 = i5;
                        i10 = i3;
                        hd7Var3 = null;
                    }
                    try {
                        int[] iArr2 = hd7Var2.g;
                        hd7Var2.c = Utilities.A(str3.substring(i13, indexOf3)).intValue();
                        hd7Var2.d = z;
                        hd7Var2.e = i7;
                        hd7Var2.f = i6;
                        String[] split3 = str3.substring(indexOf3 + 1, str3.length() - 1).split("@");
                        String[] split4 = split3[i3].split(",");
                        int i15 = i3;
                        while (i15 < 6) {
                            int i16 = i15 + 1;
                            iArr2[i15] = split4.length >= i16 ? Utilities.A(split4[i15]).intValue() : iArr2[i3];
                            i15 = i16;
                        }
                        if (split3.length >= 2) {
                            String[] split5 = split3[i8].split(",");
                            int i17 = i3;
                            while (i17 < 6) {
                                int i18 = i17 + 1;
                                iArr[i17] = split5.length >= i18 ? Utilities.A(split5[i17]).intValue() : iArr[i3];
                                i17 = i18;
                            }
                        } else {
                            for (int i19 = i3; i19 < 6; i19++) {
                                iArr[i19] = iArr2[i19];
                            }
                        }
                        hd7Var = hd7Var2;
                        i5 = i8;
                    } catch (Exception e3) {
                        e = e3;
                        boolean z22 = i8;
                        xc4.g(e, z22);
                        i4 = z22;
                        hd7Var = null;
                        i5 = i4;
                        if (hd7Var != null) {
                        }
                        i12++;
                        i11 = i5;
                        i10 = i3;
                        hd7Var3 = null;
                    }
                }
                if (hd7Var != null) {
                    hd7Var.b = (hd7Var.c >= 7 || i != 0) ? i3 : i5;
                    if (!hd7Var.d) {
                        ((ArrayList) vz0Var.d).add(hd7Var);
                    }
                    ((xj6) vz0Var.e).k(hd7Var.c, hd7Var);
                }
                i12++;
                i11 = i5;
                i10 = i3;
                hd7Var3 = null;
            }
            hd7Var = null;
            i5 = i4;
            if (hd7Var != null) {
            }
            i12++;
            i11 = i5;
            i10 = i3;
            hd7Var3 = null;
        }
        return vz0Var;
    }

    public static vz0 f(int i, ikd ikdVar) {
        try {
            vz0 vz0Var = new vz0(i, ikdVar.hash);
            for (int i2 = 0; i2 < ikdVar.colors.size(); i2++) {
                hd7 b = hd7.b(ikdVar.colors.get(i2));
                if (b != null) {
                    b.b = b.c < 7 && i == 0;
                    if (!b.d) {
                        ((ArrayList) vz0Var.d).add(b);
                    }
                    ((xj6) vz0Var.e).k(b.c, b);
                }
            }
            return vz0Var;
        } catch (Exception e) {
            xc4.g(e, true);
            return null;
        }
    }

    public static m4c h(cy9 cy9Var) {
        if (cy9Var.d == null) {
            n4c n4cVar = new n4c();
            ktc ktcVar = cy9Var.b;
            n4cVar.id = ktcVar.id;
            n4cVar.access_hash = ktcVar.access_hash;
            return n4cVar;
        }
        o4c o4cVar = new o4c();
        zzb zzbVar = cy9Var.d;
        o4cVar.id = zzbVar.id;
        o4cVar.parts = zzbVar.parts;
        o4cVar.md5_checksum = zzbVar.md5_checksum;
        o4cVar.file_hash = cy9Var.f;
        o4cVar.secret = cy9Var.e;
        return o4cVar;
    }

    public static void o(cy9 cy9Var, ktc ktcVar) {
        sc4.I(yhf.w0);
        File L = sc4.L(cy9Var);
        String str = cy9Var.b.dc_id + "_" + cy9Var.b.id;
        sc4.I(yhf.w0);
        File L2 = sc4.L(ktcVar);
        String str2 = ktcVar.dc_id + "_" + ktcVar.id;
        L.renameTo(L2);
        uo5.z().P(str, str2, null);
    }

    public final int a(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            hd7 hd7Var = (hd7) arrayList.get(i3);
            if (!hd7Var.d && i >= hd7Var.l(z)) {
                i2++;
            }
        }
        return i2;
    }

    public final p7a b(l9a l9aVar) {
        p7a p7aVar;
        synchronized (this.d) {
            int l = l();
            p7aVar = new p7a(l, l9aVar);
            if (this.b) {
                p7aVar.p();
            } else {
                ((cu) this.e).put(Integer.valueOf(l), p7aVar);
            }
        }
        return p7aVar;
    }

    public final void c(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Object obj = jpf.v0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.m9;
            photoViewer.n();
            boolean z = true;
            if (photoViewer.g2 == 1) {
                photoViewer.l();
                photoViewer.j8 = -1L;
            }
            af8 af8Var = photoViewer.j0;
            if (af8Var == null || !af8Var.y) {
                aof aofVar = photoViewer.J2;
                if (aofVar == null || !aofVar.c0()) {
                    z = false;
                }
            } else {
                z = af8Var.K;
            }
            this.b = z;
            if (z) {
                photoViewer.K2 = false;
                photoViewer.q1();
                photoViewer.i0.invalidate();
            }
        }
    }

    public final void d(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        rb8 rb8Var = (rb8) this.d;
        if (rb8Var != null) {
            pm.r(rb8Var);
            ((rb8) this.d).run();
        }
        Drawable[] drawableArr = PhotoViewer.m9;
        photoViewer.n();
        int i2 = photoViewer.g2;
        if (i2 == 1 && photoViewer.D2 != null) {
            Object obj = jpf.v0;
            if (i == 2) {
                photoViewer.l();
                photoViewer.j8 = photoViewer.J8;
                if (photoViewer.k8 == this.c) {
                    photoViewer.o();
                    return;
                }
                return;
            }
        }
        if (i2 == 1 || this.b) {
            photoViewer.K2 = false;
            photoViewer.s1();
        }
    }

    public final hd7 g(int i) {
        return (hd7) ((xj6) this.e).f(i);
    }

    public final int i(boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            hd7 hd7Var = (hd7) arrayList.get(i2);
            if (!hd7Var.d) {
                i = Math.max(i, hd7Var.l(z));
            }
        }
        return i;
    }

    public final int j() {
        ArrayList arrayList = (ArrayList) this.d;
        int i = i(false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            hd7 hd7Var = (hd7) arrayList.get(i2);
            if (!hd7Var.d) {
                i = Math.min(i, hd7Var.e);
            }
        }
        return i;
    }

    public final boolean k() {
        boolean z = this.b;
        ArrayList arrayList = (ArrayList) this.d;
        boolean z2 = true;
        boolean z3 = false;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((hd7) arrayList.get(i)).e > 0) {
                z2 = false;
            }
            if (((hd7) arrayList.get(i)).c < 7) {
                z3 = true;
            }
        }
        if (z && !z2) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    z2 = true;
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                if (((hd7) obj).f > 0) {
                    z2 = false;
                    break;
                }
            }
        }
        return z2 || !(z || z3);
    }

    public final int l() {
        int i;
        synchronized (this.d) {
            i = this.c;
            this.c = i + 1;
        }
        return i;
    }

    public final void m(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        if (photoViewer.J2 == null) {
            return;
        }
        if (photoViewer.g2 == 1) {
            s(0);
        }
        q(f);
    }

    public final void n(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        aof aofVar = photoViewer.J2;
        if (aofVar == null) {
            return;
        }
        if (aofVar.c0()) {
            photoViewer.K2 = false;
            photoViewer.J2.f0();
            photoViewer.i0.invalidate();
        }
        s(2);
        q(f);
        photoViewer.t3.h(false, 1.0f);
        photoViewer.g8.setProgress(f);
        photoViewer.R2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(vtc vtcVar, String str, String str2, vtc vtcVar2, String str3, ArrayList arrayList, cy9 cy9Var, ArrayList arrayList2, cy9 cy9Var2, cy9 cy9Var3, Runnable runnable, u38 u38Var) {
        p4c p4cVar;
        ttc ttcVar;
        p4c p4cVar2;
        int i;
        boolean z = this.b;
        i48 i48Var = (i48) this.e;
        if (!TextUtils.isEmpty(str2)) {
            p4cVar = new p4c();
            p4cVar.type = vtcVar.type;
            ll2 l1 = i48Var.l1(pm.k1(str2));
            itc itcVar = new itc();
            p4cVar.data = itcVar;
            itcVar.data = (byte[]) l1.d;
            itcVar.data_hash = (byte[]) l1.e;
            itcVar.secret = (byte[]) l1.b;
        } else if (TextUtils.isEmpty(str)) {
            p4cVar = null;
        } else {
            kuc kucVar = (kuc) this.d;
            if (kucVar == kuc.d) {
                stc stcVar = new stc();
                stcVar.email = str;
                ttcVar = stcVar;
            } else {
                if (kucVar != kuc.s) {
                    return;
                }
                ttc ttcVar2 = new ttc();
                ttcVar2.phone = str;
                ttcVar = ttcVar2;
            }
            p4c p4cVar3 = new p4c();
            p4cVar3.type = vtcVar.type;
            p4cVar3.plain_data = ttcVar;
            p4cVar = p4cVar3;
        }
        if (!z && p4cVar == null) {
            if (u38Var != null) {
                u38Var.R(null, null);
                return;
            }
            return;
        }
        if (vtcVar2 != null) {
            p4c p4cVar4 = new p4c();
            p4cVar4.type = vtcVar2.type;
            if (!TextUtils.isEmpty(str3)) {
                ll2 l12 = i48Var.l1(pm.k1(str3));
                itc itcVar2 = new itc();
                p4cVar4.data = itcVar2;
                itcVar2.data = (byte[]) l12.d;
                itcVar2.data_hash = (byte[]) l12.e;
                itcVar2.secret = (byte[]) l12.b;
            }
            if (cy9Var2 != null) {
                p4cVar4.front_side = h(cy9Var2);
            }
            if (cy9Var3 != null) {
                p4cVar4.reverse_side = h(cy9Var3);
            }
            if (cy9Var != null) {
                p4cVar4.selfie = h(cy9Var);
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                p4cVar4.flags |= 64;
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    p4cVar4.translation.add(h((cy9) arrayList2.get(i2)));
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                p4cVar4.flags |= 16;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    p4cVar4.files.add(h((cy9) arrayList.get(i3)));
                }
            }
            if (!z) {
                p4cVar2 = p4cVar4;
                fyd fydVar = new fyd();
                fydVar.value = p4cVar;
                fydVar.secure_secret_id = i48Var.f1;
                i = ((e) i48Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(fydVar, new r38(this, u38Var, str, fydVar, vtcVar2, vtcVar, arrayList, cy9Var, cy9Var2, cy9Var3, arrayList2, str2, str3, runnable, this, p4cVar2));
            }
            p4cVar = p4cVar4;
        }
        p4cVar2 = null;
        fyd fydVar2 = new fyd();
        fydVar2.value = p4cVar;
        fydVar2.secure_secret_id = i48Var.f1;
        i = ((e) i48Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(fydVar2, new r38(this, u38Var, str, fydVar2, vtcVar2, vtcVar, arrayList, cy9Var, cy9Var2, cy9Var3, arrayList2, str2, str3, runnable, this, p4cVar2));
    }

    public final void q(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        this.c = (int) (photoViewer.w8 * f);
        byte b = 2;
        if (yda.o() != 2) {
            if (((rb8) this.d) == null) {
                rb8 rb8Var = new rb8(this, b);
                this.d = rb8Var;
                pm.i3(rb8Var, 100L);
                return;
            }
            return;
        }
        photoViewer.D1(this.c);
        if (photoViewer.g2 == 1) {
            long j = this.c;
            photoViewer.l8 = j;
            if (photoViewer.k8 != j) {
                photoViewer.k8 = -1L;
            }
        }
        this.d = null;
    }

    public final int r(float[] fArr) {
        float[] fArr2 = (float[]) this.e;
        ByteBuffer byteBuffer = (ByteBuffer) this.d;
        if (this.c == 0) {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            int i = iArr[0];
            this.c = i;
            GLES20.glBindTexture(3553, i);
            GLES20.glTexParameteri(3553, 10241, 9728);
            GLES20.glTexParameteri(3553, 10240, 9728);
            GLES20.glTexParameteri(3553, 10242, 10497);
            GLES20.glTexParameteri(3553, 10243, 33071);
        }
        boolean z = this.b;
        int i2 = 0;
        while (true) {
            if (!z) {
                System.arraycopy(fArr, 0, fArr2, 0, 4);
                byteBuffer.position(0);
                for (int i3 = 0; i3 < 512; i3++) {
                    int max = Math.max(0, Math.min(65535, Math.round(ep9.b(i3, fArr) * 2.0f * 65535.0f)));
                    byteBuffer.put((byte) (max >> 8)).put((byte) (max & jq7.d4)).put((byte) 0).put((byte) -1);
                }
                byteBuffer.position(0);
                GLES20.glBindTexture(3553, this.c);
                GLES20.glTexImage2D(3553, 0, 6408, 512, 1, 0, 6408, 5121, (ByteBuffer) this.d);
                this.b = true;
            } else {
                if (i2 >= 4) {
                    break;
                }
                z = fArr2[i2] == fArr[i2];
                i2++;
            }
        }
        return this.c;
    }

    public final void s(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        if (photoViewer.g2 == 1) {
            if (i == 0) {
                float progress = photoViewer.g8.getProgress();
                photoViewer.K8 = progress;
                photoViewer.J8 = (long) (photoViewer.w8 * 1000.0f * progress);
            } else if (photoViewer.G1 != null) {
                if (photoViewer.g8.getLeftProgress() > photoViewer.K8 || photoViewer.g8.getRightProgress() < photoViewer.K8) {
                    photoViewer.G1.setVideoThumbVisible(false);
                    float f = photoViewer.w8 * 1000.0f;
                    if (i == 1) {
                        photoViewer.J8 = (long) (photoViewer.g8.getLeftProgress() * f);
                    } else {
                        photoViewer.J8 = (long) (photoViewer.g8.getRightProgress() * f);
                    }
                    photoViewer.j8 = -1L;
                }
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                ArrayList arrayList = (ArrayList) this.d;
                StringBuilder sb = new StringBuilder();
                int i = this.c;
                if (i != 0) {
                    sb.append("@");
                    sb.append(i);
                    sb.append("^");
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    hd7 hd7Var = (hd7) arrayList.get(i2);
                    if (i2 > 0) {
                        sb.append(";");
                    }
                    int[] iArr = hd7Var.h;
                    int[] iArr2 = hd7Var.g;
                    sb.append("#");
                    if (hd7Var.d) {
                        sb.append("H");
                    }
                    if (hd7Var.e != 0 || hd7Var.f != 0) {
                        sb.append("[");
                        sb.append(hd7Var.e);
                        sb.append(",");
                        sb.append(hd7Var.f);
                        sb.append("]");
                    }
                    sb.append(hd7Var.c);
                    sb.append("{");
                    sb.append(iArr2[0]);
                    if (iArr2[1] != iArr2[0]) {
                        sb.append(",");
                        sb.append(iArr2[1]);
                        int i3 = iArr2[2];
                        int i4 = iArr2[0];
                        if (i3 != i4 || iArr2[3] != i4) {
                            sb.append(",");
                            sb.append(iArr2[2]);
                            sb.append(",");
                            sb.append(iArr2[3]);
                            int i5 = iArr2[4];
                            int i6 = iArr2[0];
                            if (i5 != i6 || iArr2[5] != i6) {
                                sb.append(",");
                                sb.append(iArr2[4]);
                                sb.append(",");
                                sb.append(iArr2[5]);
                            }
                        }
                    }
                    if (iArr[0] != iArr2[0] || iArr[1] != iArr2[1] || iArr[2] != iArr2[2]) {
                        sb.append("@");
                        sb.append(iArr[0]);
                        if (iArr[1] != iArr[0]) {
                            sb.append(",");
                            sb.append(iArr[1]);
                            int i7 = iArr[2];
                            int i8 = iArr[0];
                            if (i7 != i8 || iArr[3] != i8) {
                                sb.append(",");
                                sb.append(iArr[2]);
                                sb.append(",");
                                sb.append(iArr[3]);
                                int i9 = iArr[4];
                                int i10 = iArr[0];
                                if (i9 != i10 || iArr[5] != i10) {
                                    sb.append(",");
                                    sb.append(iArr[4]);
                                    sb.append(",");
                                    sb.append(iArr[5]);
                                }
                            }
                        }
                    }
                    sb.append("}");
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public vz0(int i) {
        this.a = (byte) 0;
        this.d = new j8f[i];
        this.b = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vz0(int i, int i2) {
        this.a = (byte) 1;
        this.d = new ArrayList();
        this.e = new xj6();
        this.b = i;
        this.c = i2;
    }

    public vz0(i48 i48Var, kuc kucVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = i48Var;
        this.d = kucVar;
        this.b = z;
        this.c = i;
    }

    public vz0(PhotoViewer photoViewer) {
        this.a = (byte) 3;
        this.e = photoViewer;
    }
}
