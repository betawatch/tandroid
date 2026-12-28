// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class x95 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w7f b;

    public /* synthetic */ x95(w7f w7fVar, byte b) {
        this.a = b;
        this.b = w7fVar;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        w7f w7fVar = this.b;
        switch (b) {
            case 0:
                w7fVar.a((oa5) obj, (String) obj2);
                break;
            default:
                w7fVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
