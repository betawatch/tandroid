// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ve3 extends hka implements dcb {
    public final String r;
    public final mcb s;

    public ve3(String str, mcb mcbVar) {
        super(new icb[2], new jcb[2]);
        this.r = str;
        q(1024);
        this.s = mcbVar;
    }

    @Override // hka
    public final d93 f() {
        return new icb();
    }

    @Override // hka
    public final f93 g() {
        return new mka(this);
    }

    @Override // y83
    public final String getName() {
        return this.r;
    }

    @Override // hka
    public final b93 h(Throwable th) {
        return new ecb("Unexpected decode error", th);
    }

    @Override // hka
    public final b93 i(d93 d93Var, f93 f93Var, boolean z) {
        icb icbVar = (icb) d93Var;
        jcb jcbVar = (jcb) f93Var;
        try {
            ByteBuffer byteBuffer = icbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            mcb mcbVar = this.s;
            if (z) {
                mcbVar.reset();
            }
            ccb w = mcbVar.w(0, limit, array);
            long j = icbVar.e;
            long j2 = icbVar.r;
            jcbVar.timeUs = j;
            jcbVar.a = w;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            jcbVar.b = j;
            jcbVar.shouldBeSkipped = false;
            return null;
        } catch (ecb e) {
            return e;
        }
    }

    @Override // dcb
    public final void b(long j) {
    }
}
