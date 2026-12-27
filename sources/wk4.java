// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class wk4 implements ao2 {
    public final File a;
    public final cqa b;
    public final AtomicBoolean c;

    public wk4(File file, cqa cqaVar) {
        cqaVar.getClass();
        this.a = file;
        this.b = cqaVar;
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
        r7 = r1.g(r8);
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
    
        return r1.c();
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
    /* JADX WARN: Type inference failed for: r1v11, types: [wk4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(wk4 wk4Var, p13 p13Var) {
        vk4 vk4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (p13Var instanceof vk4) {
            vk4Var = (vk4) p13Var;
            int i = vk4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                vk4Var.e = i - TLObject.FLAG_31;
                Object obj = vk4Var.c;
                r1 = vk4Var.e;
                k23 k23Var = k23.a;
                if (r1 != 0) {
                    c4h.b(obj);
                    if (wk4Var.c.get()) {
                        ujd.b("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(wk4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = wk4Var.a;
                        cqa cqaVar = wk4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        cqa cqaVar2 = wk4Var.b;
                        vk4Var.a = wk4Var;
                        vk4Var.b = fileInputStream2;
                        vk4Var.e = 1;
                        Object g = cqaVar2.g(fileInputStream2);
                        if (g != k23Var) {
                            fileInputStream = fileInputStream2;
                            obj = g;
                        }
                        return k23Var;
                    } catch (Throwable th2) {
                        r1 = wk4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) vk4Var.a;
                    try {
                        c4h.b(obj);
                        z3g.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = vk4Var.b;
                r1 = (wk4) vk4Var.a;
                try {
                    c4h.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                z3g.a(fileInputStream, null);
                return obj;
            }
        }
        vk4Var = new vk4(wk4Var, p13Var);
        Object obj2 = vk4Var.c;
        r1 = vk4Var.e;
        k23 k23Var2 = k23.a;
        if (r1 != 0) {
        }
        z3g.a(fileInputStream, null);
        return obj2;
    }

    @Override // ao2
    public final void close() {
        this.c.set(true);
    }
}
