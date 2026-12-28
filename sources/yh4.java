// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yh4 implements ml2 {
    public final File a;
    public final yga b;
    public final ny5 c;
    public final uh4 d;
    public final AtomicBoolean e;
    public final oq7 f;

    public yh4(File file, yga ygaVar, ny5 ny5Var, uh4 uh4Var) {
        ygaVar.getClass();
        ny5Var.getClass();
        this.a = file;
        this.b = ygaVar;
        this.c = ny5Var;
        this.d = uh4Var;
        this.e = new AtomicBoolean(false);
        this.f = new oq7();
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
    public final Object a(x93 x93Var, vy2 vy2Var) {
        wh4 wh4Var;
        int i;
        boolean e;
        Throwable th;
        eh4 eh4Var;
        yh4 yh4Var;
        boolean z;
        if (vy2Var instanceof wh4) {
            wh4Var = (wh4) vy2Var;
            int i2 = wh4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wh4Var.f = i2 - TLObject.FLAG_31;
                Object obj = wh4Var.d;
                i = wh4Var.f;
                if (i != 0) {
                    gwh.b(obj);
                    if (this.e.get()) {
                        vce.b("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        eh4 eh4Var2 = new eh4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            wh4Var.a = this;
                            wh4Var.b = eh4Var2;
                            wh4Var.c = e;
                            wh4Var.f = 1;
                            Object a = x93Var.a(eh4Var2, valueOf, wh4Var);
                            Object obj2 = qz2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            yh4Var = this;
                            z = e;
                            obj = a;
                            eh4Var = eh4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            eh4Var = eh4Var2;
                            eh4Var.close();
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
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = wh4Var.c;
                    eh4Var = wh4Var.b;
                    yh4Var = wh4Var.a;
                    try {
                        gwh.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = yh4Var;
                        th = th4;
                        try {
                            eh4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            dkh.a(th, th5);
                            throw th;
                        }
                    }
                }
                eh4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        yh4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = yh4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        wh4Var = new wh4(this, vy2Var);
        Object obj3 = wh4Var.d;
        i = wh4Var.f;
        if (i != 0) {
        }
        eh4Var.close();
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
    public final Object b(na3 na3Var, vy2 vy2Var) {
        xh4 xh4Var;
        int i;
        qz2 qz2Var;
        File file;
        mq7 mq7Var;
        kx4 kx4Var;
        ji4 ji4Var;
        Throwable th;
        ji4 ji4Var2;
        yh4 yh4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (vy2Var instanceof xh4) {
                            xh4Var = (xh4) vy2Var;
                            int i2 = xh4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                xh4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = xh4Var.e;
                                i = xh4Var.h;
                                qz2Var = qz2.a;
                                if (i != 0) {
                                    gwh.b(obj);
                                    if (this.e.get()) {
                                        vce.b("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            jz.c(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    xh4Var.a = this;
                                    xh4Var.b = na3Var;
                                    oq7 oq7Var = this.f;
                                    xh4Var.c = oq7Var;
                                    xh4Var.h = 1;
                                    if (oq7Var.d(xh4Var) != qz2Var) {
                                        mq7Var = oq7Var;
                                        kx4Var = na3Var;
                                    }
                                    return qz2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        vce.b("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ji4Var2 = xh4Var.d;
                                    file2 = (File) xh4Var.c;
                                    mq7Var = (mq7) xh4Var.b;
                                    yh4Var = xh4Var.a;
                                    try {
                                        gwh.b(obj);
                                        try {
                                            ji4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = yh4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? k20.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + yh4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((oq7) mq7Var).f(null);
                                        return j4f.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            ji4Var2.close();
                                        } catch (Throwable th4) {
                                            dkh.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                mq7 mq7Var2 = (mq7) xh4Var.c;
                                kx4 kx4Var2 = (kx4) xh4Var.b;
                                yh4 yh4Var2 = xh4Var.a;
                                gwh.b(obj);
                                mq7Var = mq7Var2;
                                this = yh4Var2;
                                kx4Var = kx4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                yga ygaVar = this.b;
                                ygaVar.getClass();
                                ji4Var = new ji4(file, ygaVar);
                                xh4Var.a = this;
                                xh4Var.b = mq7Var;
                                xh4Var.c = file;
                                xh4Var.d = ji4Var;
                                xh4Var.h = 2;
                                if (kx4Var.invoke(ji4Var, xh4Var) != qz2Var) {
                                    yh4Var = this;
                                    file2 = file;
                                    ji4Var2 = ji4Var;
                                    ji4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return qz2Var;
                            }
                        }
                        xh4Var.a = this;
                        xh4Var.b = mq7Var;
                        xh4Var.c = file;
                        xh4Var.d = ji4Var;
                        xh4Var.h = 2;
                        if (kx4Var.invoke(ji4Var, xh4Var) != qz2Var) {
                        }
                        return qz2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        ji4Var2 = ji4Var;
                        ji4Var2.close();
                        throw th;
                    }
                    yga ygaVar2 = this.b;
                    ygaVar2.getClass();
                    ji4Var = new ji4(file, ygaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((oq7) mq7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = na3Var;
        }
        xh4Var = new xh4(this, vy2Var);
        Object obj2 = xh4Var.e;
        i = xh4Var.h;
        qz2Var = qz2.a;
    }

    @Override // ml2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
