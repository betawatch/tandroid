// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class w8b extends v8b {
    public final int w;
    public final /* synthetic */ l9b x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8b(l9b l9bVar, Context context, int i, int i2, rg0 rg0Var) {
        super(context, i2, rg0Var, null);
        this.x = l9bVar;
        this.w = i;
    }

    @Override // v8b
    public final void b(x8b x8bVar) {
        int i;
        l9b l9bVar = this.x;
        i = ((e) l9bVar).classGuid;
        x8bVar.a(this.w, i, l9bVar.a.stats_dc, new dq1(l9bVar, this.r, (byte) 1));
    }

    @Override // v8b
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            sg0 sg0Var = this.b;
            if (sg0Var.u0.H) {
                long selectedDate = sg0Var.getSelectedDate();
                x8b x8bVar = this.r;
                if (this.s == 4) {
                    x8bVar.e = new wxa(x8bVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (x8bVar.g == null) {
                    return;
                }
                l9b l9bVar = this.x;
                l9bVar.c0();
                String str = this.r.g + "_" + selectedDate;
                vl1 vl1Var = (vl1) l9bVar.V.i(str);
                if (vl1Var != null) {
                    this.r.e = vl1Var;
                    g(false);
                    return;
                }
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
                tL_loadAsyncGraph.token = this.r.g;
                if (selectedDate != 0) {
                    tL_loadAsyncGraph.x = selectedDate;
                    tL_loadAsyncGraph.flags |= 1;
                }
                k9b k9bVar = new k9b();
                l9bVar.Z = k9bVar;
                l9bVar.T.getClass();
                k9bVar.a = RecyclerView.S(this);
                sg0Var.u0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new ju8(this, str, k9bVar, (byte) 22), null, null, 0, l9bVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) l9bVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // v8b
    public final void f() {
        this.x.c0();
    }
}
