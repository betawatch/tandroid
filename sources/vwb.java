// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vwb implements zz9, tw7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public vwb(int i, boolean z) {
        this.a = i;
        this.b = z;
        xw7.f(i).a(this, xw7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        twb twbVar = (twb) this.c.get(Long.valueOf(j));
        if (this.d || twbVar == null || twbVar.e) {
            return;
        }
        e(twbVar);
        twbVar.b = Math.max(twbVar.b, j2 + j3);
        uf4.I(this.a).p(file.getAbsolutePath(), this.b, twbVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        twb twbVar = (twb) this.c.get(Long.valueOf(j));
        if (this.d || twbVar == null || twbVar.e) {
            return;
        }
        e(twbVar);
        twbVar.b = Math.max(twbVar.b, j2);
        twbVar.c = j2;
        uf4.I(this.a).p(file.getAbsolutePath(), this.b, twbVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        twb twbVar = (twb) this.c.remove(Long.valueOf(j));
        if (twbVar == null) {
            return;
        }
        twbVar.e = true;
        if (twbVar.d) {
            uf4.I(this.a).b(twbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        xw7.f(this.a).n(this, xw7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                twb twbVar = (twb) it.next();
                if (twbVar.d && !twbVar.e) {
                    uf4.I(this.a).b(twbVar.a.getAbsolutePath(), this.b);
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
    @Override // tw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != xw7.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            twb twbVar = (twb) it.next();
            if (!twbVar.e && twbVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(twb twbVar) {
        if (twbVar.d) {
            return;
        }
        twbVar.d = true;
        uf4.I(this.a).j0(twbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
