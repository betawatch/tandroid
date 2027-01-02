// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax7 b;

    public /* synthetic */ zw7(ax7 ax7Var, byte b) {
        this.a = b;
        this.b = ax7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ax7 ax7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = ax7Var.q1;
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                break;
            case 1:
                opa opaVar = ax7Var.m1;
                if (opaVar != null) {
                    opaVar.run();
                }
                ax7Var.dismiss();
                break;
            default:
                int i = ax7Var.a;
                String str = ax7Var.k1.slug;
                HashMap hashMap = ew7.a;
                hg7 c0 = hg7.c0(i);
                c0.a.b(new kd7(c0, str, (byte) 14));
                break;
        }
    }
}
