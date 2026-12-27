// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yee implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ffe b;

    public /* synthetic */ yee(ffe ffeVar, byte b) {
        this.a = b;
        this.b = ffeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ffe ffeVar = this.b;
        switch (b) {
            case 0:
                ffeVar.S1.O(true);
                break;
            default:
                ffeVar.S1.O(false);
                break;
        }
    }
}
