// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wq2 implements rl7, ol7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ uv7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wq2(ze zeVar, e eVar, int i, long j, boolean z) {
        this.d = zeVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // ol7
    public final void n(boolean z) {
        zm3 zm3Var = (zm3) this.d;
        tub tubVar = (tub) this.e;
        zm3Var.h4(this.a, this.b, tubVar, this.c, z);
    }

    @Override // rl7
    public final void run(long j) {
        ze zeVar = (ze) this.d;
        e eVar = (e) this.e;
        zeVar.dismiss();
        if (j == 0) {
            return;
        }
        gj7.w1(this.a).d3(-j, this.b, false, this.c, new j00((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ wq2(zm3 zm3Var, int i, tub tubVar, long j, boolean z) {
        this.d = zm3Var;
        this.a = i;
        this.e = tubVar;
        this.b = j;
        this.c = z;
    }
}
