// default package

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zab extends AsyncTask {
    public final /* synthetic */ String a;
    public final /* synthetic */ vd1 b;
    public final /* synthetic */ q58 c;
    public final /* synthetic */ abb d;

    public zab(abb abbVar, String str, vd1 vd1Var, q58 q58Var) {
        this.d = abbVar;
        this.a = str;
        this.b = vd1Var;
        this.c = q58Var;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        abb abbVar = this.d;
        try {
            String str = this.a;
            qc3 qc3Var = new qc3();
            qc3Var.a = str;
            lu6 c = dbb.c(qbi.a(this.b), qc3Var);
            Object obj = abbVar.b;
            return new bbb(c, null);
        } catch (ebb e) {
            Object obj2 = abbVar.b;
            return new bbb(null, e);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        bbb bbbVar = (bbb) obj;
        Object obj2 = this.d.b;
        lu6 lu6Var = bbbVar.a;
        q58 q58Var = this.c;
        if (lu6Var != null) {
            m mVar = q58Var.a;
            if (mVar.U0) {
                return;
            }
            mVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) lu6Var.b, (String) lu6Var.c);
            pm.h3(new xp7(q58Var, (byte) 19));
            return;
        }
        ebb ebbVar = bbbVar.b;
        if (ebbVar != null) {
            q58Var.a(ebbVar);
        } else {
            q58Var.a(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
