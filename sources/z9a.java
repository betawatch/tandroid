// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class z9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ caa b;

    public /* synthetic */ z9a(caa caaVar, byte b) {
        this.a = b;
        this.b = caaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        caa caaVar = this.b;
        switch (b) {
            case 0:
                caaVar.o = false;
                caaVar.l = false;
                break;
            case 1:
                caaVar.o = false;
                break;
            case 2:
                caaVar.k();
                break;
            case 3:
                caaVar.g(false);
                break;
            default:
                if (!caaVar.o) {
                    caaVar.o = true;
                    ArrayList arrayList = new ArrayList(caaVar.j);
                    sr7 a0 = sr7.a0(caaVar.a);
                    a0.a.b(new es9(caaVar, a0, arrayList, (byte) 14));
                    break;
                }
                break;
        }
    }
}
