// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class we2 extends hd2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ long h1;
    public final /* synthetic */ nf2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we2(nf2 nf2Var, long j, long j2, klb klbVar, mlb mlbVar, mlb mlbVar2, String str, int i, boolean[] zArr, long j3) {
        super(j, j2, klbVar, mlbVar, mlbVar2, str, i, true, false, null);
        this.i1 = nf2Var;
        this.g1 = zArr;
        this.h1 = j3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            nf2 nf2Var = this.i1;
            if (d41.a(nf2Var)) {
                long j = this.h1;
                if (j > 0) {
                    w8d b2 = getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        d41.C(b2.first_name, nf2Var).j();
                        return;
                    }
                    return;
                }
                jlb O0 = getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    d41.C(O0.title, nf2Var).j();
                }
            }
        }
    }
}
