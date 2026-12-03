// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wf4 implements il2 {
    public final File a;
    public final eea b;
    public final hv5 c;
    public final sf4 d;
    public final AtomicBoolean e;
    public final yn7 f;

    public wf4(File file, eea eeaVar, hv5 hv5Var, sf4 sf4Var) {
        eeaVar.getClass();
        hv5Var.getClass();
        this.a = file;
        this.b = eeaVar;
        this.c = hv5Var;
        this.d = sf4Var;
        this.e = new AtomicBoolean(false);
        this.f = new yn7();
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
        uf4 uf4Var;
        int i;
        boolean e;
        Throwable th;
        df4 df4Var;
        wf4 wf4Var;
        boolean z;
        if (xy2Var instanceof uf4) {
            uf4Var = (uf4) xy2Var;
            int i2 = uf4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                uf4Var.f = i2 - TLObject.FLAG_31;
                Object obj = uf4Var.d;
                i = uf4Var.f;
                if (i != 0) {
                    j4f.b(obj);
                    if (this.e.get()) {
                        jnb.g("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        df4 df4Var2 = new df4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            uf4Var.a = this;
                            uf4Var.b = df4Var2;
                            uf4Var.c = e;
                            uf4Var.f = 1;
                            Object a = w93Var.a(df4Var2, valueOf, uf4Var);
                            Object obj2 = sz2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            wf4Var = this;
                            z = e;
                            obj = a;
                            df4Var = df4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            df4Var = df4Var2;
                            df4Var.close();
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
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = uf4Var.c;
                    df4Var = uf4Var.b;
                    wf4Var = uf4Var.a;
                    try {
                        j4f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = wf4Var;
                        th = th4;
                        try {
                            df4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            gre.a(th, th5);
                            throw th;
                        }
                    }
                }
                df4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        wf4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = wf4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        uf4Var = new uf4(this, xy2Var);
        Object obj3 = uf4Var.d;
        i = uf4Var.f;
        if (i != 0) {
        }
        df4Var.close();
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
        vf4 vf4Var;
        int i;
        sz2 sz2Var;
        File file;
        wn7 wn7Var;
        zu4 zu4Var;
        hg4 hg4Var;
        Throwable th;
        hg4 hg4Var2;
        wf4 wf4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (xy2Var instanceof vf4) {
                            vf4Var = (vf4) xy2Var;
                            int i2 = vf4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                vf4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = vf4Var.e;
                                i = vf4Var.h;
                                sz2Var = sz2.a;
                                if (i != 0) {
                                    j4f.b(obj);
                                    if (this.e.get()) {
                                        jnb.g("StorageConnection has already been disposed.");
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
                                    vf4Var.a = this;
                                    vf4Var.b = ma3Var;
                                    yn7 yn7Var = this.f;
                                    vf4Var.c = yn7Var;
                                    vf4Var.h = 1;
                                    if (yn7Var.d(vf4Var) != sz2Var) {
                                        wn7Var = yn7Var;
                                        zu4Var = ma3Var;
                                    }
                                    return sz2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    hg4Var2 = vf4Var.d;
                                    file2 = (File) vf4Var.c;
                                    wn7Var = (wn7) vf4Var.b;
                                    wf4Var = vf4Var.a;
                                    try {
                                        j4f.b(obj);
                                        try {
                                            hg4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = wf4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? g10.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + wf4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((yn7) wn7Var).f(null);
                                        return ffc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            hg4Var2.close();
                                        } catch (Throwable th4) {
                                            gre.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                wn7 wn7Var2 = (wn7) vf4Var.c;
                                zu4 zu4Var2 = (zu4) vf4Var.b;
                                wf4 wf4Var2 = vf4Var.a;
                                j4f.b(obj);
                                wn7Var = wn7Var2;
                                this = wf4Var2;
                                zu4Var = zu4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                eea eeaVar = this.b;
                                eeaVar.getClass();
                                hg4Var = new hg4(file, eeaVar);
                                vf4Var.a = this;
                                vf4Var.b = wn7Var;
                                vf4Var.c = file;
                                vf4Var.d = hg4Var;
                                vf4Var.h = 2;
                                if (zu4Var.invoke(hg4Var, vf4Var) != sz2Var) {
                                    wf4Var = this;
                                    file2 = file;
                                    hg4Var2 = hg4Var;
                                    hg4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return sz2Var;
                            }
                        }
                        vf4Var.a = this;
                        vf4Var.b = wn7Var;
                        vf4Var.c = file;
                        vf4Var.d = hg4Var;
                        vf4Var.h = 2;
                        if (zu4Var.invoke(hg4Var, vf4Var) != sz2Var) {
                        }
                        return sz2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        hg4Var2 = hg4Var;
                        hg4Var2.close();
                        throw th;
                    }
                    eea eeaVar2 = this.b;
                    eeaVar2.getClass();
                    hg4Var = new hg4(file, eeaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((yn7) wn7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = ma3Var;
        }
        vf4Var = new vf4(this, xy2Var);
        Object obj2 = vf4Var.e;
        i = vf4Var.h;
        sz2Var = sz2.a;
    }

    @Override // il2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
