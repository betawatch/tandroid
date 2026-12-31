// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yf3 extends epa implements lhb {
    public final String r;
    public final uhb s;

    public yf3(String str, uhb uhbVar) {
        super(new qhb[2], new rhb[2]);
        this.r = str;
        q(1024);
        this.s = uhbVar;
    }

    @Override // epa
    public final ia3 f() {
        return new qhb();
    }

    @Override // epa
    public final ka3 g() {
        return new jpa(this);
    }

    @Override // da3
    public final String getName() {
        return this.r;
    }

    @Override // epa
    public final ga3 h(Throwable th) {
        return new mhb("Unexpected decode error", th);
    }

    @Override // epa
    public final ga3 i(ia3 ia3Var, ka3 ka3Var, boolean z) {
        qhb qhbVar = (qhb) ia3Var;
        rhb rhbVar = (rhb) ka3Var;
        try {
            ByteBuffer byteBuffer = qhbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            uhb uhbVar = this.s;
            if (z) {
                uhbVar.reset();
            }
            khb g0 = uhbVar.g0(0, limit, array);
            long j = qhbVar.e;
            long j2 = qhbVar.r;
            rhbVar.timeUs = j;
            rhbVar.a = g0;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            rhbVar.b = j;
            rhbVar.shouldBeSkipped = false;
            return null;
        } catch (mhb e) {
            return e;
        }
    }

    @Override // lhb
    public final void b(long j) {
    }
}
