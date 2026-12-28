// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yt0 implements uv7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ uv7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ut0 d;

    public yt0(long j, uv7[] uv7VarArr, int i, ut0 ut0Var) {
        this.a = j;
        this.b = uv7VarArr;
        this.c = i;
        this.d = ut0Var;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xo6 xo6Var;
        int i3 = yv7.y0;
        if (i != i3 || (xo6Var = (xo6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (xo6Var.d(j)) {
            j2d j2dVar = (j2d) xo6Var.f(j);
            uv7[] uv7VarArr = this.b;
            if (uv7VarArr[0] != null) {
                yv7.f(this.c).n(uv7VarArr[0], i3);
                uv7VarArr[0] = null;
            }
            if (!(j2dVar instanceof k2d)) {
                j2dVar = null;
            }
            this.d.a(j2dVar);
        }
    }
}
