// default package

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wkb extends AsyncTask {
    public final /* synthetic */ String a;
    public final /* synthetic */ ae1 b;
    public final /* synthetic */ or3 c;
    public final /* synthetic */ mc9 d;

    public wkb(mc9 mc9Var, String str, ae1 ae1Var, or3 or3Var) {
        this.d = mc9Var;
        this.a = str;
        this.b = ae1Var;
        this.c = or3Var;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        mc9 mc9Var = this.d;
        try {
            du9 c = zkb.c(x7f.a(this.b), new re3(this.a, (byte) 3));
            Object obj = mc9Var.b;
            return new xkb(c, null);
        } catch (alb e) {
            Object obj2 = mc9Var.b;
            return new xkb(null, e);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        xkb xkbVar = (xkb) obj;
        Object obj2 = this.d.b;
        du9 du9Var = xkbVar.a;
        or3 or3Var = this.c;
        if (du9Var != null) {
            p pVar = (p) or3Var.a;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) du9Var.c, (String) du9Var.b);
            pl.e3(new s58(or3Var, (byte) 6));
            return;
        }
        alb albVar = xkbVar.b;
        if (albVar != null) {
            or3Var.V(albVar);
        } else {
            or3Var.V(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
