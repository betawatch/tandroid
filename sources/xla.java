// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xla extends kp {
    public final /* synthetic */ vla c;
    public final /* synthetic */ uoa d;

    public xla(uoa uoaVar, vla vlaVar) {
        this.d = uoaVar;
        this.c = vlaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r4.getAdapter().d(r9) != 2) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0020, code lost:
    
        if (r4.d(r9) == 2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x003c, code lost:
    
        r1 = 1;
     */
    @Override // kp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        uoa uoaVar = this.d;
        int[] iArr = uoaVar.p1;
        jna jnaVar = uoaVar.R;
        vla vlaVar = this.c;
        int i2 = iArr[uoa.j0(vlaVar.F) ? 1 : 0];
        sc9 adapter = vlaVar.h.getAdapter();
        ana anaVar = uoaVar.K;
        if (adapter != anaVar) {
            int x1 = uoaVar.x1(vlaVar.h.getAdapter());
            yla ylaVar = vlaVar.h;
            if (x1 == -1) {
                if (ylaVar.getAdapter() != jnaVar) {
                    i2 = vlaVar.x.J;
                } else if (vlaVar.h.getAdapter() == jnaVar && uoaVar.w1[5].a.isEmpty()) {
                    i2 = vlaVar.x.J;
                } else {
                    wla wlaVar = vlaVar.x;
                    wlaVar.z1();
                    i2 = wlaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, vlaVar.x.J);
    }
}
