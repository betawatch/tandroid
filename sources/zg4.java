// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zg4 extends vf4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, ez2 ez2Var) {
        yg4 yg4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (ez2Var instanceof yg4) {
            yg4Var = (yg4) ez2Var;
            int i2 = yg4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yg4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = yg4Var.c;
                i = yg4Var.e;
                mhc mhcVar = mhc.a;
                if (i != 0) {
                    w6f.b(obj2);
                    if (this.c.get()) {
                        xpb.d("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        kga kgaVar = this.b;
                        tgc tgcVar = new tgc(fileOutputStream3);
                        yg4Var.a = fileOutputStream3;
                        yg4Var.b = fileOutputStream3;
                        yg4Var.e = 1;
                        kgaVar.o(obj, tgcVar);
                        zz2 zz2Var = zz2.a;
                        if (mhcVar == zz2Var) {
                            return zz2Var;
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
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = yg4Var.b;
                    fileOutputStream = yg4Var.a;
                    try {
                        w6f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            f5e.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                f5e.a(fileOutputStream, null);
                return mhcVar;
            }
        }
        yg4Var = new yg4(this, ez2Var);
        Object obj22 = yg4Var.c;
        i = yg4Var.e;
        mhc mhcVar2 = mhc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        f5e.a(fileOutputStream, null);
        return mhcVar2;
    }
}
