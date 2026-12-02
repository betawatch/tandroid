// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class w15 implements eoc {
    public int a;
    public final /* synthetic */ g24 b;
    public final /* synthetic */ e25 c;

    public w15(e25 e25Var, g24 g24Var) {
        this.c = e25Var;
        this.b = g24Var;
        this.a = g24Var.getScrollX();
    }

    @Override // eoc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // eoc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // eoc
    public final void a(int i) {
    }
}
