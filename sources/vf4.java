// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class vf4 implements rl2 {
    public final File a;
    public final kga b;
    public final AtomicBoolean c;

    public vf4(File file, kga kgaVar) {
        kgaVar.getClass();
        this.a = file;
        this.b = kgaVar;
        this.c = new AtomicBoolean(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(5:11|12|13|14|15)(2:25|26))(3:27|28|29))(2:40|(6:44|45|47|48|(1:50)|51)(2:42|43))|30|31))|69|6|7|(0)(0)|30|31|(3:(1:21)|(0)|(1:36))) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0083, code lost:
    
        r8 = new java.io.FileInputStream(r7.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x008a, code lost:
    
        r0.a = r8;
        r0.b = null;
        r0.e = 2;
        r7 = r1.s(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0094, code lost:
    
        if (r7 != r5) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0097, code lost:
    
        r8 = r7;
        r7 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x009e, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x009f, code lost:
    
        r8 = r7;
        r7 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ac, code lost:
    
        return r1.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0078, code lost:
    
        r7 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [vf4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(vf4 vf4Var, ez2 ez2Var) {
        uf4 uf4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (ez2Var instanceof uf4) {
            uf4Var = (uf4) ez2Var;
            int i = uf4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                uf4Var.e = i - TLObject.FLAG_31;
                Object obj = uf4Var.c;
                r1 = uf4Var.e;
                zz2 zz2Var = zz2.a;
                if (r1 != 0) {
                    w6f.b(obj);
                    if (vf4Var.c.get()) {
                        xpb.d("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(vf4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = vf4Var.a;
                        kga kgaVar = vf4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        kga kgaVar2 = vf4Var.b;
                        uf4Var.a = vf4Var;
                        uf4Var.b = fileInputStream2;
                        uf4Var.e = 1;
                        Object s = kgaVar2.s(fileInputStream2);
                        if (s != zz2Var) {
                            fileInputStream = fileInputStream2;
                            obj = s;
                        }
                        return zz2Var;
                    } catch (Throwable th2) {
                        r1 = vf4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) uf4Var.a;
                    try {
                        w6f.b(obj);
                        f5e.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = uf4Var.b;
                r1 = (vf4) uf4Var.a;
                try {
                    w6f.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                f5e.a(fileInputStream, null);
                return obj;
            }
        }
        uf4Var = new uf4(vf4Var, ez2Var);
        Object obj2 = uf4Var.c;
        r1 = uf4Var.e;
        zz2 zz2Var2 = zz2.a;
        if (r1 != 0) {
        }
        f5e.a(fileInputStream, null);
        return obj2;
    }

    @Override // rl2
    public final void close() {
        this.c.set(true);
    }
}
