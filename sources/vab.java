// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vab implements s31 {
    public final int[] a = new int[2];
    public final /* synthetic */ az0 b;
    public final /* synthetic */ pcb c;

    public vab(pcb pcbVar, az0 az0Var) {
        this.c = pcbVar;
        this.b = az0Var;
    }

    @Override // s31
    public final boolean a() {
        return true;
    }

    @Override // s31
    public final boolean d() {
        return true;
    }

    @Override // s31
    public final int e(int i) {
        az0 az0Var = this.b;
        int[] iArr = this.a;
        az0Var.getLocationInWindow(iArr);
        int height = (az0Var.getHeight() + iArr[1]) - az0Var.getPaddingBottom();
        abb abbVar = this.c.S1;
        abbVar.getLocationInWindow(iArr);
        return cm.M(4.0f) + (height - ((int) (abbVar.b() + iArr[1])));
    }

    @Override // s31
    public final boolean f(int i) {
        return false;
    }

    @Override // s31
    public final int h(int i) {
        return 0;
    }

    @Override // s31
    public final void b(float f) {
    }

    @Override // s31
    public final void c(w41 w41Var) {
    }

    @Override // s31
    public final void g(w41 w41Var) {
    }
}
