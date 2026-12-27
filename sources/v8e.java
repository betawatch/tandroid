// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class v8e implements zb6, yb6 {
    public final /* synthetic */ l9e a;
    public final /* synthetic */ vh7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ v8e(l9e l9eVar, vh7 vh7Var, long j, int i) {
        this.a = l9eVar;
        this.b = vh7Var;
        this.c = j;
        this.d = i;
    }

    @Override // zb6
    public final void a(String str) {
        an.h3(new r8e(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // yb6
    public final void n(Exception exc) {
        an.h3(new zk7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
