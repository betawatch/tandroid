// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w9e extends fp9 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public final /* synthetic */ Object c;

    public w9e(wp0 wp0Var, int i) {
        this.c = wp0Var;
        this.b = i;
    }

    @Override // fp9
    public final void a(RecyclerView recyclerView, int i) {
        k0f k0fVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    break;
                }
                break;
            default:
                if (i == 1 && (k0fVar = ((pxe) ((wp0) this.c).c).r0) != null) {
                    k0fVar.a();
                    break;
                }
                break;
        }
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                z9e z9eVar = (z9e) obj;
                nae naeVar = z9eVar.m1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > an.M(96.0f)) {
                    View findFocus = naeVar.findFocus();
                    if (findFocus == null) {
                        findFocus = naeVar;
                    }
                    an.x1(findFocus);
                }
                if (i2 != 0 && naeVar.c()) {
                    z9eVar.n1 = naeVar.getContentTopOffset();
                    z9eVar.b.invalidate();
                    break;
                }
                break;
            default:
                int i3 = this.b;
                pxe pxeVar = (pxe) ((wp0) obj).c;
                if (i3 != 0) {
                    recyclerView.post(new xve(pxeVar, (byte) 9));
                    break;
                } else {
                    pxeVar.S0();
                    break;
                }
        }
    }

    public w9e(z9e z9eVar) {
        this.c = z9eVar;
    }
}
