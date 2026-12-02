// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xf4 implements il2 {
    public final File a;
    public final fea b;
    public final iv5 c;
    public final tf4 d;
    public final AtomicBoolean e;
    public final zn7 f;

    public xf4(File file, fea feaVar, iv5 iv5Var, tf4 tf4Var) {
        feaVar.getClass();
        iv5Var.getClass();
        this.a = file;
        this.b = feaVar;
        this.c = iv5Var;
        this.d = tf4Var;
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
    public final Object a(w93 w93Var, xy2 xy2Var) {
        vf4 vf4Var;
        int i;
        boolean e;
        Throwable th;
        ef4 ef4Var;
        xf4 xf4Var;
        boolean z;
        if (xy2Var instanceof vf4) {
            vf4Var = (vf4) xy2Var;
            int i2 = vf4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                vf4Var.f = i2 - TLObject.FLAG_31;
                Object obj = vf4Var.d;
                i = vf4Var.f;
                if (i != 0) {
                    k4f.b(obj);
                    if (this.e.get()) {
                        knb.g("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        ef4 ef4Var2 = new ef4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            vf4Var.a = this;
                            vf4Var.b = ef4Var2;
                            vf4Var.c = e;
                            vf4Var.f = 1;
                            Object a = w93Var.a(ef4Var2, valueOf, vf4Var);
                            Object obj2 = sz2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            xf4Var = this;
                            z = e;
                            obj = a;
                            ef4Var = ef4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            ef4Var = ef4Var2;
                            ef4Var.close();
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
                    z = vf4Var.c;
                    ef4Var = vf4Var.b;
                    xf4Var = vf4Var.a;
                    try {
                        k4f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = xf4Var;
                        th = th4;
                        try {
                            ef4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            hre.a(th, th5);
                            throw th;
                        }
                    }
                }
                ef4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        xf4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = xf4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        vf4Var = new vf4(this, xy2Var);
        Object obj3 = vf4Var.d;
        i = vf4Var.f;
        if (i != 0) {
        }
        ef4Var.close();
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
    public final Object b(ma3 ma3Var, xy2 xy2Var) {
        wf4 wf4Var;
        int i;
        sz2 sz2Var;
        File file;
        xn7 xn7Var;
        av4 av4Var;
        ig4 ig4Var;
        Throwable th;
        ig4 ig4Var2;
        xf4 xf4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (xy2Var instanceof wf4) {
                            wf4Var = (wf4) xy2Var;
                            int i2 = wf4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                wf4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = wf4Var.e;
                                i = wf4Var.h;
                                sz2Var = sz2.a;
                                if (i != 0) {
                                    k4f.b(obj);
                                    if (this.e.get()) {
                                        knb.g("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            ig.f(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    wf4Var.a = this;
                                    wf4Var.b = ma3Var;
                                    zn7 zn7Var = this.f;
                                    wf4Var.c = zn7Var;
                                    wf4Var.h = 1;
                                    if (zn7Var.d(wf4Var) != sz2Var) {
                                        xn7Var = zn7Var;
                                        av4Var = ma3Var;
                                    }
                                    return sz2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        knb.g("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ig4Var2 = wf4Var.d;
                                    file2 = (File) wf4Var.c;
                                    xn7Var = (xn7) wf4Var.b;
                                    xf4Var = wf4Var.a;
                                    try {
                                        k4f.b(obj);
                                        try {
                                            ig4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = xf4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? g10.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + xf4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((zn7) xn7Var).f(null);
                                        return gfc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            ig4Var2.close();
                                        } catch (Throwable th4) {
                                            hre.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                xn7 xn7Var2 = (xn7) wf4Var.c;
                                av4 av4Var2 = (av4) wf4Var.b;
                                xf4 xf4Var2 = wf4Var.a;
                                k4f.b(obj);
                                xn7Var = xn7Var2;
                                this = xf4Var2;
                                av4Var = av4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                fea feaVar = this.b;
                                feaVar.getClass();
                                ig4Var = new ig4(file, feaVar);
                                wf4Var.a = this;
                                wf4Var.b = xn7Var;
                                wf4Var.c = file;
                                wf4Var.d = ig4Var;
                                wf4Var.h = 2;
                                if (av4Var.invoke(ig4Var, wf4Var) != sz2Var) {
                                    xf4Var = this;
                                    file2 = file;
                                    ig4Var2 = ig4Var;
                                    ig4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return sz2Var;
                            }
                        }
                        wf4Var.a = this;
                        wf4Var.b = xn7Var;
                        wf4Var.c = file;
                        wf4Var.d = ig4Var;
                        wf4Var.h = 2;
                        if (av4Var.invoke(ig4Var, wf4Var) != sz2Var) {
                        }
                        return sz2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        ig4Var2 = ig4Var;
                        ig4Var2.close();
                        throw th;
                    }
                    fea feaVar2 = this.b;
                    feaVar2.getClass();
                    ig4Var = new ig4(file, feaVar2);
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
            file = ma3Var;
        }
        wf4Var = new wf4(this, xy2Var);
        Object obj2 = wf4Var.e;
        i = wf4Var.h;
        sz2Var = sz2.a;
    }

    @Override // il2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
