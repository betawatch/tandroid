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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class wv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv6 b;

    public /* synthetic */ wv6(xv6 xv6Var, byte b) {
        this.a = b;
        this.b = xv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        boolean z;
        File file;
        File file2;
        File file3;
        byte b2 = this.a;
        xv6 xv6Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ze zeVar = xv6Var.b;
                j5 j5Var = xv6Var.a;
                try {
                    if (zeVar.isShowing()) {
                        zeVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        xv6Var.h = true;
                    }
                    if (xv6Var.s != null) {
                        nm.h3(new wv6(xv6Var, b));
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                int i = j5Var.a;
                ex7.f(i).n(xv6Var, ex7.a2);
                ex7.f(i).n(xv6Var, ex7.Z1);
                ex7.f(i).n(xv6Var, ex7.b2);
                break;
            case 1:
                xv6Var.s.a(xv6Var.n);
                break;
            case 2:
                if (!xv6Var.h) {
                    xv6Var.b.show();
                    break;
                }
                break;
            case 3:
                AtomicBoolean atomicBoolean = xv6Var.x;
                boolean z2 = xv6Var.w;
                j5 j5Var2 = xv6Var.a;
                ArrayList arrayList = xv6Var.c;
                try {
                    byte b4 = 21;
                    byte b5 = 0;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                dc7 dc7Var = (dc7) arrayList.get(i2);
                                if (!xv6Var.b(dc7Var)) {
                                    String str = dc7Var.k.attachPath;
                                    TLRPC.Document I0 = dc7Var.I0();
                                    TLRPC.Document document = dc7Var.o3;
                                    if (document != null) {
                                        str = null;
                                        I0 = document;
                                    }
                                    String D = pg4.D(I0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        pg4.I(j5Var2.a);
                                        TLRPC.MessageMedia r1 = dc7.r1(dc7Var);
                                        TLRPC.Document document2 = dc7Var.o3;
                                        if (document2 != null) {
                                            file3 = pg4.M(document2, null, false, true);
                                        } else {
                                            File P = pg4.P(dc7Var.k, false, true);
                                            if (r1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) r1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file3 = pg4.M(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file3 = P;
                                        }
                                        str = file3.toString();
                                    }
                                    File file4 = new File(str);
                                    if (!file4.exists()) {
                                        xv6Var.r = new CountDownLatch(1);
                                        nm.h3(new dn6(xv6Var, dc7Var, b4));
                                        xv6Var.r.await();
                                    }
                                    if (!xv6Var.f) {
                                        if (!file4.exists()) {
                                            pg4.I(j5Var2.a);
                                            file4 = pg4.M(dc7Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file4 == null ? null : file4.getAbsolutePath());
                                            ug4.b(sb.toString());
                                        }
                                        if (file4 != null && file4.exists()) {
                                            File a = (!dc7Var.u4() || dc7Var.p2() == null) ? null : sx9.a(dc7Var, file4, atomicBoolean, new hu4(xv6Var, xv6Var.e, b3));
                                            if (!xv6Var.f) {
                                                int i3 = z2 ? 3 : 2;
                                                File file5 = a != null ? a : file4;
                                                if (D == null) {
                                                    D = file4.getName();
                                                }
                                                MediaController.c0(i3, file5, D);
                                                if (a != null) {
                                                    a.delete();
                                                }
                                                xv6Var.n++;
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
                                    dc7 dc7Var2 = (dc7) arrayList.get(i4);
                                    if (!xv6Var.b(dc7Var2)) {
                                        TLRPC.Document I02 = dc7Var2.I0();
                                        TLRPC.Document document3 = dc7Var2.o3;
                                        if (document3 != null) {
                                            I02 = document3;
                                        }
                                        String D2 = pg4.D(I02);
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
                                        String str2 = dc7Var2.k.attachPath;
                                        if (dc7Var2.o3 != null) {
                                            str2 = null;
                                        }
                                        if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                            str2 = null;
                                        }
                                        if (dc7Var2.o3 != null) {
                                            pg4.I(j5Var2.a);
                                            file = null;
                                            file2 = pg4.M(dc7Var2.o3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str2 == null || str2.length() == 0) {
                                                pg4.I(j5Var2.a);
                                                str2 = pg4.P(dc7Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str2);
                                        }
                                        if (!file2.exists()) {
                                            xv6Var.r = new CountDownLatch(1);
                                            nm.h3(new dn6((Object) xv6Var, (Object) dc7Var2, (byte) 21));
                                            xv6Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            File a2 = (!dc7Var2.u4() || dc7Var2.p2() == null) ? file : sx9.a(dc7Var2, file2, atomicBoolean, new hu4(xv6Var, xv6Var.e, (byte) 1));
                                            if (xv6Var.f) {
                                                file6.delete();
                                            } else {
                                                if (a2 != null) {
                                                    file2 = a2;
                                                }
                                                xv6Var.a(file2, file6, dc7Var2.y1());
                                                if (a2 != null) {
                                                    a2.delete();
                                                }
                                                xv6Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (xv6Var.d.isEmpty()) {
                            nm.h3(new wv6(xv6Var, b5));
                            break;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        ug4.g(e, z);
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    xv6Var.b.dismiss();
                    break;
                } catch (Exception e4) {
                    ug4.g(e4, true);
                    return;
                }
        }
    }
}
