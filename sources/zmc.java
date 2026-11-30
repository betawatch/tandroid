// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zmc extends cnc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ anc c;

    public zmc(anc ancVar) {
        this.c = ancVar;
    }

    @Override // cnc, bnc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        cnc cncVar = (cnc) this.c.e;
        if (cncVar != null) {
            cncVar.b();
        }
    }

    @Override // bnc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        anc ancVar = this.c;
        if (i == ((ArrayList) ancVar.c).size()) {
            cnc cncVar = (cnc) ancVar.e;
            if (cncVar != null) {
                cncVar.c();
            }
            this.b = 0;
            this.a = false;
            ancVar.b = false;
        }
    }
}
