// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vo7 extends y91 {
    public final /* synthetic */ wp7 e;

    public vo7(wp7 wp7Var) {
        this.e = wp7Var;
    }

    @Override // y91
    public final boolean b(Object obj) {
        return true;
    }

    @Override // y91
    public final void e(int i, Object obj, xfe xfeVar) {
        this.e.getMessagesStorage().a.b(new ro7(i, (e) xfeVar, (byte) 1));
    }

    @Override // y91
    public final void f(int i, Object obj, long j, x91 x91Var) {
        e4d e4dVar = new e4d();
        e4dVar.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(e4dVar, new so7(x91Var, (byte) 1));
    }

    @Override // y91
    public final void g(int i, Object obj, Object obj2) {
        ms7.b0(i).a.b(new e53(i, obj2, (byte) 27));
    }

    @Override // y91
    public final void h(int i, long j) {
        this.e.d4.edit().putLong("effects_last_" + i, j).apply();
    }
}
