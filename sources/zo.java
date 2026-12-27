// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ip b;

    public /* synthetic */ zo(ip ipVar, byte b) {
        this.a = b;
        this.b = ipVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ip ipVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = ipVar.f;
                if (charSequence != null) {
                    ipVar.c(charSequence, ipVar.h, true);
                    ipVar.f = null;
                    ipVar.h = false;
                    break;
                }
                break;
            default:
                ipVar.requestLayout();
                break;
        }
    }
}
