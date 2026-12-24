// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wg3 extends rxa implements wqb {
    public final String r;
    public final frb s;

    public wg3(String str, frb frbVar) {
        super(new brb[2], new crb[2]);
        this.r = str;
        q(1024);
        this.s = frbVar;
    }

    @Override // rxa
    public final ic3 f() {
        return new brb();
    }

    @Override // rxa
    public final kc3 g() {
        return new wxa(this);
    }

    @Override // dc3
    public final String getName() {
        return this.r;
    }

    @Override // rxa
    public final gc3 h(Throwable th) {
        return new xqb("Unexpected decode error", th);
    }

    @Override // rxa
    public final gc3 i(ic3 ic3Var, kc3 kc3Var, boolean z) {
        brb brbVar = (brb) ic3Var;
        crb crbVar = (crb) kc3Var;
        try {
            ByteBuffer byteBuffer = brbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            frb frbVar = this.s;
            if (z) {
                frbVar.reset();
            }
            vqb k = frbVar.k(0, limit, array);
            long j = brbVar.e;
            long j2 = brbVar.r;
            crbVar.timeUs = j;
            crbVar.a = k;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            crbVar.b = j;
            crbVar.shouldBeSkipped = false;
            return null;
        } catch (xqb e) {
            return e;
        }
    }

    @Override // wqb
    public final void b(long j) {
    }
}
