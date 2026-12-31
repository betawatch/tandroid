// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zrf extends csf {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ asf c;

    public zrf(asf asfVar) {
        this.c = asfVar;
    }

    @Override // csf, bsf
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        csf csfVar = (csf) this.c.e;
        if (csfVar != null) {
            csfVar.b();
        }
    }

    @Override // bsf
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        asf asfVar = this.c;
        if (i == ((ArrayList) asfVar.c).size()) {
            csf csfVar = (csf) asfVar.e;
            if (csfVar != null) {
                csfVar.c();
            }
            this.b = 0;
            this.a = false;
            asfVar.b = false;
        }
    }
}
