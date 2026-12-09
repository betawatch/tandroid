// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xy1 implements cv3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ iua c;

    public xy1(float f, iua iuaVar) {
        this.b = f;
        this.c = iuaVar;
    }

    @Override // cv3
    public final void a(fya fyaVar, float f, float f2) {
        if (this.a || f < this.b) {
            return;
        }
        this.a = true;
        try {
            this.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
