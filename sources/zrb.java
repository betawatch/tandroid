// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class zrb implements gw9, ut7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public zrb(int i, boolean z) {
        this.a = i;
        this.b = z;
        yt7.f(i).a(this, yt7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        xrb xrbVar = (xrb) this.c.get(Long.valueOf(j));
        if (this.d || xrbVar == null || xrbVar.e) {
            return;
        }
        e(xrbVar);
        xrbVar.b = Math.max(xrbVar.b, j2 + j3);
        df4.H(this.a).o(file.getAbsolutePath(), this.b, xrbVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        xrb xrbVar = (xrb) this.c.get(Long.valueOf(j));
        if (this.d || xrbVar == null || xrbVar.e) {
            return;
        }
        e(xrbVar);
        xrbVar.b = Math.max(xrbVar.b, j2);
        xrbVar.c = j2;
        df4.H(this.a).o(file.getAbsolutePath(), this.b, xrbVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        xrb xrbVar = (xrb) this.c.remove(Long.valueOf(j));
        if (xrbVar == null) {
            return;
        }
        xrbVar.e = true;
        if (xrbVar.d) {
            df4.H(this.a).b(xrbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        yt7.f(this.a).n(this, yt7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                xrb xrbVar = (xrb) it.next();
                if (xrbVar.d && !xrbVar.e) {
                    df4.H(this.a).b(xrbVar.a.getAbsolutePath(), this.b);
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
    @Override // ut7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != yt7.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            xrb xrbVar = (xrb) it.next();
            if (!xrbVar.e && xrbVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(xrb xrbVar) {
        if (xrbVar.d) {
            return;
        }
        xrbVar.d = true;
        df4.H(this.a).i0(xrbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
