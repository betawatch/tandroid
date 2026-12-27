// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zsd implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jud b;

    public /* synthetic */ zsd(jud judVar, byte b) {
        this.a = b;
        this.b = judVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        jud judVar = this.b;
        switch (b) {
            case 0:
                judVar.s1 = ((Float) obj).floatValue();
                judVar.C0.invalidate();
                judVar.f1();
                break;
            case 1:
                judVar.a2 = (opc) obj;
                judVar.Z1 = true;
                judVar.u1(true);
                judVar.Y1 = false;
                break;
            default:
                judVar.g1((uj1) obj);
                break;
        }
    }
}
