// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class wf4 implements rl2 {
    public final File a;
    public final sga b;
    public final AtomicBoolean c;

    public wf4(File file, sga sgaVar) {
        sgaVar.getClass();
        this.a = file;
        this.b = sgaVar;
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
        r7 = r1.p(r8);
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
    /* JADX WARN: Type inference failed for: r1v11, types: [wf4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(wf4 wf4Var, hz2 hz2Var) {
        vf4 vf4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (hz2Var instanceof vf4) {
            vf4Var = (vf4) hz2Var;
            int i = vf4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                vf4Var.e = i - TLObject.FLAG_31;
                Object obj = vf4Var.c;
                r1 = vf4Var.e;
                c03 c03Var = c03.a;
                if (r1 != 0) {
                    f7f.b(obj);
                    if (wf4Var.c.get()) {
                        bqb.d("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(wf4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = wf4Var.a;
                        sga sgaVar = wf4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        sga sgaVar2 = wf4Var.b;
                        vf4Var.a = wf4Var;
                        vf4Var.b = fileInputStream2;
                        vf4Var.e = 1;
                        Object p = sgaVar2.p(fileInputStream2);
                        if (p != c03Var) {
                            fileInputStream = fileInputStream2;
                            obj = p;
                        }
                        return c03Var;
                    } catch (Throwable th2) {
                        r1 = wf4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) vf4Var.a;
                    try {
                        f7f.b(obj);
                        m5e.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = vf4Var.b;
                r1 = (wf4) vf4Var.a;
                try {
                    f7f.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                m5e.a(fileInputStream, null);
                return obj;
            }
        }
        vf4Var = new vf4(wf4Var, hz2Var);
        Object obj2 = vf4Var.c;
        r1 = vf4Var.e;
        c03 c03Var2 = c03.a;
        if (r1 != 0) {
        }
        m5e.a(fileInputStream, null);
        return obj2;
    }

    @Override // rl2
    public final void close() {
        this.c.set(true);
    }
}
