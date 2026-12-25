// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wl4 implements ho2 {
    public final File a;
    public final jqa b;
    public final g46 c;
    public final sl4 d;
    public final AtomicBoolean e;
    public final ix7 f;

    public wl4(File file, jqa jqaVar, g46 g46Var, sl4 sl4Var) {
        jqaVar.getClass();
        g46Var.getClass();
        this.a = file;
        this.b = jqaVar;
        this.c = g46Var;
        this.d = sl4Var;
        this.e = new AtomicBoolean(false);
        this.f = new ix7();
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
    public final Object a(ad3 ad3Var, w13 w13Var) {
        ul4 ul4Var;
        int i;
        boolean e;
        Throwable th;
        cl4 cl4Var;
        wl4 wl4Var;
        boolean z;
        if (w13Var instanceof ul4) {
            ul4Var = (ul4) w13Var;
            int i2 = ul4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ul4Var.f = i2 - TLObject.FLAG_31;
                Object obj = ul4Var.d;
                i = ul4Var.f;
                if (i != 0) {
                    blf.b(obj);
                    if (this.e.get()) {
                        qac.g("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        cl4 cl4Var2 = new cl4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            ul4Var.a = this;
                            ul4Var.b = cl4Var2;
                            ul4Var.c = e;
                            ul4Var.f = 1;
                            Object a = ad3Var.a(cl4Var2, valueOf, ul4Var);
                            Object obj2 = r23.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            wl4Var = this;
                            z = e;
                            obj = a;
                            cl4Var = cl4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            cl4Var = cl4Var2;
                            cl4Var.close();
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
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = ul4Var.c;
                    cl4Var = ul4Var.b;
                    wl4Var = ul4Var.a;
                    try {
                        blf.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = wl4Var;
                        th = th4;
                        try {
                            cl4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            b8f.a(th, th5);
                            throw th;
                        }
                    }
                }
                cl4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        wl4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = wl4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        ul4Var = new ul4(this, w13Var);
        Object obj3 = ul4Var.d;
        i = ul4Var.f;
        if (i != 0) {
        }
        cl4Var.close();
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
    public final Object b(qd3 qd3Var, w13 w13Var) {
        vl4 vl4Var;
        int i;
        r23 r23Var;
        File file;
        gx7 gx7Var;
        o15 o15Var;
        hm4 hm4Var;
        Throwable th;
        hm4 hm4Var2;
        wl4 wl4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (w13Var instanceof vl4) {
                            vl4Var = (vl4) w13Var;
                            int i2 = vl4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                vl4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = vl4Var.e;
                                i = vl4Var.h;
                                r23Var = r23.a;
                                if (i != 0) {
                                    blf.b(obj);
                                    if (this.e.get()) {
                                        qac.g("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            a00.e(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    vl4Var.a = this;
                                    vl4Var.b = qd3Var;
                                    ix7 ix7Var = this.f;
                                    vl4Var.c = ix7Var;
                                    vl4Var.h = 1;
                                    if (ix7Var.d(vl4Var) != r23Var) {
                                        gx7Var = ix7Var;
                                        o15Var = qd3Var;
                                    }
                                    return r23Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        qac.g("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    hm4Var2 = vl4Var.d;
                                    file2 = (File) vl4Var.c;
                                    gx7Var = (gx7) vl4Var.b;
                                    wl4Var = vl4Var.a;
                                    try {
                                        blf.b(obj);
                                        try {
                                            hm4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = wl4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? b30.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + wl4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((ix7) gx7Var).f(null);
                                        return etc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            hm4Var2.close();
                                        } catch (Throwable th4) {
                                            b8f.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                gx7 gx7Var2 = (gx7) vl4Var.c;
                                o15 o15Var2 = (o15) vl4Var.b;
                                wl4 wl4Var2 = vl4Var.a;
                                blf.b(obj);
                                gx7Var = gx7Var2;
                                this = wl4Var2;
                                o15Var = o15Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                jqa jqaVar = this.b;
                                jqaVar.getClass();
                                hm4Var = new hm4(file, jqaVar);
                                vl4Var.a = this;
                                vl4Var.b = gx7Var;
                                vl4Var.c = file;
                                vl4Var.d = hm4Var;
                                vl4Var.h = 2;
                                if (o15Var.invoke(hm4Var, vl4Var) != r23Var) {
                                    wl4Var = this;
                                    file2 = file;
                                    hm4Var2 = hm4Var;
                                    hm4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return r23Var;
                            }
                        }
                        vl4Var.a = this;
                        vl4Var.b = gx7Var;
                        vl4Var.c = file;
                        vl4Var.d = hm4Var;
                        vl4Var.h = 2;
                        if (o15Var.invoke(hm4Var, vl4Var) != r23Var) {
                        }
                        return r23Var;
                    } catch (Throwable th5) {
                        th = th5;
                        hm4Var2 = hm4Var;
                        hm4Var2.close();
                        throw th;
                    }
                    jqa jqaVar2 = this.b;
                    jqaVar2.getClass();
                    hm4Var = new hm4(file, jqaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((ix7) gx7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = qd3Var;
        }
        vl4Var = new vl4(this, w13Var);
        Object obj2 = vl4Var.e;
        i = vl4Var.h;
        r23Var = r23.a;
    }

    @Override // ho2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
