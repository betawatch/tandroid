// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yj7 extends xjb {
    public final /* synthetic */ zj7 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj7(zj7 zj7Var, Context context, int i, ii0 ii0Var, z6c z6cVar) {
        super(context, i, ii0Var, z6cVar);
        this.w = zj7Var;
    }

    @Override // xjb
    public final void c() {
        int i;
        int i2;
        int i3;
        bk7 bk7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            ji0 ji0Var = this.b;
            if (ji0Var.x0.K) {
                long selectedDate = ji0Var.getSelectedDate();
                zjb zjbVar = this.r;
                if (this.s == 4) {
                    zjbVar.e = new u8b(zjbVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (zjbVar.g == null) {
                    return;
                }
                f();
                String str = this.r.g + "_" + selectedDate;
                sn1 sn1Var = (sn1) bk7Var.w.j(str);
                if (sn1Var != null) {
                    this.r.e = sn1Var;
                    g(false);
                    return;
                }
                TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = new TLMethod_stats_loadAsyncGraph();
                tLMethod_stats_loadAsyncGraph.token = this.r.g;
                if (selectedDate != 0) {
                    tLMethod_stats_loadAsyncGraph.x = selectedDate;
                    tLMethod_stats_loadAsyncGraph.flags |= 1;
                }
                lz lzVar = new lz();
                bk7Var.x = lzVar;
                bk7Var.f.getClass();
                lzVar.a = RecyclerView.U(this);
                ji0Var.x0.d(true, false);
                i = ((e) bk7Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod_stats_loadAsyncGraph, new vi5(this, str, lzVar, (byte) 15), null, null, 0, bk7Var.a.stats_dc, 1, true);
                i2 = ((e) bk7Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) bk7Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // xjb
    public final void f() {
        bk7 bk7Var = this.w.d;
        lz lzVar = bk7Var.x;
        if (lzVar != null) {
            lzVar.b = true;
        }
        int childCount = bk7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bk7Var.f.getChildAt(i);
            if (childAt instanceof xjb) {
                ((xjb) childAt).b.x0.d(false, true);
            }
        }
    }
}
