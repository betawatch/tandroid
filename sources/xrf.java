// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xrf extends asf {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ yrf c;

    public xrf(yrf yrfVar) {
        this.c = yrfVar;
    }

    @Override // asf, zrf
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        asf asfVar = (asf) this.c.e;
        if (asfVar != null) {
            asfVar.b();
        }
    }

    @Override // zrf
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        yrf yrfVar = this.c;
        if (i == ((ArrayList) yrfVar.c).size()) {
            asf asfVar = (asf) yrfVar.e;
            if (asfVar != null) {
                asfVar.c();
            }
            this.b = 0;
            this.a = false;
            yrfVar.b = false;
        }
    }
}
