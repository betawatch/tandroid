// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class yf4 implements jl2 {
    public final File a;
    public final fea b;
    public final jv5 c;
    public final uf4 d;
    public final AtomicBoolean e;
    public final zn7 f;

    public yf4(File file, fea feaVar, jv5 jv5Var, uf4 uf4Var) {
        feaVar.getClass();
        jv5Var.getClass();
        this.a = file;
        this.b = feaVar;
        this.c = jv5Var;
        this.d = uf4Var;
        this.e = new AtomicBoolean(false);
        this.f = new zn7();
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
    public final Object a(x93 x93Var, yy2 yy2Var) {
        wf4 wf4Var;
        int i;
        boolean e;
        Throwable th;
        ff4 ff4Var;
        yf4 yf4Var;
        boolean z;
        if (yy2Var instanceof wf4) {
            wf4Var = (wf4) yy2Var;
            int i2 = wf4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wf4Var.f = i2 - TLObject.FLAG_31;
                Object obj = wf4Var.d;
                i = wf4Var.f;
                if (i != 0) {
                    j4f.b(obj);
                    if (this.e.get()) {
                        knb.g("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        ff4 ff4Var2 = new ff4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            wf4Var.a = this;
                            wf4Var.b = ff4Var2;
                            wf4Var.c = e;
                            wf4Var.f = 1;
                            Object a = x93Var.a(ff4Var2, valueOf, wf4Var);
                            Object obj2 = tz2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            yf4Var = this;
                            z = e;
                            obj = a;
                            ff4Var = ff4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            ff4Var = ff4Var2;
                            ff4Var.close();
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
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = wf4Var.c;
                    ff4Var = wf4Var.b;
                    yf4Var = wf4Var.a;
                    try {
                        j4f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = yf4Var;
                        th = th4;
                        try {
                            ff4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            gre.a(th, th5);
                            throw th;
                        }
                    }
                }
                ff4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        yf4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = yf4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        wf4Var = new wf4(this, yy2Var);
        Object obj3 = wf4Var.d;
        i = wf4Var.f;
        if (i != 0) {
        }
        ff4Var.close();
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
    public final Object b(na3 na3Var, yy2 yy2Var) {
        xf4 xf4Var;
        int i;
        tz2 tz2Var;
        File file;
        xn7 xn7Var;
        bv4 bv4Var;
        jg4 jg4Var;
        Throwable th;
        jg4 jg4Var2;
        yf4 yf4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (yy2Var instanceof xf4) {
                            xf4Var = (xf4) yy2Var;
                            int i2 = xf4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                xf4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = xf4Var.e;
                                i = xf4Var.h;
                                tz2Var = tz2.a;
                                if (i != 0) {
                                    j4f.b(obj);
                                    if (this.e.get()) {
                                        knb.g("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            jg.f(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    xf4Var.a = this;
                                    xf4Var.b = na3Var;
                                    zn7 zn7Var = this.f;
                                    xf4Var.c = zn7Var;
                                    xf4Var.h = 1;
                                    if (zn7Var.d(xf4Var) != tz2Var) {
                                        xn7Var = zn7Var;
                                        bv4Var = na3Var;
                                    }
                                    return tz2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        knb.g("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    jg4Var2 = xf4Var.d;
                                    file2 = (File) xf4Var.c;
                                    xn7Var = (xn7) xf4Var.b;
                                    yf4Var = xf4Var.a;
                                    try {
                                        j4f.b(obj);
                                        try {
                                            jg4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = yf4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? h10.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + yf4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((zn7) xn7Var).f(null);
                                        return gfc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            jg4Var2.close();
                                        } catch (Throwable th4) {
                                            gre.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                xn7 xn7Var2 = (xn7) xf4Var.c;
                                bv4 bv4Var2 = (bv4) xf4Var.b;
                                yf4 yf4Var2 = xf4Var.a;
                                j4f.b(obj);
                                xn7Var = xn7Var2;
                                this = yf4Var2;
                                bv4Var = bv4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                fea feaVar = this.b;
                                feaVar.getClass();
                                jg4Var = new jg4(file, feaVar);
                                xf4Var.a = this;
                                xf4Var.b = xn7Var;
                                xf4Var.c = file;
                                xf4Var.d = jg4Var;
                                xf4Var.h = 2;
                                if (bv4Var.invoke(jg4Var, xf4Var) != tz2Var) {
                                    yf4Var = this;
                                    file2 = file;
                                    jg4Var2 = jg4Var;
                                    jg4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return tz2Var;
                            }
                        }
                        xf4Var.a = this;
                        xf4Var.b = xn7Var;
                        xf4Var.c = file;
                        xf4Var.d = jg4Var;
                        xf4Var.h = 2;
                        if (bv4Var.invoke(jg4Var, xf4Var) != tz2Var) {
                        }
                        return tz2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        jg4Var2 = jg4Var;
                        jg4Var2.close();
                        throw th;
                    }
                    fea feaVar2 = this.b;
                    feaVar2.getClass();
                    jg4Var = new jg4(file, feaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((zn7) xn7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = na3Var;
        }
        xf4Var = new xf4(this, yy2Var);
        Object obj2 = xf4Var.e;
        i = xf4Var.h;
        tz2Var = tz2.a;
    }

    @Override // jl2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
