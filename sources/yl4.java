// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yl4 implements jo2 {
    public final File a;
    public final jra b;
    public final j46 c;
    public final ul4 d;
    public final AtomicBoolean e;
    public final wx7 f;

    public yl4(File file, jra jraVar, j46 j46Var, ul4 ul4Var) {
        jraVar.getClass();
        j46Var.getClass();
        this.a = file;
        this.b = jraVar;
        this.c = j46Var;
        this.d = ul4Var;
        this.e = new AtomicBoolean(false);
        this.f = new wx7();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|(1:(3:9|10|11)(2:42|43))(2:44|(7:46|47|48|49|50|51|(1:53)(1:54))(2:58|59))|12|13|14|(2:(1:17)|18)(2:20|21)))|60|6|(0)(0)|12|13|14|(0)(0)|(2:(0)|(1:40))) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        r8 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cd3 cd3Var, y13 y13Var) {
        wl4 wl4Var;
        int i;
        boolean e;
        Throwable th;
        el4 el4Var;
        yl4 yl4Var;
        boolean z;
        if (y13Var instanceof wl4) {
            wl4Var = (wl4) y13Var;
            int i2 = wl4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wl4Var.f = i2 - TLObject.FLAG_31;
                Object obj = wl4Var.d;
                i = wl4Var.f;
                if (i != 0) {
                    jmf.b(obj);
                    if (this.e.get()) {
                        w5c.h("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        el4 el4Var2 = new el4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            wl4Var.a = this;
                            wl4Var.b = el4Var2;
                            wl4Var.c = e;
                            wl4Var.f = 1;
                            Object a = cd3Var.a(el4Var2, valueOf, wl4Var);
                            Object obj2 = t23.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            yl4Var = this;
                            z = e;
                            obj = a;
                            el4Var = el4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            el4Var = el4Var2;
                            el4Var.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (e) {
                            this.f.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = wl4Var.c;
                    el4Var = wl4Var.b;
                    yl4Var = wl4Var.a;
                    try {
                        jmf.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = yl4Var;
                        th = th4;
                        try {
                            el4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            i9f.a(th, th5);
                            throw th;
                        }
                    }
                }
                el4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        yl4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = yl4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        wl4Var = new wl4(this, y13Var);
        Object obj3 = wl4Var.d;
        i = wl4Var.f;
        if (i != 0) {
        }
        el4Var.close();
        th = null;
        if (th != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00cd A[Catch: IOException -> 0x011f, all -> 0x012c, TRY_ENTER, TryCatch #3 {IOException -> 0x011f, blocks: (B:18:0x00cd, B:20:0x00d3, B:22:0x00db, B:24:0x00e6, B:25:0x0106, B:27:0x00e0, B:30:0x0111, B:37:0x011e, B:40:0x011b), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0111 A[Catch: IOException -> 0x011f, all -> 0x012c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x011f, blocks: (B:18:0x00cd, B:20:0x00d3, B:22:0x00db, B:24:0x00e6, B:25:0x0106, B:27:0x00e0, B:30:0x0111, B:37:0x011e, B:40:0x011b), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(sd3 sd3Var, y13 y13Var) {
        xl4 xl4Var;
        int i;
        t23 t23Var;
        File file;
        ux7 ux7Var;
        q15 q15Var;
        jm4 jm4Var;
        Throwable th;
        jm4 jm4Var2;
        yl4 yl4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (y13Var instanceof xl4) {
                            xl4Var = (xl4) y13Var;
                            int i2 = xl4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                xl4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = xl4Var.e;
                                i = xl4Var.h;
                                t23Var = t23.a;
                                if (i != 0) {
                                    jmf.b(obj);
                                    if (this.e.get()) {
                                        w5c.h("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            a00.b(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    xl4Var.a = this;
                                    xl4Var.b = sd3Var;
                                    wx7 wx7Var = this.f;
                                    xl4Var.c = wx7Var;
                                    xl4Var.h = 1;
                                    if (wx7Var.d(xl4Var) != t23Var) {
                                        ux7Var = wx7Var;
                                        q15Var = sd3Var;
                                    }
                                    return t23Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    jm4Var2 = xl4Var.d;
                                    file2 = (File) xl4Var.c;
                                    ux7Var = (ux7) xl4Var.b;
                                    yl4Var = xl4Var.a;
                                    try {
                                        jmf.b(obj);
                                        try {
                                            jm4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = yl4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? b30.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + yl4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((wx7) ux7Var).f(null);
                                        return nuc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            jm4Var2.close();
                                        } catch (Throwable th4) {
                                            i9f.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                ux7 ux7Var2 = (ux7) xl4Var.c;
                                q15 q15Var2 = (q15) xl4Var.b;
                                yl4 yl4Var2 = xl4Var.a;
                                jmf.b(obj);
                                ux7Var = ux7Var2;
                                this = yl4Var2;
                                q15Var = q15Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                jra jraVar = this.b;
                                jraVar.getClass();
                                jm4Var = new jm4(file, jraVar);
                                xl4Var.a = this;
                                xl4Var.b = ux7Var;
                                xl4Var.c = file;
                                xl4Var.d = jm4Var;
                                xl4Var.h = 2;
                                if (q15Var.invoke(jm4Var, xl4Var) != t23Var) {
                                    yl4Var = this;
                                    file2 = file;
                                    jm4Var2 = jm4Var;
                                    jm4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return t23Var;
                            }
                        }
                        xl4Var.a = this;
                        xl4Var.b = ux7Var;
                        xl4Var.c = file;
                        xl4Var.d = jm4Var;
                        xl4Var.h = 2;
                        if (q15Var.invoke(jm4Var, xl4Var) != t23Var) {
                        }
                        return t23Var;
                    } catch (Throwable th5) {
                        th = th5;
                        jm4Var2 = jm4Var;
                        jm4Var2.close();
                        throw th;
                    }
                    jra jraVar2 = this.b;
                    jraVar2.getClass();
                    jm4Var = new jm4(file, jraVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((wx7) ux7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = sd3Var;
        }
        xl4Var = new xl4(this, y13Var);
        Object obj2 = xl4Var.e;
        i = xl4Var.h;
        t23Var = t23.a;
    }

    @Override // jo2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
