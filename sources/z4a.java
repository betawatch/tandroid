// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class z4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ a9c c;
    public final /* synthetic */ int d;

    public /* synthetic */ z4a(u6a u6aVar, a9c a9cVar, int i, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = a9cVar;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        a9c a9cVar = this.c;
        u6a u6aVar = this.b;
        switch (b) {
            case 0:
                a9cVar.send_state = 2;
                u6aVar.getNotificationCenter().k(23, Integer.valueOf(a9cVar.id));
                u6aVar.c0(a9cVar.id);
                u6aVar.h0(a9cVar.id, i != 0);
                break;
            default:
                a9cVar.send_state = 0;
                u6aVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
