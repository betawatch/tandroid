// default package

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vlb extends AsyncTask {
    public final /* synthetic */ String a;
    public final /* synthetic */ je1 b;
    public final /* synthetic */ w64 c;
    public final /* synthetic */ uj9 d;

    public vlb(uj9 uj9Var, String str, je1 je1Var, w64 w64Var) {
        this.d = uj9Var;
        this.a = str;
        this.b = je1Var;
        this.c = w64Var;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        uj9 uj9Var = this.d;
        try {
            op9 c = ylb.c(o8f.a(this.b), new uj9(this.a, (byte) 0));
            Object obj = uj9Var.b;
            return new wlb(c, null);
        } catch (zlb e) {
            Object obj2 = uj9Var.b;
            return new wlb(null, e);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        wlb wlbVar = (wlb) obj;
        Object obj2 = this.d.b;
        op9 op9Var = wlbVar.a;
        w64 w64Var = this.c;
        if (op9Var != null) {
            p pVar = (p) w64Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) op9Var.c, (String) op9Var.b);
            am.f3(new w48(w64Var, (byte) 9));
            return;
        }
        zlb zlbVar = wlbVar.b;
        if (zlbVar != null) {
            w64Var.T(zlbVar);
        } else {
            w64Var.T(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
