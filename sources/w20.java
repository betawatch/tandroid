// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w20 extends z20 {
    public final /* synthetic */ byte E;
    public final /* synthetic */ Context F;
    public final /* synthetic */ KeyEvent.Callback G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w20(KeyEvent.Callback callback, Context context, Context context2, byte b) {
        super(context);
        this.E = b;
        this.G = callback;
        this.F = context2;
    }

    @Override // z20
    public final TextView a() {
        byte b = this.E;
        KeyEvent.Callback callback = this.G;
        Context context = this.F;
        switch (b) {
            case 0:
                fp6 fp6Var = new fp6((Activity) context);
                uub.X(fp6Var, wtb.Fj, ((f30) callback).H0);
                fp6Var.setTextSize(1, 17.0f);
                fp6Var.setTypeface(ol.o());
                fp6Var.setEllipsize(TextUtils.TruncateAt.END);
                fp6Var.setSingleLine(true);
                return fp6Var;
            case 1:
                fp6 fp6Var2 = new fp6((Activity) context);
                f30 f30Var = (f30) callback;
                uub.X(fp6Var2, wtb.Jj, f30Var.H0);
                fp6Var2.setTextSize(1, 13.0f);
                fp6Var2.setEllipsize(TextUtils.TruncateAt.END);
                fp6Var2.setSingleLine(true);
                fp6Var2.setPadding(ol.M(6.0f), 0, ol.M(6.0f), ol.M(1.0f));
                int i = wtb.i6;
                eg0 Y = wtb.Y(wtb.v0(i, f30Var.H0), ol.M(4.0f), ol.M(4.0f));
                qub M = uub.M(i);
                rtb rtbVar = f30Var.H0;
                fp6Var2.setBackground(Y);
                uub.j(fp6Var2, Y, null, M, rtbVar);
                fp6Var2.setOnClickListener(new t(this, fp6Var2, (byte) 21));
                return fp6Var2;
            default:
                fp6 fp6Var3 = new fp6(context);
                uub.X(fp6Var3, wtb.Jj, ((e4a) callback).O);
                fp6Var3.setTextSize(1, 12.0f);
                fp6Var3.setEllipsize(TextUtils.TruncateAt.END);
                fp6Var3.setSingleLine(true);
                fp6Var3.setPadding(ol.M(0.0f), 0, ol.M(0.0f), ol.M(0.0f));
                return fp6Var3;
        }
    }
}
