// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class vsb implements cx9, zu7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public vsb(int i, boolean z) {
        this.a = i;
        this.b = z;
        dv7.f(i).a(this, dv7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        tsb tsbVar = (tsb) this.c.get(Long.valueOf(j));
        if (this.d || tsbVar == null || tsbVar.e) {
            return;
        }
        e(tsbVar);
        tsbVar.b = Math.max(tsbVar.b, j2 + j3);
        hf4.H(this.a).o(file.getAbsolutePath(), this.b, tsbVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        tsb tsbVar = (tsb) this.c.get(Long.valueOf(j));
        if (this.d || tsbVar == null || tsbVar.e) {
            return;
        }
        e(tsbVar);
        tsbVar.b = Math.max(tsbVar.b, j2);
        tsbVar.c = j2;
        hf4.H(this.a).o(file.getAbsolutePath(), this.b, tsbVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        tsb tsbVar = (tsb) this.c.remove(Long.valueOf(j));
        if (tsbVar == null) {
            return;
        }
        tsbVar.e = true;
        if (tsbVar.d) {
            hf4.H(this.a).b(tsbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        dv7.f(this.a).n(this, dv7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                tsb tsbVar = (tsb) it.next();
                if (tsbVar.d && !tsbVar.e) {
                    hf4.H(this.a).b(tsbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        r0.f = (org.telegram.tgnet.TLRPC.InputFile) r6[1];
        r0.g = (org.telegram.tgnet.TLRPC.InputEncryptedFile) r6[2];
        r0.h = (byte[]) r6[3];
        r0.i = (byte[]) r6[4];
        r0.c = java.lang.Math.max(r0.c, ((java.lang.Long) r6[5]).longValue());
     */
    @Override // zu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != dv7.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            tsb tsbVar = (tsb) it.next();
            if (!tsbVar.e && tsbVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(tsb tsbVar) {
        if (tsbVar.d) {
            return;
        }
        tsbVar.d = true;
        hf4.H(this.a).i0(tsbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
