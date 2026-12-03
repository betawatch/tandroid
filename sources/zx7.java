// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx7 implements pic {
    public final /* synthetic */ int a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ TLRPC.InputPeer c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ long f;
    public final /* synthetic */ jx7 g;
    public final /* synthetic */ Context h;
    public final /* synthetic */ long i;
    public final /* synthetic */ rtb j;
    public final /* synthetic */ mxa k;
    public final /* synthetic */ b41 l;
    public final /* synthetic */ nxa m;
    public final /* synthetic */ oxa n;
    public final /* synthetic */ long o;

    public /* synthetic */ zx7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, jx7 jx7Var, Context context, long j2, rtb rtbVar, mxa mxaVar, b41 b41Var, nxa nxaVar, oxa oxaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = jx7Var;
        this.h = context;
        this.i = j2;
        this.j = rtbVar;
        this.k = mxaVar;
        this.l = b41Var;
        this.m = nxaVar;
        this.n = oxaVar;
        this.o = j3;
    }

    @Override // pic
    public final void a(Object obj) {
        final pic picVar = (pic) obj;
        final long j = this.f;
        final jx7 jx7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final rtb rtbVar = this.j;
        final mxa mxaVar = this.k;
        final b41 b41Var = this.l;
        final nxa nxaVar = this.m;
        final oxa oxaVar = this.n;
        final long j3 = this.o;
        fy7.r(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new iic() { // from class: cy7
            @Override // iic
            public final void a(Object obj2, Object obj3) {
                j65 j65Var = (j65) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                pic picVar2 = picVar;
                if (j65Var != null && j65Var.b == j) {
                    picVar2.a(j65Var);
                    return;
                }
                picVar2.a(null);
                jx7 jx7Var2 = jx7Var;
                Context context2 = context;
                int i2 = i;
                rtb rtbVar2 = rtbVar;
                if (j65Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    fy7.w(context2, i2, rtbVar2, jx7Var2.j(), tL_error, j3);
                    return;
                }
                jx7Var2.dismiss();
                String M0 = of6.M0(2131749379, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                fy7.v(tL_starGiftUnique2, M0);
                fy7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, rtbVar2, mxaVar, b41Var, nxaVar, oxaVar);
            }
        });
    }
}
