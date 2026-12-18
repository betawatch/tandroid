// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fbc b;

    public /* synthetic */ vac(fbc fbcVar, byte b) {
        this.a = b;
        this.b = fbcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fbc fbcVar = this.b;
        switch (b) {
            case 0:
                dbc dbcVar = fbcVar.Q;
                if (dbcVar != null) {
                    long j = dbcVar.a;
                    if (j > 0) {
                        fbcVar.L = j;
                        break;
                    }
                }
                break;
            case 1:
                zac zacVar = fbcVar.a;
                if (zacVar != null) {
                    zacVar.u0();
                    break;
                }
                break;
            default:
                zac zacVar2 = fbcVar.a;
                if (zacVar2 != null) {
                    zacVar2.H();
                    break;
                }
                break;
        }
    }
}
