// default package

import android.content.Context;
import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yya extends gza {
    public final int w;
    public final /* synthetic */ tza x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yya(bza bzaVar, Context context, int i, int i2, fh0 fh0Var) {
        super(context, i2, fh0Var, null);
        this.x = bzaVar.h0;
        this.w = i;
    }

    @Override // gza
    public final void b(hza hzaVar) {
        int i;
        tza tzaVar = this.x;
        i = ((e) tzaVar).classGuid;
        hzaVar.a(this.w, i, tzaVar.a.stats_dc, new jp1(tzaVar, this.r, (byte) 1));
    }

    @Override // gza
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            gh0 gh0Var = this.b;
            if (gh0Var.x0.K) {
                long selectedDate = gh0Var.getSelectedDate();
                hza hzaVar = this.r;
                if (this.s == 4) {
                    hzaVar.e = new roa(hzaVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (hzaVar.g == null) {
                    return;
                }
                tza tzaVar = this.x;
                tzaVar.i0();
                String str = this.r.g + "_" + selectedDate;
                el1 el1Var = (el1) tzaVar.Y.j(str);
                if (el1Var != null) {
                    this.r.e = el1Var;
                    g(false);
                    return;
                }
                vle vleVar = new vle();
                vleVar.token = this.r.g;
                if (selectedDate != 0) {
                    vleVar.x = selectedDate;
                    vleVar.flags |= 1;
                }
                py pyVar = new py();
                tzaVar.c0 = pyVar;
                tzaVar.W.getClass();
                pyVar.a = RecyclerView.U(this);
                gh0Var.x0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(vleVar, new k58((Object) this, (Object) str, (Object) pyVar, (byte) 25), null, null, 0, tzaVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) tzaVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // gza
    public final void f() {
        this.x.i0();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(eve.v0(null, eve.X5, false));
        }
        super.onDraw(canvas);
    }
}
