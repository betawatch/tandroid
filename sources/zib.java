// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class zib extends yib {
    public final int w;
    public final /* synthetic */ njb x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zib(njb njbVar, Context context, int i, int i2, hh0 hh0Var) {
        super(context, i2, hh0Var, null);
        this.x = njbVar;
        this.w = i;
    }

    @Override // yib
    public final void b(ajb ajbVar) {
        int i;
        njb njbVar = this.x;
        i = ((e) njbVar).classGuid;
        ajbVar.a(this.w, i, njbVar.a.stats_dc, new ar1(njbVar, this.r, (byte) 1));
    }

    @Override // yib
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            ih0 ih0Var = this.b;
            if (ih0Var.x0.K) {
                long selectedDate = ih0Var.getSelectedDate();
                ajb ajbVar = this.r;
                if (this.s == 4) {
                    ajbVar.e = new w7b(ajbVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (ajbVar.g == null) {
                    return;
                }
                njb njbVar = this.x;
                njbVar.j0();
                String str = this.r.g + "_" + selectedDate;
                wm1 wm1Var = (wm1) njbVar.Y.j(str);
                if (wm1Var != null) {
                    this.r.e = wm1Var;
                    g(false);
                    return;
                }
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
                tL_loadAsyncGraph.token = this.r.g;
                if (selectedDate != 0) {
                    tL_loadAsyncGraph.x = selectedDate;
                    tL_loadAsyncGraph.flags |= 1;
                }
                ly lyVar = new ly();
                njbVar.c0 = lyVar;
                njbVar.W.getClass();
                lyVar.a = RecyclerView.U(this);
                ih0Var.x0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new nh8((Object) this, (Object) str, (Object) lyVar, (byte) 26), null, null, 0, njbVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) njbVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // yib
    public final void f() {
        this.x.j0();
    }
}
