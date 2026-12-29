// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class z3f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a4f b;
    public final /* synthetic */ String c;

    public /* synthetic */ z3f(a4f a4fVar, String str, byte b) {
        this.a = b;
        this.b = a4fVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        a4f a4fVar = this.b;
        switch (b) {
            case 0:
                a4fVar.l0(str);
                break;
            default:
                if (str.equals(a4fVar.f) && !a4fVar.isFinishing()) {
                    a4fVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
