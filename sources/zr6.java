// default package

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class zr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as6 b;

    public /* synthetic */ zr6(as6 as6Var, byte b) {
        this.a = b;
        this.b = as6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        boolean z;
        File file;
        File file2;
        File file3;
        byte b2 = this.a;
        as6 as6Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                bf bfVar = as6Var.b;
                l5 l5Var = as6Var.a;
                try {
                    if (bfVar.isShowing()) {
                        bfVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        as6Var.h = true;
                    }
                    if (as6Var.s != null) {
                        pm.h3(new zr6(as6Var, b));
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                int i = l5Var.a;
                ws7.f(i).n(as6Var, ws7.a2);
                ws7.f(i).n(as6Var, ws7.Z1);
                ws7.f(i).n(as6Var, ws7.b2);
                break;
            case 1:
                as6Var.s.a(as6Var.n);
                break;
            case 2:
                if (!as6Var.h) {
                    as6Var.b.show();
                    break;
                }
                break;
            case 3:
                AtomicBoolean atomicBoolean = as6Var.x;
                boolean z2 = as6Var.w;
                l5 l5Var2 = as6Var.a;
                ArrayList arrayList = as6Var.c;
                try {
                    byte b4 = 21;
                    byte b5 = 0;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                z77 z77Var = (z77) arrayList.get(i2);
                                if (!as6Var.b(z77Var)) {
                                    String str = z77Var.k.attachPath;
                                    TLRPC.Document I0 = z77Var.I0();
                                    TLRPC.Document document = z77Var.o3;
                                    if (document != null) {
                                        str = null;
                                        I0 = document;
                                    }
                                    String D = le4.D(I0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        le4.I(l5Var2.a);
                                        mfc r1 = z77.r1(z77Var);
                                        TLRPC.Document document2 = z77Var.o3;
                                        if (document2 != null) {
                                            file3 = le4.M(document2, null, false, true);
                                        } else {
                                            File P = le4.P(z77Var.k, false, true);
                                            if (r1 instanceof rfc) {
                                                rfc rfcVar = (rfc) r1;
                                                if (!rfcVar.alt_documents.isEmpty()) {
                                                    file3 = le4.M(rfcVar.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file3 = P;
                                        }
                                        str = file3.toString();
                                    }
                                    File file4 = new File(str);
                                    if (!file4.exists()) {
                                        as6Var.r = new CountDownLatch(1);
                                        pm.h3(new mj6(as6Var, z77Var, b4));
                                        as6Var.r.await();
                                    }
                                    if (!as6Var.f) {
                                        if (!file4.exists()) {
                                            le4.I(l5Var2.a);
                                            file4 = le4.M(z77Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file4 == null ? null : file4.getAbsolutePath());
                                            qe4.b(sb.toString());
                                        }
                                        if (file4 != null && file4.exists()) {
                                            File a = (!z77Var.u4() || z77Var.p2() == null) ? null : tr9.a(z77Var, file4, atomicBoolean, new tr4(as6Var, as6Var.e, b3));
                                            if (!as6Var.f) {
                                                int i3 = z2 ? 3 : 2;
                                                File file5 = a != null ? a : file4;
                                                if (D == null) {
                                                    D = file4.getName();
                                                }
                                                MediaController.c0(i3, file5, D);
                                                if (a != null) {
                                                    a.delete();
                                                }
                                                as6Var.n++;
                                            }
                                        }
                                    }
                                }
                                i2++;
                                b4 = 21;
                            }
                        } else {
                            File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    z77 z77Var2 = (z77) arrayList.get(i4);
                                    if (!as6Var.b(z77Var2)) {
                                        TLRPC.Document I02 = z77Var2.I0();
                                        TLRPC.Document document3 = z77Var2.o3;
                                        if (document3 != null) {
                                            I02 = document3;
                                        }
                                        String D2 = le4.D(I02);
                                        File file6 = new File(externalStoragePublicDirectory, D2);
                                        if (file6.exists()) {
                                            int lastIndexOf = D2.lastIndexOf(46);
                                            for (int i5 = 0; i5 < 10; i5++) {
                                                file6 = new File(externalStoragePublicDirectory, lastIndexOf != -1 ? D2.substring(0, lastIndexOf) + "(" + (i5 + 1) + ")" + D2.substring(lastIndexOf) : D2 + "(" + (i5 + 1) + ")");
                                                if (file6.exists()) {
                                                }
                                            }
                                        }
                                        if (!file6.exists()) {
                                            file6.createNewFile();
                                        }
                                        String str2 = z77Var2.k.attachPath;
                                        if (z77Var2.o3 != null) {
                                            str2 = null;
                                        }
                                        if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                            str2 = null;
                                        }
                                        if (z77Var2.o3 != null) {
                                            le4.I(l5Var2.a);
                                            file = null;
                                            file2 = le4.M(z77Var2.o3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str2 == null || str2.length() == 0) {
                                                le4.I(l5Var2.a);
                                                str2 = le4.P(z77Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str2);
                                        }
                                        if (!file2.exists()) {
                                            as6Var.r = new CountDownLatch(1);
                                            pm.h3(new mj6((Object) as6Var, (Object) z77Var2, (byte) 21));
                                            as6Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            File a2 = (!z77Var2.u4() || z77Var2.p2() == null) ? file : tr9.a(z77Var2, file2, atomicBoolean, new tr4(as6Var, as6Var.e, (byte) 1));
                                            if (as6Var.f) {
                                                file6.delete();
                                            } else {
                                                if (a2 != null) {
                                                    file2 = a2;
                                                }
                                                as6Var.a(file2, file6, z77Var2.y1());
                                                if (a2 != null) {
                                                    a2.delete();
                                                }
                                                as6Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (as6Var.d.isEmpty()) {
                            pm.h3(new zr6(as6Var, b5));
                            break;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        qe4.g(e, z);
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    as6Var.b.dismiss();
                    break;
                } catch (Exception e4) {
                    qe4.g(e4, true);
                    return;
                }
        }
    }
}
