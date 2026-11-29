// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z20 extends c30 {
    public final /* synthetic */ byte E;
    public final /* synthetic */ Context F;
    public final /* synthetic */ KeyEvent.Callback G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z20(KeyEvent.Callback callback, Context context, Context context2, byte b) {
        super(context);
        this.E = b;
        this.G = callback;
        this.F = context2;
    }

    @Override // c30
    public final TextView a() {
        byte b = this.E;
        KeyEvent.Callback callback = this.G;
        Context context = this.F;
        switch (b) {
            case 0:
                gn6 gn6Var = new gn6((Activity) context);
                asb.X(gn6Var, brb.Fj, ((i30) callback).J0);
                gn6Var.setTextSize(1, 17.0f);
                gn6Var.setTypeface(hm.o());
                gn6Var.setEllipsize(TextUtils.TruncateAt.END);
                gn6Var.setSingleLine(true);
                return gn6Var;
            case 1:
                gn6 gn6Var2 = new gn6((Activity) context);
                i30 i30Var = (i30) callback;
                asb.X(gn6Var2, brb.Jj, i30Var.J0);
                gn6Var2.setTextSize(1, 13.0f);
                gn6Var2.setEllipsize(TextUtils.TruncateAt.END);
                gn6Var2.setSingleLine(true);
                gn6Var2.setPadding(hm.L(6.0f), 0, hm.L(6.0f), hm.L(1.0f));
                int i = brb.i6;
                hg0 Y = brb.Y(brb.v0(i, i30Var.J0), hm.L(4.0f), hm.L(4.0f));
                wrb M = asb.M(i);
                wqb wqbVar = i30Var.J0;
                gn6Var2.setBackground(Y);
                asb.j(gn6Var2, Y, null, M, wqbVar);
                gn6Var2.setOnClickListener(new t(this, gn6Var2, (byte) 21));
                return gn6Var2;
            default:
                gn6 gn6Var3 = new gn6(context);
                asb.X(gn6Var3, brb.Jj, ((n1a) callback).O);
                gn6Var3.setTextSize(1, 12.0f);
                gn6Var3.setEllipsize(TextUtils.TruncateAt.END);
                gn6Var3.setSingleLine(true);
                gn6Var3.setPadding(hm.L(0.0f), 0, hm.L(0.0f), hm.L(0.0f));
                return gn6Var3;
        }
    }
}
