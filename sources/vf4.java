// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vf4 implements ak2 {
    public final File a;
    public final lca b;
    public final ev5 c;
    public final rf4 d;
    public final AtomicBoolean e;
    public final on7 f;

    public vf4(File file, lca lcaVar, ev5 ev5Var, rf4 rf4Var) {
        lcaVar.getClass();
        ev5Var.getClass();
        this.a = file;
        this.b = lcaVar;
        this.c = ev5Var;
        this.d = rf4Var;
        this.e = new AtomicBoolean(false);
        this.f = new on7();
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
    public final Object a(j83 j83Var, ix2 ix2Var) {
        tf4 tf4Var;
        int i;
        boolean e;
        Throwable th;
        bf4 bf4Var;
        vf4 vf4Var;
        boolean z;
        if (ix2Var instanceof tf4) {
            tf4Var = (tf4) ix2Var;
            int i2 = tf4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                tf4Var.f = i2 - TLObject.FLAG_31;
                Object obj = tf4Var.d;
                i = tf4Var.f;
                if (i != 0) {
                    x7i.b(obj);
                    if (this.e.get()) {
                        une.b("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        bf4 bf4Var2 = new bf4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            tf4Var.a = this;
                            tf4Var.b = bf4Var2;
                            tf4Var.c = e;
                            tf4Var.f = 1;
                            Object a = j83Var.a(bf4Var2, valueOf, tf4Var);
                            Object obj2 = dy2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            vf4Var = this;
                            z = e;
                            obj = a;
                            bf4Var = bf4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            bf4Var = bf4Var2;
                            bf4Var.close();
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
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = tf4Var.c;
                    bf4Var = tf4Var.b;
                    vf4Var = tf4Var.a;
                    try {
                        x7i.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = vf4Var;
                        th = th4;
                        try {
                            bf4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            gwh.a(th, th5);
                            throw th;
                        }
                    }
                }
                bf4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        vf4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = vf4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        tf4Var = new tf4(this, ix2Var);
        Object obj3 = tf4Var.d;
        i = tf4Var.f;
        if (i != 0) {
        }
        bf4Var.close();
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
    public final Object b(z83 z83Var, ix2 ix2Var) {
        uf4 uf4Var;
        int i;
        dy2 dy2Var;
        File file;
        mn7 mn7Var;
        vu4 vu4Var;
        gg4 gg4Var;
        Throwable th;
        gg4 gg4Var2;
        vf4 vf4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (ix2Var instanceof uf4) {
                            uf4Var = (uf4) ix2Var;
                            int i2 = uf4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                uf4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = uf4Var.e;
                                i = uf4Var.h;
                                dy2Var = dy2.a;
                                if (i != 0) {
                                    x7i.b(obj);
                                    if (this.e.get()) {
                                        une.b("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            fz.c(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    uf4Var.a = this;
                                    uf4Var.b = z83Var;
                                    on7 on7Var = this.f;
                                    uf4Var.c = on7Var;
                                    uf4Var.h = 1;
                                    if (on7Var.d(uf4Var) != dy2Var) {
                                        mn7Var = on7Var;
                                        vu4Var = z83Var;
                                    }
                                    return dy2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        une.b("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    gg4Var2 = uf4Var.d;
                                    file2 = (File) uf4Var.c;
                                    mn7Var = (mn7) uf4Var.b;
                                    vf4Var = uf4Var.a;
                                    try {
                                        x7i.b(obj);
                                        try {
                                            gg4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = vf4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? f20.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + vf4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((on7) mn7Var).f(null);
                                        return fgf.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            gg4Var2.close();
                                        } catch (Throwable th4) {
                                            gwh.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                mn7 mn7Var2 = (mn7) uf4Var.c;
                                vu4 vu4Var2 = (vu4) uf4Var.b;
                                vf4 vf4Var2 = uf4Var.a;
                                x7i.b(obj);
                                mn7Var = mn7Var2;
                                this = vf4Var2;
                                vu4Var = vu4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                lca lcaVar = this.b;
                                lcaVar.getClass();
                                gg4Var = new gg4(file, lcaVar);
                                uf4Var.a = this;
                                uf4Var.b = mn7Var;
                                uf4Var.c = file;
                                uf4Var.d = gg4Var;
                                uf4Var.h = 2;
                                if (vu4Var.invoke(gg4Var, uf4Var) != dy2Var) {
                                    vf4Var = this;
                                    file2 = file;
                                    gg4Var2 = gg4Var;
                                    gg4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return dy2Var;
                            }
                        }
                        uf4Var.a = this;
                        uf4Var.b = mn7Var;
                        uf4Var.c = file;
                        uf4Var.d = gg4Var;
                        uf4Var.h = 2;
                        if (vu4Var.invoke(gg4Var, uf4Var) != dy2Var) {
                        }
                        return dy2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        gg4Var2 = gg4Var;
                        gg4Var2.close();
                        throw th;
                    }
                    lca lcaVar2 = this.b;
                    lcaVar2.getClass();
                    gg4Var = new gg4(file, lcaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((on7) mn7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = z83Var;
        }
        uf4Var = new uf4(this, ix2Var);
        Object obj2 = uf4Var.e;
        i = uf4Var.h;
        dy2Var = dy2.a;
    }

    @Override // ak2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
