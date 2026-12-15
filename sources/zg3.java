// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zg3 extends mva implements dob {
    public final String r;
    public final mob s;

    public zg3(String str, mob mobVar) {
        super(new iob[2], new job[2]);
        this.r = str;
        q(1024);
        this.s = mobVar;
    }

    @Override // mva
    public final nc3 f() {
        return new iob();
    }

    @Override // mva
    public final pc3 g() {
        return new rva(this);
    }

    @Override // ic3
    public final String getName() {
        return this.r;
    }

    @Override // mva
    public final lc3 h(Throwable th) {
        return new eob("Unexpected decode error", th);
    }

    @Override // mva
    public final lc3 i(nc3 nc3Var, pc3 pc3Var, boolean z) {
        iob iobVar = (iob) nc3Var;
        job jobVar = (job) pc3Var;
        try {
            ByteBuffer byteBuffer = iobVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            mob mobVar = this.s;
            if (z) {
                mobVar.reset();
            }
            cob i = mobVar.i(0, limit, array);
            long j = iobVar.e;
            long j2 = iobVar.r;
            jobVar.timeUs = j;
            jobVar.a = i;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            jobVar.b = j;
            jobVar.shouldBeSkipped = false;
            return null;
        } catch (eob e) {
            return e;
        }
    }

    @Override // dob
    public final void b(long j) {
    }
}
