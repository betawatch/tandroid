// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class z6b extends y6b {
    public final int w;
    public final /* synthetic */ o7b x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6b(o7b o7bVar, Context context, int i, int i2, lg0 lg0Var) {
        super(context, i2, lg0Var, null);
        this.x = o7bVar;
        this.w = i;
    }

    @Override // y6b
    public final void b(a7b a7bVar) {
        int i;
        o7b o7bVar = this.x;
        i = ((e) o7bVar).classGuid;
        a7bVar.a(this.w, i, o7bVar.a.stats_dc, new wp1(o7bVar, this.r, (byte) 1));
    }

    @Override // y6b
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            mg0 mg0Var = this.b;
            if (mg0Var.u0.H) {
                long selectedDate = mg0Var.getSelectedDate();
                a7b a7bVar = this.r;
                if (this.s == 4) {
                    a7bVar.e = new zva(a7bVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (a7bVar.g == null) {
                    return;
                }
                o7b o7bVar = this.x;
                o7bVar.c0();
                String str = this.r.g + "_" + selectedDate;
                pl1 pl1Var = (pl1) o7bVar.V.i(str);
                if (pl1Var != null) {
                    this.r.e = pl1Var;
                    g(false);
                    return;
                }
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
                tL_loadAsyncGraph.token = this.r.g;
                if (selectedDate != 0) {
                    tL_loadAsyncGraph.x = selectedDate;
                    tL_loadAsyncGraph.flags |= 1;
                }
                n7b n7bVar = new n7b();
                o7bVar.Z = n7bVar;
                o7bVar.T.getClass();
                n7bVar.a = RecyclerView.S(this);
                mg0Var.u0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new ss8(this, str, n7bVar, (byte) 21), null, null, 0, o7bVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) o7bVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // y6b
    public final void f() {
        this.x.c0();
    }
}
