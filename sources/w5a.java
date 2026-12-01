// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class w5a extends u7b {
    public final /* synthetic */ z4a H3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5a(z4a z4aVar, Context context, int i, atb atbVar) {
        super(i, atbVar, context);
        this.H3 = z4aVar;
    }

    @Override // u7b
    public final boolean H1() {
        return mb6.e(16388) || this.H3.G.a0 == 4;
    }

    @Override // u7b
    public final void N1(int i) {
        super.N1(i);
        this.H3.d(false);
    }
}
