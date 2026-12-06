// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yqc extends brc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ zqc c;

    public yqc(zqc zqcVar) {
        this.c = zqcVar;
    }

    @Override // brc, arc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        brc brcVar = (brc) this.c.e;
        if (brcVar != null) {
            brcVar.b();
        }
    }

    @Override // arc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        zqc zqcVar = this.c;
        if (i == ((ArrayList) zqcVar.c).size()) {
            brc brcVar = (brc) zqcVar.e;
            if (brcVar != null) {
                brcVar.c();
            }
            this.b = 0;
            this.a = false;
            zqcVar.b = false;
        }
    }
}
