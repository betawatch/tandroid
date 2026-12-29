// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq2 implements wm7, tm7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ax7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xq2(ze zeVar, e eVar, int i, long j, boolean z) {
        this.d = zeVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // tm7
    public final void n(boolean z) {
        an3 an3Var = (an3) this.d;
        bxb bxbVar = (bxb) this.e;
        an3Var.h4(this.a, this.b, bxbVar, this.c, z);
    }

    @Override // wm7
    public final void run(long j) {
        ze zeVar = (ze) this.d;
        e eVar = (e) this.e;
        zeVar.dismiss();
        if (j == 0) {
            return;
        }
        mk7.w1(this.a).b3(-j, this.b, false, this.c, new j00((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ xq2(an3 an3Var, int i, bxb bxbVar, long j, boolean z) {
        this.d = an3Var;
        this.a = i;
        this.e = bxbVar;
        this.b = j;
        this.c = z;
    }
}
