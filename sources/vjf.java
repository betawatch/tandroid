// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vjf extends yjf {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ wjf c;

    public vjf(wjf wjfVar) {
        this.c = wjfVar;
    }

    @Override // yjf, xjf
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        yjf yjfVar = (yjf) this.c.e;
        if (yjfVar != null) {
            yjfVar.b();
        }
    }

    @Override // xjf
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        wjf wjfVar = this.c;
        if (i == ((ArrayList) wjfVar.c).size()) {
            yjf yjfVar = (yjf) wjfVar.e;
            if (yjfVar != null) {
                yjfVar.c();
            }
            this.b = 0;
            this.a = false;
            wjfVar.b = false;
        }
    }
}
