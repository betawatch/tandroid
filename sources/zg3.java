// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zg3 extends qva implements nob {
    public final String r;
    public final wob s;

    public zg3(String str, wob wobVar) {
        super(new sob[2], new tob[2]);
        this.r = str;
        q(1024);
        this.s = wobVar;
    }

    @Override // qva
    public final nc3 f() {
        return new sob();
    }

    @Override // qva
    public final pc3 g() {
        return new vva(this);
    }

    @Override // ic3
    public final String getName() {
        return this.r;
    }

    @Override // qva
    public final lc3 h(Throwable th) {
        return new oob("Unexpected decode error", th);
    }

    @Override // qva
    public final lc3 i(nc3 nc3Var, pc3 pc3Var, boolean z) {
        sob sobVar = (sob) nc3Var;
        tob tobVar = (tob) pc3Var;
        try {
            ByteBuffer byteBuffer = sobVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            wob wobVar = this.s;
            if (z) {
                wobVar.reset();
            }
            mob j = wobVar.j(0, limit, array);
            long j2 = sobVar.e;
            long j3 = sobVar.r;
            tobVar.timeUs = j2;
            tobVar.a = j;
            if (j3 != Long.MAX_VALUE) {
                j2 = j3;
            }
            tobVar.b = j2;
            tobVar.shouldBeSkipped = false;
            return null;
        } catch (oob e) {
            return e;
        }
    }

    @Override // nob
    public final void b(long j) {
    }
}
