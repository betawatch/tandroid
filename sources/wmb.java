// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wmb implements qr9, ap7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public wmb(int i, boolean z) {
        this.a = i;
        this.b = z;
        ep7.f(i).a(this, ep7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        umb umbVar = (umb) this.c.get(Long.valueOf(j));
        if (this.d || umbVar == null || umbVar.e) {
            return;
        }
        e(umbVar);
        umbVar.b = Math.max(umbVar.b, j2 + j3);
        tc4.H(this.a).o(file.getAbsolutePath(), this.b, umbVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        umb umbVar = (umb) this.c.get(Long.valueOf(j));
        if (this.d || umbVar == null || umbVar.e) {
            return;
        }
        e(umbVar);
        umbVar.b = Math.max(umbVar.b, j2);
        umbVar.c = j2;
        tc4.H(this.a).o(file.getAbsolutePath(), this.b, umbVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        umb umbVar = (umb) this.c.remove(Long.valueOf(j));
        if (umbVar == null) {
            return;
        }
        umbVar.e = true;
        if (umbVar.d) {
            tc4.H(this.a).b(umbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        ep7.f(this.a).n(this, ep7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                umb umbVar = (umb) it.next();
                if (umbVar.d && !umbVar.e) {
                    tc4.H(this.a).b(umbVar.a.getAbsolutePath(), this.b);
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
    @Override // ap7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != ep7.U1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            umb umbVar = (umb) it.next();
            if (!umbVar.e && umbVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(umb umbVar) {
        if (umbVar.d) {
            return;
        }
        umbVar.d = true;
        tc4.H(this.a).h0(umbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
