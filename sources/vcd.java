// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vcd implements ey3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ add b;

    public /* synthetic */ vcd(add addVar, byte b) {
        this.a = b;
        this.b = addVar;
    }

    @Override // ey3
    public final void a(j7b j7bVar, float f, float f2) {
        byte b = this.a;
        add addVar = this.b;
        switch (b) {
            case 0:
                addVar.c.setScaleX(f);
                addVar.c.setScaleY(f);
                break;
            default:
                addVar.T = f2;
                break;
        }
    }
}
