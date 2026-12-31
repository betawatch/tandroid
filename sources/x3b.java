// default package

import android.content.Context;
import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x3b extends f4b {
    public final int w;
    public final /* synthetic */ t4b x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3b(a4b a4bVar, Context context, int i, int i2, gh0 gh0Var) {
        super(context, i2, gh0Var, null);
        this.x = a4bVar.h0;
        this.w = i;
    }

    @Override // f4b
    public final void b(g4b g4bVar) {
        int i;
        t4b t4bVar = this.x;
        i = ((e) t4bVar).classGuid;
        g4bVar.a(this.w, i, t4bVar.a.stats_dc, new qp1(t4bVar, this.r, (byte) 1));
    }

    @Override // f4b
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            hh0 hh0Var = this.b;
            if (hh0Var.x0.K) {
                long selectedDate = hh0Var.getSelectedDate();
                g4b g4bVar = this.r;
                if (this.s == 4) {
                    g4bVar.e = new nta(g4bVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (g4bVar.g == null) {
                    return;
                }
                t4b t4bVar = this.x;
                t4bVar.j0();
                String str = this.r.g + "_" + selectedDate;
                ll1 ll1Var = (ll1) t4bVar.Y.j(str);
                if (ll1Var != null) {
                    this.r.e = ll1Var;
                    g(false);
                    return;
                }
                nle nleVar = new nle();
                nleVar.token = this.r.g;
                if (selectedDate != 0) {
                    nleVar.x = selectedDate;
                    nleVar.flags |= 1;
                }
                qy qyVar = new qy();
                t4bVar.c0 = qyVar;
                t4bVar.W.getClass();
                qyVar.a = RecyclerView.U(this);
                hh0Var.x0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(nleVar, new z78((Object) this, (Object) str, (Object) qyVar, (byte) 25), null, null, 0, t4bVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) t4bVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // f4b
    public final void f() {
        this.x.j0();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(ave.v0(null, ave.X5, false));
        }
        super.onDraw(canvas);
    }
}
