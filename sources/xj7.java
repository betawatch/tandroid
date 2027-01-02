// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xj7 implements ft5 {
    public static final qii j = new qii(23);
    public final uw2 a;
    public final File b;
    public final aj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final zk7 g;
    public final neb h;
    public final neb i;

    public xj7(uw2 uw2Var, File file) {
        uw2Var.getClass();
        this.a = uw2Var;
        this.b = file;
        Object obj = ak7.b;
        this.c = new aj1(new i73(file, null, (byte) 1), j24.a, -2, a21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new zk7();
        this.h = new neb(new uj7(this, (byte) 1));
        this.i = new neb(new uj7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                ez.e(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // ft5
    public final Object a(v73 v73Var) {
        if (this.i.b == hjh.d) {
            return v4h.c(this.a, new tj7(this, null, (byte) 1), v73Var);
        }
        return new Integer(zda.b.nativeIncrementAndGetCounterValue(((zda) this.i.getValue()).a));
    }

    @Override // ft5
    public final Object b(iw2 iw2Var) {
        if (this.i.b == hjh.d) {
            return v4h.c(this.a, new tj7(this, null, (byte) 0), iw2Var);
        }
        return new Integer(zda.b.nativeGetCounterValue(((zda) this.i.getValue()).a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0078, code lost:
    
        if (r10.d(r0) != r6) goto L26;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b4 A[Catch: all -> 0x00d8, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00d8, blocks: (B:16:0x00b4, B:30:0x00d4, B:31:0x00d7), top: B:7:0x0022, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d4 A[Catch: all -> 0x00d8, TRY_ENTER, TryCatch #3 {all -> 0x00d8, blocks: (B:16:0x00b4, B:30:0x00d4, B:31:0x00d7), top: B:7:0x0022, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r8v21, types: [xk7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, ns4] */
    @Override // ft5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ns4 ns4Var, iw2 iw2Var) {
        vj7 vj7Var;
        Object obj;
        int i;
        dx2 dx2Var;
        zk7 zk7Var;
        ns4 ns4Var2;
        Throwable th;
        Object k;
        xk7 xk7Var;
        ns4 ns4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        xk7 xk7Var2;
        try {
            try {
                try {
                    if (iw2Var instanceof vj7) {
                        vj7Var = (vj7) iw2Var;
                        int i2 = vj7Var.f;
                        if ((i2 & TLObject.FLAG_31) != 0) {
                            vj7Var.f = i2 - TLObject.FLAG_31;
                            obj = vj7Var.d;
                            i = vj7Var.f;
                            dx2Var = dx2.a;
                            if (i != 0) {
                                d8i.b(obj);
                                vj7Var.a = this;
                                vj7Var.b = ns4Var;
                                zk7Var = this.g;
                                vj7Var.c = zk7Var;
                                vj7Var.f = 1;
                                ns4Var2 = ns4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            fce.b("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) vj7Var.c;
                                        closeable = (Closeable) vj7Var.b;
                                        xk7Var2 = (xk7) vj7Var.a;
                                        try {
                                            d8i.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                vmh.a(closeable, null);
                                                ((zk7) xk7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = xk7Var2;
                                                ((zk7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) vj7Var.c;
                                    xk7Var = (xk7) vj7Var.b;
                                    ns4Var3 = (ns4) vj7Var.a;
                                    try {
                                        d8i.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            vj7Var.a = xk7Var;
                                            vj7Var.b = closeable;
                                            vj7Var.c = fileLock2;
                                            vj7Var.f = 3;
                                            invoke = ns4Var3.invoke(vj7Var);
                                            if (invoke != dx2Var) {
                                                xk7Var2 = xk7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                vmh.a(closeable, null);
                                                ((zk7) xk7Var2).f(null);
                                                return obj;
                                            }
                                            return dx2Var;
                                        } catch (Throwable th4) {
                                            fileLock = fileLock2;
                                            th = th4;
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        fileLock = null;
                                        if (fileLock != null) {
                                        }
                                        throw th;
                                    }
                                }
                                ?? r8 = (xk7) vj7Var.c;
                                ns4 ns4Var4 = (ns4) vj7Var.b;
                                xj7 xj7Var = (xj7) vj7Var.a;
                                d8i.b(obj);
                                zk7Var = r8;
                                this = xj7Var;
                                ns4Var2 = ns4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            qii qiiVar = j;
                            vj7Var.a = ns4Var2;
                            vj7Var.b = zk7Var;
                            vj7Var.c = fileOutputStream;
                            vj7Var.f = 2;
                            k = qiiVar.k(fileOutputStream, vj7Var);
                            if (k != dx2Var) {
                                zk7 zk7Var2 = zk7Var;
                                obj = k;
                                xk7Var = zk7Var2;
                                ns4Var3 = ns4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                vj7Var.a = xk7Var;
                                vj7Var.b = closeable;
                                vj7Var.c = fileLock2;
                                vj7Var.f = 3;
                                invoke = ns4Var3.invoke(vj7Var);
                                if (invoke != dx2Var) {
                                }
                            }
                            return dx2Var;
                        }
                    }
                    qii qiiVar2 = j;
                    vj7Var.a = ns4Var2;
                    vj7Var.b = zk7Var;
                    vj7Var.c = fileOutputStream;
                    vj7Var.f = 2;
                    k = qiiVar2.k(fileOutputStream, vj7Var);
                    if (k != dx2Var) {
                    }
                    return dx2Var;
                } catch (Throwable th6) {
                    th = th6;
                    fileLock = null;
                    if (fileLock != null) {
                    }
                    throw th;
                }
                if (i != 0) {
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream((File) this.h.getValue());
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            obj = vj7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                vmh.a(ns4Var, th8);
                throw th9;
            }
        }
        vj7Var = new vj7(this, iw2Var);
        obj = vj7Var.d;
        i = vj7Var.f;
        dx2Var = dx2.a;
    }

    @Override // ft5
    public final zm4 d() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d4 A[Catch: all -> 0x00f0, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00f0, blocks: (B:15:0x00d4, B:31:0x00ec, B:32:0x00ef), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ec A[Catch: all -> 0x00f0, TRY_ENTER, TryCatch #1 {all -> 0x00f0, blocks: (B:15:0x00d4, B:31:0x00ec, B:32:0x00ef), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r18v0, types: [bt4] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, wj7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [zk7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // ft5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bt4 bt4Var, iw2 iw2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        zk7 zk7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (iw2Var instanceof wj7) {
                wj7 wj7Var = (wj7) iw2Var;
                int i = wj7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    wj7Var.h = i - TLObject.FLAG_31;
                    r3 = wj7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            zk7Var = r3.a;
                            try {
                                d8i.b(obj);
                                z = r1;
                                if (z) {
                                    zk7Var.f(null);
                                }
                                return obj;
                            } catch (Throwable th) {
                                th = th;
                                if (r1 != 0) {
                                }
                                throw th;
                            }
                        }
                        if (r4 != 2) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        zk7 zk7Var2 = r3.a;
                        try {
                            d8i.b(obj);
                            r1 = z2;
                            r3 = zk7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                vmh.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                zk7Var = r3;
                                if (r1 != 0) {
                                    zk7Var.f(null);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (fileLock2 != null) {
                            }
                            throw th;
                        }
                    }
                    d8i.b(obj);
                    zk7 zk7Var3 = this.g;
                    boolean e = zk7Var3.e();
                    dx2 dx2Var = dx2.a;
                    try {
                        if (e) {
                            FileInputStream fileInputStream2 = new FileInputStream((File) this.h.getValue());
                            try {
                                try {
                                    fileLock = fileInputStream2.getChannel().tryLock(0L, Long.MAX_VALUE, true);
                                } catch (Throwable th4) {
                                    th = th4;
                                    fileLock2 = null;
                                    if (fileLock2 != null) {
                                    }
                                    throw th;
                                }
                            } catch (IOException e2) {
                                String message = e2.getMessage();
                                if (message != null) {
                                    String str = this.f;
                                    str.getClass();
                                    if (message.startsWith(str)) {
                                        fileLock = null;
                                    }
                                }
                                String message2 = e2.getMessage();
                                if (message2 == null || !message2.startsWith("Resource deadlock would occur")) {
                                    throw e2;
                                }
                                fileLock = null;
                            }
                            try {
                                Boolean valueOf = Boolean.valueOf(fileLock != null);
                                r3.a = zk7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = bt4Var.invoke(valueOf, r3);
                                if (obj != dx2Var) {
                                    fileLock2 = fileLock;
                                    r3 = zk7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    vmh.a(fileInputStream, null);
                                    if (r1 != 0) {
                                    }
                                    return obj;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                fileLock2 = fileLock;
                                if (fileLock2 != null) {
                                    fileLock2.release();
                                }
                                throw th;
                            }
                        } else {
                            Boolean bool = Boolean.FALSE;
                            r3.a = zk7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = bt4Var.invoke(bool, r3);
                            if (obj != dx2Var) {
                                zk7Var = zk7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return dx2Var;
                    } catch (Throwable th6) {
                        th = th6;
                        zk7Var = zk7Var3;
                        r1 = e;
                        if (r1 != 0) {
                        }
                        throw th;
                    }
                }
            }
            if (r4 == 0) {
            }
        } catch (Throwable th7) {
            try {
                throw th7;
            } catch (Throwable th8) {
                try {
                    vmh.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    zk7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new wj7(this, iw2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
