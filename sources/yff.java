// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yff extends bgf {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ zff c;

    public yff(zff zffVar) {
        this.c = zffVar;
    }

    @Override // bgf, agf
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        bgf bgfVar = (bgf) this.c.e;
        if (bgfVar != null) {
            bgfVar.b();
        }
    }

    @Override // agf
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        zff zffVar = this.c;
        if (i == ((ArrayList) zffVar.c).size()) {
            bgf bgfVar = (bgf) zffVar.e;
            if (bgfVar != null) {
                bgfVar.c();
            }
            this.b = 0;
            this.a = false;
            zffVar.b = false;
        }
    }
}
