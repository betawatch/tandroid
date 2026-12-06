// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wg4 extends sf4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, cz2 cz2Var) {
        vg4 vg4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (cz2Var instanceof vg4) {
            vg4Var = (vg4) cz2Var;
            int i2 = vg4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                vg4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = vg4Var.c;
                i = vg4Var.e;
                chc chcVar = chc.a;
                if (i != 0) {
                    i6f.b(obj2);
                    if (this.c.get()) {
                        fpb.c("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        xfa xfaVar = this.b;
                        lgc lgcVar = new lgc(fileOutputStream3);
                        vg4Var.a = fileOutputStream3;
                        vg4Var.b = fileOutputStream3;
                        vg4Var.e = 1;
                        xfaVar.l(obj, lgcVar);
                        xz2 xz2Var = xz2.a;
                        if (chcVar == xz2Var) {
                            return xz2Var;
                        }
                        fileOutputStream2 = fileOutputStream3;
                        fileOutputStream = fileOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream3;
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = vg4Var.b;
                    fileOutputStream = vg4Var.a;
                    try {
                        i6f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            t4e.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                t4e.a(fileOutputStream, null);
                return chcVar;
            }
        }
        vg4Var = new vg4(this, cz2Var);
        Object obj22 = vg4Var.c;
        i = vg4Var.e;
        chc chcVar2 = chc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        t4e.a(fileOutputStream, null);
        return chcVar2;
    }
}
