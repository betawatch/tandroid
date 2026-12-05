// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zcc extends ke9 {
    public final /* synthetic */ byte a = 0;
    public int b;
    public final /* synthetic */ Object c;

    public zcc(zn0 zn0Var, int i) {
        this.c = zn0Var;
        this.b = i;
    }

    @Override // ke9
    public final void a(RecyclerView recyclerView, int i) {
        h1d h1dVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    break;
                }
                break;
            default:
                if (i == 1 && (h1dVar = ((pyc) ((zn0) this.c).c).o0) != null) {
                    h1dVar.a();
                    break;
                }
                break;
        }
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                cdc cdcVar = (cdc) obj;
                qdc qdcVar = cdcVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > pl.M(96.0f)) {
                    View findFocus = qdcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = qdcVar;
                    }
                    pl.v1(findFocus);
                }
                if (i2 != 0 && qdcVar.c()) {
                    cdcVar.k1 = qdcVar.getContentTopOffset();
                    cdcVar.b.invalidate();
                    break;
                }
                break;
            default:
                int i3 = this.b;
                pyc pycVar = (pyc) ((zn0) obj).c;
                if (i3 != 0) {
                    recyclerView.post(new wwc(pycVar, (byte) 9));
                    break;
                } else {
                    pycVar.I0();
                    break;
                }
        }
    }

    public zcc(cdc cdcVar) {
        this.c = cdcVar;
    }
}
