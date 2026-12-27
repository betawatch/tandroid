// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jba b;

    public /* synthetic */ yo1(jba jbaVar, byte b) {
        this.a = b;
        this.b = jbaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jba jbaVar = this.b;
        switch (b) {
            case 0:
                if (!jbaVar.Q) {
                    jbaVar.Q = true;
                    jbaVar.a(new yo1(jbaVar, (byte) 2), false);
                    jbaVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                jbaVar.dismiss();
                break;
            case 2:
                jbaVar.getClass();
                an.h3(new yo1(jbaVar, (byte) 4));
                break;
            case 3:
                an.h3(new yo1(jbaVar, (byte) 5));
                break;
            case 4:
                jbaVar.c();
                break;
            default:
                jbaVar.b();
                break;
        }
    }
}
