// default package

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getWallPaper;
import org.telegram.ui.Cells.f;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wk1 extends to9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ h8c d;
    public final /* synthetic */ yk1 e;

    public wk1(yk1 yk1Var, int i, h8c h8cVar) {
        this.e = yk1Var;
        this.c = i;
        this.d = h8cVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override // zo9
    public final int b() {
        return this.e.c.size();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(2:48|49)|(15:51|52|53|(1:57)|58|(1:62)|63|(1:67)|68|69|(1:71)|72|(1:74)|75|(1:77))|82|68|69|(0)|72|(0)|75|(0)) */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0166 A[Catch: Exception -> 0x0170, all -> 0x0247, TRY_LEAVE, TryCatch #0 {Exception -> 0x0170, blocks: (B:69:0x015a, B:71:0x0166), top: B:68:0x015a }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017c A[Catch: all -> 0x0247, TryCatch #4 {all -> 0x0247, blocks: (B:25:0x006e, B:27:0x007b, B:29:0x009e, B:31:0x00aa, B:34:0x00ae, B:36:0x00b1, B:40:0x00bd, B:38:0x00c1, B:42:0x00c6, B:49:0x00d2, B:53:0x00e2, B:55:0x00fa, B:57:0x0104, B:58:0x0113, B:60:0x011b, B:62:0x0125, B:63:0x0135, B:65:0x013d, B:67:0x0147, B:69:0x015a, B:71:0x0166, B:72:0x0170, B:74:0x017c, B:75:0x0186, B:77:0x018a, B:45:0x0223, B:47:0x022c, B:85:0x0194, B:130:0x019e, B:133:0x023a, B:87:0x01a5, B:89:0x01ae, B:91:0x01bb, B:93:0x01bf, B:95:0x01c3, B:97:0x01c7, B:99:0x01cb, B:101:0x01cf, B:103:0x01db, B:107:0x01e4, B:108:0x01fa, B:110:0x01fe, B:111:0x0201, B:113:0x0205, B:114:0x0208, B:116:0x020c, B:117:0x020f, B:119:0x0213, B:120:0x0216, B:122:0x021a, B:123:0x021d, B:125:0x0221, B:127:0x01e9, B:128:0x01f2), top: B:24:0x006e, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018a A[Catch: all -> 0x0247, TryCatch #4 {all -> 0x0247, blocks: (B:25:0x006e, B:27:0x007b, B:29:0x009e, B:31:0x00aa, B:34:0x00ae, B:36:0x00b1, B:40:0x00bd, B:38:0x00c1, B:42:0x00c6, B:49:0x00d2, B:53:0x00e2, B:55:0x00fa, B:57:0x0104, B:58:0x0113, B:60:0x011b, B:62:0x0125, B:63:0x0135, B:65:0x013d, B:67:0x0147, B:69:0x015a, B:71:0x0166, B:72:0x0170, B:74:0x017c, B:75:0x0186, B:77:0x018a, B:45:0x0223, B:47:0x022c, B:85:0x0194, B:130:0x019e, B:133:0x023a, B:87:0x01a5, B:89:0x01ae, B:91:0x01bb, B:93:0x01bf, B:95:0x01c3, B:97:0x01c7, B:99:0x01cb, B:101:0x01cf, B:103:0x01db, B:107:0x01e4, B:108:0x01fa, B:110:0x01fe, B:111:0x0201, B:113:0x0205, B:114:0x0208, B:116:0x020c, B:117:0x020f, B:119:0x0213, B:120:0x0216, B:122:0x021a, B:123:0x021d, B:125:0x0221, B:127:0x01e9, B:128:0x01f2), top: B:24:0x006e, inners: #3 }] */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        FileInputStream fileInputStream;
        boolean z2;
        int d;
        int intValue;
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String[] split;
        sbc sbcVar = (sbc) vp9Var.a;
        yk1 yk1Var = this.e;
        ArrayList arrayList = yk1Var.c;
        k8c j = ((bj2) arrayList.get(i)).a.j(((bj2) arrayList.get(i)).c);
        if (j != null && j.b != null && !j.X && new File(j.b).exists()) {
            HashMap hashMap = yk1Var.y;
            if (j.b != null) {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(new File(j.b));
                    int i2 = 0;
                    boolean z3 = false;
                    while (true) {
                        try {
                            int read = fileInputStream2.read(f.t3);
                            if (read == -1) {
                                fileInputStream = fileInputStream2;
                                break;
                            }
                            int i3 = i2;
                            int i4 = 0;
                            int i5 = 0;
                            while (true) {
                                if (i4 >= read) {
                                    fileInputStream = fileInputStream2;
                                    break;
                                }
                                byte[] bArr = f.t3;
                                if (bArr[i4] == 10) {
                                    int i6 = i4 - i5;
                                    int i7 = i6 + 1;
                                    fileInputStream = fileInputStream2;
                                    try {
                                        String str = new String(bArr, i5, i6, "UTF-8");
                                        if (str.startsWith("WLS=")) {
                                            String substring = str.substring(4);
                                            Uri parse = Uri.parse(substring);
                                            j.e = parse.getQueryParameter("slug");
                                            j.c = ejd.d(substring).getAbsolutePath();
                                            String queryParameter4 = parse.getQueryParameter("mode");
                                            if (queryParameter4 != null && (split = queryParameter4.toLowerCase().split(" ")) != null && split.length > 0) {
                                                int i8 = 0;
                                                while (true) {
                                                    if (i8 >= split.length) {
                                                        break;
                                                    }
                                                    String[] strArr = split;
                                                    if ("blur".equals(strArr[i8])) {
                                                        j.h = true;
                                                        break;
                                                    } else {
                                                        i8++;
                                                        split = strArr;
                                                    }
                                                }
                                            }
                                            if (TextUtils.isEmpty(parse.getQueryParameter("pattern"))) {
                                                z2 = z3;
                                            } else {
                                                try {
                                                    queryParameter3 = parse.getQueryParameter("bg_color");
                                                } catch (Exception unused) {
                                                }
                                                if (!TextUtils.isEmpty(queryParameter3)) {
                                                    z2 = z3;
                                                    try {
                                                        j.r = Integer.parseInt(queryParameter3.substring(0, 6), 16) | (-16777216);
                                                        if (queryParameter3.length() >= 13 && cn.U1(queryParameter3.charAt(6))) {
                                                            j.s = Integer.parseInt(queryParameter3.substring(7, 13), 16) | (-16777216);
                                                        }
                                                        if (queryParameter3.length() >= 20 && cn.U1(queryParameter3.charAt(13))) {
                                                            j.w = Integer.parseInt(queryParameter3.substring(14, 20), 16) | (-16777216);
                                                        }
                                                        if (queryParameter3.length() == 27 && cn.U1(queryParameter3.charAt(20))) {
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
                                                    if (j.H == 0) {
                                                        j.H = 50;
                                                    }
                                                }
                                                z2 = z3;
                                                queryParameter2 = parse.getQueryParameter("rotation");
                                                if (!TextUtils.isEmpty(queryParameter2)) {
                                                }
                                                queryParameter = parse.getQueryParameter("intensity");
                                                if (!TextUtils.isEmpty(queryParameter)) {
                                                }
                                                if (j.H == 0) {
                                                }
                                            }
                                        } else {
                                            z2 = z3;
                                            if (str.startsWith("WPS")) {
                                                j.T = i3 + i7;
                                                z3 = true;
                                                break;
                                            }
                                            int indexOf = str.indexOf(61);
                                            if (indexOf != -1 && ((d = tpf.d(str.substring(0, indexOf))) == l8c.la || d == l8c.lb || d == l8c.ye || d == l8c.ze || d == l8c.Ae || d == l8c.Be)) {
                                                String substring2 = str.substring(indexOf + 1);
                                                if (substring2.length() <= 0 || substring2.charAt(0) != '#') {
                                                    intValue = Utilities.z(substring2).intValue();
                                                } else {
                                                    try {
                                                        intValue = Color.parseColor(substring2);
                                                    } catch (Exception unused3) {
                                                        intValue = Utilities.z(substring2).intValue();
                                                    }
                                                }
                                                if (d == l8c.la) {
                                                    j.U = intValue;
                                                } else if (d == l8c.lb) {
                                                    j.V = intValue;
                                                } else if (d == l8c.ye) {
                                                    j.P = intValue;
                                                } else if (d == l8c.ze) {
                                                    j.Q = intValue;
                                                } else if (d == l8c.Ae) {
                                                    j.R = intValue;
                                                } else if (d == l8c.Be) {
                                                    j.S = intValue;
                                                }
                                            }
                                        }
                                        i5 += i7;
                                        i3 += i7;
                                    } catch (Throwable th) {
                                        th = th;
                                        Throwable th2 = th;
                                        try {
                                            fileInputStream.close();
                                            throw th2;
                                        } catch (Throwable th3) {
                                            th2.addSuppressed(th3);
                                            throw th2;
                                        }
                                    }
                                } else {
                                    fileInputStream = fileInputStream2;
                                    z2 = z3;
                                }
                                i4++;
                                fileInputStream2 = fileInputStream;
                                z3 = z2;
                            }
                            if (z3 || i2 == i3) {
                                break;
                            }
                            fileInputStream.getChannel().position(i3);
                            i2 = i3;
                            fileInputStream2 = fileInputStream;
                        } catch (Throwable th4) {
                            th = th4;
                            fileInputStream = fileInputStream2;
                        }
                    }
                    fileInputStream.close();
                } catch (Throwable th5) {
                    tk4.g(th5, true);
                }
                if (j.c == null || j.f || new File(j.c).exists()) {
                    z = true;
                    j.X = true;
                    bj2 bj2Var = (bj2) arrayList.get(i);
                    sbcVar.setEnabled(z);
                    n9c.h(l8c.c5, null, sbcVar);
                    sbcVar.g(bj2Var, 0L, false);
                    sbcVar.h(bj2Var.d, false);
                    sbcVar.setFallbackWallpaper(bj2Var.a.b ? null : yk1Var.w);
                }
                if (!hashMap.containsKey(j)) {
                    hashMap.put(j, j.e);
                    TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
                    TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                    tL_inputWallPaperSlug.slug = j.e;
                    tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
                    ConnectionsManager.getInstance(j.I).sendRequest(tLMethod_account_getWallPaper, new ln(yk1Var, j, (byte) 11));
                }
            }
        }
        z = true;
        bj2 bj2Var2 = (bj2) arrayList.get(i);
        sbcVar.setEnabled(z);
        n9c.h(l8c.c5, null, sbcVar);
        sbcVar.g(bj2Var2, 0L, false);
        sbcVar.h(bj2Var2.d, false);
        sbcVar.setFallbackWallpaper(bj2Var2.a.b ? null : yk1Var.w);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new eo9(new vk1(this.c, 3, this.d, context));
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        yk1 yk1Var = this.e;
        ArrayList arrayList = yk1Var.c;
        int b = vp9Var.b();
        View view = vp9Var.a;
        if (b < 0 || b >= arrayList.size()) {
            return;
        }
        bj2 bj2Var = (bj2) arrayList.get(b);
        sbc sbcVar = (sbc) view;
        sbcVar.h(bj2Var.d, false);
        sbcVar.setFallbackWallpaper(bj2Var.a.b ? null : yk1Var.w);
    }
}
