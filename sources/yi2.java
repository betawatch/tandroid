// default package

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getWallPaper;
import org.telegram.ui.Cells.f;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yi2 extends tn9 {
    public final z6c c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public yi2(int i, long j, z6c z6cVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = z6cVar;
        this.h = i;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    public final void E(int i) {
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            jac jacVar = weakReference == null ? null : (jac) weakReference.get();
            if (jacVar != null) {
                jacVar.setSelected(false);
            }
        }
        this.f = i;
        g(i);
    }

    @Override // zn9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(2:46|47)|(15:49|50|51|(1:55)|56|(1:60)|61|(1:65)|66|67|(1:69)|70|(1:72)|73|(1:75))|83|66|67|(0)|70|(0)|73|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01d4, code lost:
    
        if (r10 == r14) goto L105;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0209 A[Catch: all -> 0x0252, TryCatch #7 {all -> 0x0252, blocks: (B:31:0x022e, B:33:0x0237, B:167:0x0245, B:115:0x01b6, B:132:0x01e6, B:155:0x01ee, B:136:0x0205, B:138:0x0209, B:139:0x020c, B:141:0x0210, B:142:0x0213, B:144:0x0217, B:145:0x021a, B:147:0x021e, B:148:0x0221, B:150:0x0225, B:151:0x0228, B:153:0x022c, B:135:0x01fd, B:157:0x01f3), top: B:166:0x0245, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x020c A[Catch: all -> 0x0252, TryCatch #7 {all -> 0x0252, blocks: (B:31:0x022e, B:33:0x0237, B:167:0x0245, B:115:0x01b6, B:132:0x01e6, B:155:0x01ee, B:136:0x0205, B:138:0x0209, B:139:0x020c, B:141:0x0210, B:142:0x0213, B:144:0x0217, B:145:0x021a, B:147:0x021e, B:148:0x0221, B:150:0x0225, B:151:0x0228, B:153:0x022c, B:135:0x01fd, B:157:0x01f3), top: B:166:0x0245, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0167 A[Catch: Exception -> 0x0171, all -> 0x01d7, TRY_LEAVE, TryCatch #5 {Exception -> 0x0171, blocks: (B:67:0x015b, B:69:0x0167), top: B:66:0x015b }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017d A[Catch: all -> 0x01d7, TryCatch #10 {all -> 0x01d7, blocks: (B:51:0x00e3, B:53:0x00fb, B:55:0x0105, B:56:0x0114, B:58:0x011c, B:60:0x0126, B:61:0x0136, B:63:0x013e, B:65:0x0148, B:67:0x015b, B:69:0x0167, B:70:0x0171, B:72:0x017d, B:73:0x0187, B:75:0x018b, B:161:0x01a6, B:118:0x01c2, B:120:0x01c6, B:122:0x01ca, B:124:0x01ce, B:126:0x01d2), top: B:50:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018b A[Catch: all -> 0x01d7, TRY_LEAVE, TryCatch #10 {all -> 0x01d7, blocks: (B:51:0x00e3, B:53:0x00fb, B:55:0x0105, B:56:0x0114, B:58:0x011c, B:60:0x0126, B:61:0x0136, B:63:0x013e, B:65:0x0148, B:67:0x015b, B:69:0x0167, B:70:0x0171, B:72:0x017d, B:73:0x0187, B:75:0x018b, B:161:0x01a6, B:118:0x01c2, B:120:0x01c6, B:122:0x01ca, B:124:0x01ce, B:126:0x01d2), top: B:50:0x00e3 }] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v31, types: [int] */
    /* JADX WARN: Type inference failed for: r14v32, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r14v44 */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v48 */
    /* JADX WARN: Type inference failed for: r14v50 */
    /* JADX WARN: Type inference failed for: r14v51 */
    /* JADX WARN: Type inference failed for: r14v52 */
    /* JADX WARN: Type inference failed for: r14v53 */
    /* JADX WARN: Type inference failed for: r14v54 */
    /* JADX WARN: Type inference failed for: r14v55 */
    /* JADX WARN: Type inference failed for: r14v56 */
    /* JADX WARN: Type inference failed for: r14v57 */
    /* JADX WARN: Type inference failed for: r14v58 */
    /* JADX WARN: Type inference failed for: r14v59 */
    /* JADX WARN: Type inference failed for: r14v60 */
    /* JADX WARN: Type inference failed for: r14v61 */
    /* JADX WARN: Type inference failed for: r14v9 */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        FileInputStream fileInputStream;
        byte[] bArr;
        Throwable th;
        boolean z4;
        boolean z5;
        boolean z6;
        int i2;
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        jac jacVar = (jac) vo9Var.a;
        c7c j = ((zi2) this.d.get(i)).a.j(((zi2) this.d.get(i)).c);
        if (j == null || j.b == null || j.X || !new File(j.b).exists() || j.b == null) {
            z = false;
        } else {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(new File(j.b));
                int i3 = 0;
                boolean z7 = false;
                while (true) {
                    try {
                        try {
                            int read = fileInputStream2.read(f.t3);
                            if (read == -1) {
                                fileInputStream = fileInputStream2;
                                z4 = false;
                                break;
                            }
                            int i4 = i3;
                            int i5 = 0;
                            int i6 = 0;
                            while (true) {
                                if (i5 >= read) {
                                    fileInputStream = fileInputStream2;
                                    break;
                                }
                                bArr = f.t3;
                                if (bArr[i5] == '\n') {
                                    int i7 = i5 - i6;
                                    int i8 = i7 + 1;
                                    String str = new String(bArr, i6, i7, "UTF-8");
                                    if (str.startsWith("WLS=")) {
                                        try {
                                            String substring = str.substring(4);
                                            Uri parse = Uri.parse(substring);
                                            j.e = parse.getQueryParameter("slug");
                                            j.c = uhd.d(substring).getAbsolutePath();
                                            String queryParameter4 = parse.getQueryParameter("mode");
                                            if (queryParameter4 != null) {
                                                try {
                                                    String[] split = queryParameter4.toLowerCase().split(" ");
                                                    if (split != null && split.length > 0) {
                                                        int i9 = 0;
                                                        while (true) {
                                                            bArr = split.length;
                                                            if (i9 >= bArr) {
                                                                break;
                                                            }
                                                            bArr = "blur";
                                                            String[] strArr = split;
                                                            if ("blur".equals(strArr[i9])) {
                                                                j.h = true;
                                                                break;
                                                            } else {
                                                                i9++;
                                                                split = strArr;
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    fileInputStream = fileInputStream2;
                                                    z2 = false;
                                                    try {
                                                        fileInputStream.close();
                                                        throw th;
                                                    } catch (Throwable th3) {
                                                        th.addSuppressed(th3);
                                                        throw th;
                                                    }
                                                }
                                            }
                                            if (TextUtils.isEmpty(parse.getQueryParameter("pattern"))) {
                                                fileInputStream = fileInputStream2;
                                                bArr = bArr;
                                            } else {
                                                try {
                                                    queryParameter3 = parse.getQueryParameter("bg_color");
                                                } catch (Exception unused) {
                                                }
                                                if (!TextUtils.isEmpty(queryParameter3)) {
                                                    fileInputStream = fileInputStream2;
                                                    bArr = 0;
                                                    try {
                                                        try {
                                                            j.r = Integer.parseInt(queryParameter3.substring(0, 6), 16) | (-16777216);
                                                            bArr = 13;
                                                            if (queryParameter3.length() >= 13 && cn.U1(queryParameter3.charAt(6))) {
                                                                j.s = Integer.parseInt(queryParameter3.substring(7, 13), 16) | (-16777216);
                                                            }
                                                            if (queryParameter3.length() >= 20 && cn.U1(queryParameter3.charAt(13))) {
                                                                j.w = Integer.parseInt(queryParameter3.substring(14, 20), 16) | (-16777216);
                                                            }
                                                            bArr = 27;
                                                            bArr = 27;
                                                            if (queryParameter3.length() == 27 && cn.U1(queryParameter3.charAt(20))) {
                                                                bArr = 16;
                                                                j.x = Integer.parseInt(queryParameter3.substring(21), 16) | (-16777216);
                                                            }
                                                        } catch (Exception unused2) {
                                                        }
                                                        queryParameter2 = parse.getQueryParameter("rotation");
                                                        if (!TextUtils.isEmpty(queryParameter2)) {
                                                            j.y = Utilities.z(queryParameter2).intValue();
                                                        }
                                                        queryParameter = parse.getQueryParameter("intensity");
                                                        if (!TextUtils.isEmpty(queryParameter)) {
                                                            j.H = Utilities.z(queryParameter).intValue();
                                                        }
                                                        bArr = bArr;
                                                        if (j.H == 0) {
                                                            j.H = 50;
                                                            bArr = bArr;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        th = th;
                                                        z2 = false;
                                                        fileInputStream.close();
                                                        throw th;
                                                    }
                                                }
                                                fileInputStream = fileInputStream2;
                                                queryParameter2 = parse.getQueryParameter("rotation");
                                                if (!TextUtils.isEmpty(queryParameter2)) {
                                                }
                                                queryParameter = parse.getQueryParameter("intensity");
                                                if (!TextUtils.isEmpty(queryParameter)) {
                                                }
                                                bArr = bArr;
                                                if (j.H == 0) {
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            fileInputStream = fileInputStream2;
                                        }
                                    } else {
                                        fileInputStream = fileInputStream2;
                                        try {
                                            if (str.startsWith("WPS")) {
                                                j.T = i8 + i4;
                                                z7 = true;
                                                break;
                                            }
                                            int indexOf = str.indexOf(61);
                                            bArr = bArr;
                                            if (indexOf != -1) {
                                                int d = nof.d(str.substring(0, indexOf));
                                                if (d != d7c.la && d != d7c.lb && d != d7c.ye && d != d7c.ze && d != d7c.Ae) {
                                                    int i10 = d7c.Be;
                                                    bArr = i10;
                                                }
                                                String substring2 = str.substring(indexOf + 1);
                                                if (substring2.length() > 0) {
                                                    z5 = false;
                                                    bArr = 0;
                                                    z6 = false;
                                                    z6 = false;
                                                    bArr = 0;
                                                    if (substring2.charAt(0) == '#') {
                                                        try {
                                                            i2 = Color.parseColor(substring2);
                                                        } catch (Exception unused3) {
                                                            i2 = Utilities.z(substring2).intValue();
                                                        }
                                                        if (d != d7c.la) {
                                                            j.U = i2;
                                                            bArr = z6;
                                                        } else if (d == d7c.lb) {
                                                            j.V = i2;
                                                            bArr = z6;
                                                        } else if (d == d7c.ye) {
                                                            j.P = i2;
                                                            bArr = z6;
                                                        } else if (d == d7c.ze) {
                                                            j.Q = i2;
                                                            bArr = z6;
                                                        } else if (d == d7c.Ae) {
                                                            j.R = i2;
                                                            bArr = z6;
                                                        } else {
                                                            bArr = z6;
                                                            if (d == d7c.Be) {
                                                                j.S = i2;
                                                                bArr = z6;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    z5 = false;
                                                }
                                                i2 = Utilities.z(substring2).intValue();
                                                z6 = z5;
                                                if (d != d7c.la) {
                                                }
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            bArr = 0;
                                            th = th;
                                            z2 = bArr;
                                            fileInputStream.close();
                                            throw th;
                                        }
                                    }
                                    i6 += i8;
                                    i4 += i8;
                                } else {
                                    fileInputStream = fileInputStream2;
                                }
                                i5++;
                                fileInputStream2 = fileInputStream;
                            }
                            z4 = false;
                            z2 = false;
                            bArr = 0;
                            z4 = false;
                            if (z7 || i3 == i4) {
                                break;
                            }
                            try {
                                fileInputStream.getChannel().position(i4);
                                i3 = i4;
                                fileInputStream2 = fileInputStream;
                            } catch (Throwable th7) {
                                th = th7;
                                th = th;
                                z2 = bArr;
                                fileInputStream.close();
                                throw th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            rk4.g(th, true);
                            z3 = z2;
                            if (j.c != null) {
                            }
                            j.X = true;
                            z = z3;
                            zi2 zi2Var = (zi2) this.d.get(i);
                            zi2 zi2Var2 = jacVar.K;
                            if (zi2Var2 == null) {
                            }
                            jacVar.setFocusable(true);
                            jacVar.setEnabled(true);
                            f8c.h(d7c.c5, null, jacVar);
                            jacVar.g(zi2Var, this.r, r5);
                            boolean z8 = z;
                            if (i == this.f) {
                            }
                            jacVar.h(z8, r5);
                            if (i != this.f) {
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        fileInputStream = fileInputStream2;
                    }
                }
                fileInputStream.close();
                z3 = z4;
            } catch (Throwable th10) {
                th = th10;
                z2 = false;
            }
            if (j.c != null || j.f || new File(j.c).exists()) {
                j.X = true;
                z = z3;
            } else {
                HashMap hashMap = this.w;
                z = z3;
                if (!hashMap.containsKey(j)) {
                    hashMap.put(j, j.e);
                    TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
                    TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                    tL_inputWallPaperSlug.slug = j.e;
                    tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
                    ConnectionsManager.getInstance(j.I).sendRequest(tLMethod_account_getWallPaper, new ln(this, j, (byte) 23));
                    z = z3;
                }
            }
        }
        zi2 zi2Var3 = (zi2) this.d.get(i);
        zi2 zi2Var22 = jacVar.K;
        boolean z9 = (zi2Var22 == null && k8c.a(zi2Var22.a.c, zi2Var3.a.c) && !eq3.I4 && jacVar.c0 == zi2Var3.c) ? true : z ? 1 : 0;
        jacVar.setFocusable(true);
        jacVar.setEnabled(true);
        f8c.h(d7c.c5, null, jacVar);
        jacVar.g(zi2Var3, this.r, z9);
        boolean z82 = z;
        if (i == this.f) {
            z82 = true;
        }
        jacVar.h(z82, z9);
        if (i != this.f) {
            this.e = new WeakReference(jacVar);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new en9(new jac(this.h, this.n ? 1 : 0, this.c, context));
    }
}
