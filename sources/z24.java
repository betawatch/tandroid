// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z24 extends i5h {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // i5h
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((c34) obj).m3 = false;
                break;
            case 1:
                ((y08) obj).m2();
                break;
            case 2:
                ((fh9) obj).w = false;
                break;
            default:
                ((pja) obj).B1 = false;
                break;
        }
    }

    @Override // i5h
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((c34) obj).m3 = true;
                break;
            case 3:
                ((pja) obj).B1 = true;
                break;
        }
    }
}
