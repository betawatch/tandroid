// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class zva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ zva(Context context, ny0[] ny0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = ny0VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ny0 ny0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        ny0[] ny0VarArr = this.b;
        switch (b) {
            case 0:
                dpa dpaVar = new dpa(context);
                if (!pm.S1() && !pm.w1(ny0VarArr[0].i1) && (ny0Var = ny0VarArr[0]) != null && (eVar = ny0Var.i1) != null) {
                    dpaVar.U(eVar);
                }
                dpaVar.show();
                break;
            case 1:
                ny0VarArr[0].dismiss();
                i4h.u(context, md6.M0(2131751958, null));
                break;
            case 2:
                ny0VarArr[0].dismiss();
                i4h.w(context, md6.M0(2131751953, null), false);
                break;
            default:
                ny0VarArr[0].dismiss();
                i4h.u(context, md6.M0(2131751950, null));
                break;
        }
    }

    public /* synthetic */ zva(ny0[] ny0VarArr, Context context, byte b) {
        this.a = b;
        this.b = ny0VarArr;
        this.c = context;
    }
}
