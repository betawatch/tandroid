// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vw7 implements j46 {
    public static final nu7 j = new nu7();
    public final k23 a;
    public final File b;
    public final ol1 c;
    public final String d;
    public final String e;
    public final String f;
    public final wx7 g;
    public final d1c h;
    public final d1c i;

    public vw7(k23 k23Var, File file) {
        k23Var.getClass();
        this.a = k23Var;
        this.b = file;
        Object obj = yw7.b;
        this.c = new ol1(new fd3(file, null, (byte) 1), v94.a, -2, y31.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new wx7();
        this.h = new d1c(new sw7(this, (byte) 1));
        this.i = new d1c(new sw7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                a00.b(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // j46
    public final Object a(sd3 sd3Var) {
        if (this.i.b == sye.c) {
            return bje.c(this.a, new rw7(this, null, (byte) 1), sd3Var);
        }
        return new Integer(zxa.b.nativeIncrementAndGetCounterValue(((zxa) this.i.getValue()).a));
    }

    @Override // j46
    public final Object b(x13 x13Var) {
        if (this.i.b == sye.c) {
            return bje.c(this.a, new rw7(this, null, (byte) 0), x13Var);
        }
        return new Integer(zxa.b.nativeGetCounterValue(((zxa) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [ux7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [c15, java.io.Closeable, java.lang.Object] */
    @Override // j46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(c15 c15Var, x13 x13Var) {
        tw7 tw7Var;
        Object obj;
        int i;
        t23 t23Var;
        wx7 wx7Var;
        c15 c15Var2;
        Throwable th;
        Object i2;
        ux7 ux7Var;
        c15 c15Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        ux7 ux7Var2;
        try {
            try {
                try {
                    if (x13Var instanceof tw7) {
                        tw7Var = (tw7) x13Var;
                        int i3 = tw7Var.f;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            tw7Var.f = i3 - TLObject.FLAG_31;
                            obj = tw7Var.d;
                            i = tw7Var.f;
                            t23Var = t23.a;
                            if (i != 0) {
                                jmf.b(obj);
                                tw7Var.a = this;
                                tw7Var.b = c15Var;
                                wx7Var = this.g;
                                tw7Var.c = wx7Var;
                                tw7Var.f = 1;
                                c15Var2 = c15Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) tw7Var.c;
                                        closeable = (Closeable) tw7Var.b;
                                        ux7Var2 = (ux7) tw7Var.a;
                                        try {
                                            jmf.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                yke.a(closeable, null);
                                                ((wx7) ux7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = ux7Var2;
                                                ((wx7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) tw7Var.c;
                                    ux7Var = (ux7) tw7Var.b;
                                    c15Var3 = (c15) tw7Var.a;
                                    try {
                                        jmf.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            tw7Var.a = ux7Var;
                                            tw7Var.b = closeable;
                                            tw7Var.c = fileLock2;
                                            tw7Var.f = 3;
                                            invoke = c15Var3.invoke(tw7Var);
                                            if (invoke != t23Var) {
                                                ux7Var2 = ux7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                yke.a(closeable, null);
                                                ((wx7) ux7Var2).f(null);
                                                return obj;
                                            }
                                            return t23Var;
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
                                ?? r8 = (ux7) tw7Var.c;
                                c15 c15Var4 = (c15) tw7Var.b;
                                vw7 vw7Var = (vw7) tw7Var.a;
                                jmf.b(obj);
                                wx7Var = r8;
                                this = vw7Var;
                                c15Var2 = c15Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            nu7 nu7Var = j;
                            tw7Var.a = c15Var2;
                            tw7Var.b = wx7Var;
                            tw7Var.c = fileOutputStream;
                            tw7Var.f = 2;
                            i2 = nu7Var.i(fileOutputStream, tw7Var);
                            if (i2 != t23Var) {
                                wx7 wx7Var2 = wx7Var;
                                obj = i2;
                                ux7Var = wx7Var2;
                                c15Var3 = c15Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                tw7Var.a = ux7Var;
                                tw7Var.b = closeable;
                                tw7Var.c = fileLock2;
                                tw7Var.f = 3;
                                invoke = c15Var3.invoke(tw7Var);
                                if (invoke != t23Var) {
                                }
                            }
                            return t23Var;
                        }
                    }
                    nu7 nu7Var2 = j;
                    tw7Var.a = c15Var2;
                    tw7Var.b = wx7Var;
                    tw7Var.c = fileOutputStream;
                    tw7Var.f = 2;
                    i2 = nu7Var2.i(fileOutputStream, tw7Var);
                    if (i2 != t23Var) {
                    }
                    return t23Var;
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
            obj = tw7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                yke.a(c15Var, th8);
                throw th9;
            }
        }
        tw7Var = new tw7(this, x13Var);
        obj = tw7Var.d;
        i = tw7Var.f;
        t23Var = t23.a;
    }

    @Override // j46
    public final iv4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [q15] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, uw7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [wx7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // j46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(q15 q15Var, x13 x13Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        wx7 wx7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (x13Var instanceof uw7) {
                uw7 uw7Var = (uw7) x13Var;
                int i = uw7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    uw7Var.h = i - TLObject.FLAG_31;
                    r3 = uw7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            wx7Var = r3.a;
                            try {
                                jmf.b(obj);
                                z = r1;
                                if (z) {
                                    wx7Var.f(null);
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
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        wx7 wx7Var2 = r3.a;
                        try {
                            jmf.b(obj);
                            r1 = z2;
                            r3 = wx7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                yke.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                wx7Var = r3;
                                if (r1 != 0) {
                                    wx7Var.f(null);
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
                    jmf.b(obj);
                    wx7 wx7Var3 = this.g;
                    boolean e = wx7Var3.e();
                    t23 t23Var = t23.a;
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
                                r3.a = wx7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = q15Var.invoke(valueOf, r3);
                                if (obj != t23Var) {
                                    fileLock2 = fileLock;
                                    r3 = wx7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    yke.a(fileInputStream, null);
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
                            r3.a = wx7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = q15Var.invoke(bool, r3);
                            if (obj != t23Var) {
                                wx7Var = wx7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return t23Var;
                    } catch (Throwable th6) {
                        th = th6;
                        wx7Var = wx7Var3;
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
                    yke.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    wx7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new uw7(this, x13Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
