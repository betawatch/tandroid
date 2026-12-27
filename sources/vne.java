// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vne extends yne {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ wne c;

    public vne(wne wneVar) {
        this.c = wneVar;
    }

    @Override // yne, xne
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        yne yneVar = (yne) this.c.e;
        if (yneVar != null) {
            yneVar.b();
        }
    }

    @Override // xne
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        wne wneVar = this.c;
        if (i == ((ArrayList) wneVar.c).size()) {
            yne yneVar = (yne) wneVar.e;
            if (yneVar != null) {
                yneVar.c();
            }
            this.b = 0;
            this.a = false;
            wneVar.b = false;
        }
    }
}
