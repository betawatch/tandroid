// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ya7 extends y6b {
    public final /* synthetic */ za7 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya7(za7 za7Var, Context context, int i, lg0 lg0Var, rtb rtbVar) {
        super(context, i, lg0Var, rtbVar);
        this.w = za7Var;
    }

    @Override // y6b
    public final void c() {
        int i;
        int i2;
        int i3;
        bb7 bb7Var = this.w.d;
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
                f();
                String str = this.r.g + "_" + selectedDate;
                pl1 pl1Var = (pl1) bb7Var.w.i(str);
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
                bb7Var.x = n7bVar;
                bb7Var.f.getClass();
                n7bVar.a = RecyclerView.S(this);
                mg0Var.u0.d(true, false);
                i = ((e) bb7Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new ea5(this, str, n7bVar, (byte) 15), null, null, 0, bb7Var.a.stats_dc, 1, true);
                i2 = ((e) bb7Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) bb7Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // y6b
    public final void f() {
        bb7 bb7Var = this.w.d;
        n7b n7bVar = bb7Var.x;
        if (n7bVar != null) {
            n7bVar.b = true;
        }
        int childCount = bb7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bb7Var.f.getChildAt(i);
            if (childAt instanceof y6b) {
                ((y6b) childAt).b.u0.d(false, true);
            }
        }
    }
}
