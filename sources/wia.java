// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wia extends yo {
    public final /* synthetic */ uia c;
    public final /* synthetic */ sla d;

    public wia(sla slaVar, uia uiaVar) {
        this.d = slaVar;
        this.c = uiaVar;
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
    @Override // yo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        sla slaVar = this.d;
        int[] iArr = slaVar.p1;
        ika ikaVar = slaVar.R;
        uia uiaVar = this.c;
        int i2 = iArr[sla.j0(uiaVar.F) ? 1 : 0];
        r99 adapter = uiaVar.h.getAdapter();
        zja zjaVar = slaVar.K;
        if (adapter != zjaVar) {
            int x1 = slaVar.x1(uiaVar.h.getAdapter());
            xia xiaVar = uiaVar.h;
            if (x1 == -1) {
                if (xiaVar.getAdapter() != ikaVar) {
                    i2 = uiaVar.x.J;
                } else if (uiaVar.h.getAdapter() == ikaVar && slaVar.w1[5].a.isEmpty()) {
                    i2 = uiaVar.x.J;
                } else {
                    via viaVar = uiaVar.x;
                    viaVar.z1();
                    i2 = viaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, uiaVar.x.J);
    }
}
