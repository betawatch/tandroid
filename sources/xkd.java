// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xkd implements ye0 {
    public final /* synthetic */ t65 a;

    public xkd(t65 t65Var) {
        this.a = t65Var;
    }

    @Override // ye0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        yj9 yj9Var = this.a.y;
        yj9Var.sendMessage(yj9Var.obtainMessage(1, valueOf));
    }
}
