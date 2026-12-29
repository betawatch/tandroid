// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zh4 implements nl2 {
    public final File a;
    public final sia b;
    public final oy5 c;
    public final vh4 d;
    public final AtomicBoolean e;
    public final tr7 f;

    public zh4(File file, sia siaVar, oy5 oy5Var, vh4 vh4Var) {
        siaVar.getClass();
        oy5Var.getClass();
        this.a = file;
        this.b = siaVar;
        this.c = oy5Var;
        this.d = vh4Var;
        this.e = new AtomicBoolean(false);
        this.f = new tr7();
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
    public final Object a(y93 y93Var, xy2 xy2Var) {
        xh4 xh4Var;
        int i;
        boolean e;
        Throwable th;
        fh4 fh4Var;
        zh4 zh4Var;
        boolean z;
        if (xy2Var instanceof xh4) {
            xh4Var = (xh4) xy2Var;
            int i2 = xh4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xh4Var.f = i2 - TLObject.FLAG_31;
                Object obj = xh4Var.d;
                i = xh4Var.f;
                if (i != 0) {
                    wzh.b(obj);
                    if (this.e.get()) {
                        rfe.b("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        fh4 fh4Var2 = new fh4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            xh4Var.a = this;
                            xh4Var.b = fh4Var2;
                            xh4Var.c = e;
                            xh4Var.f = 1;
                            Object a = y93Var.a(fh4Var2, valueOf, xh4Var);
                            Object obj2 = sz2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            zh4Var = this;
                            z = e;
                            obj = a;
                            fh4Var = fh4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            fh4Var = fh4Var2;
                            fh4Var.close();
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
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = xh4Var.c;
                    fh4Var = xh4Var.b;
                    zh4Var = xh4Var.a;
                    try {
                        wzh.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = zh4Var;
                        th = th4;
                        try {
                            fh4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            unh.a(th, th5);
                            throw th;
                        }
                    }
                }
                fh4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        zh4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = zh4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        xh4Var = new xh4(this, xy2Var);
        Object obj3 = xh4Var.d;
        i = xh4Var.f;
        if (i != 0) {
        }
        fh4Var.close();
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
    public final Object b(oa3 oa3Var, xy2 xy2Var) {
        yh4 yh4Var;
        int i;
        sz2 sz2Var;
        File file;
        rr7 rr7Var;
        lx4 lx4Var;
        ki4 ki4Var;
        Throwable th;
        ki4 ki4Var2;
        zh4 zh4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (xy2Var instanceof yh4) {
                            yh4Var = (yh4) xy2Var;
                            int i2 = yh4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                yh4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = yh4Var.e;
                                i = yh4Var.h;
                                sz2Var = sz2.a;
                                if (i != 0) {
                                    wzh.b(obj);
                                    if (this.e.get()) {
                                        rfe.b("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            jz.f(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    yh4Var.a = this;
                                    yh4Var.b = oa3Var;
                                    tr7 tr7Var = this.f;
                                    yh4Var.c = tr7Var;
                                    yh4Var.h = 1;
                                    if (tr7Var.d(yh4Var) != sz2Var) {
                                        rr7Var = tr7Var;
                                        lx4Var = oa3Var;
                                    }
                                    return sz2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ki4Var2 = yh4Var.d;
                                    file2 = (File) yh4Var.c;
                                    rr7Var = (rr7) yh4Var.b;
                                    zh4Var = yh4Var.a;
                                    try {
                                        wzh.b(obj);
                                        try {
                                            ki4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = zh4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? k20.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + zh4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((tr7) rr7Var).f(null);
                                        return a8f.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            ki4Var2.close();
                                        } catch (Throwable th4) {
                                            unh.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                rr7 rr7Var2 = (rr7) yh4Var.c;
                                lx4 lx4Var2 = (lx4) yh4Var.b;
                                zh4 zh4Var2 = yh4Var.a;
                                wzh.b(obj);
                                rr7Var = rr7Var2;
                                this = zh4Var2;
                                lx4Var = lx4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                sia siaVar = this.b;
                                siaVar.getClass();
                                ki4Var = new ki4(file, siaVar);
                                yh4Var.a = this;
                                yh4Var.b = rr7Var;
                                yh4Var.c = file;
                                yh4Var.d = ki4Var;
                                yh4Var.h = 2;
                                if (lx4Var.invoke(ki4Var, yh4Var) != sz2Var) {
                                    zh4Var = this;
                                    file2 = file;
                                    ki4Var2 = ki4Var;
                                    ki4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return sz2Var;
                            }
                        }
                        yh4Var.a = this;
                        yh4Var.b = rr7Var;
                        yh4Var.c = file;
                        yh4Var.d = ki4Var;
                        yh4Var.h = 2;
                        if (lx4Var.invoke(ki4Var, yh4Var) != sz2Var) {
                        }
                        return sz2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        ki4Var2 = ki4Var;
                        ki4Var2.close();
                        throw th;
                    }
                    sia siaVar2 = this.b;
                    siaVar2.getClass();
                    ki4Var = new ki4(file, siaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((tr7) rr7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = oa3Var;
        }
        yh4Var = new yh4(this, xy2Var);
        Object obj2 = yh4Var.e;
        i = yh4Var.h;
        sz2Var = sz2.a;
    }

    @Override // nl2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
