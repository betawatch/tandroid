// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z10 extends c20 {
    public final /* synthetic */ byte E;
    public final /* synthetic */ Context F;
    public final /* synthetic */ KeyEvent.Callback G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z10(KeyEvent.Callback callback, Context context, Context context2, byte b) {
        super(context);
        this.E = b;
        this.G = callback;
        this.F = context2;
    }

    @Override // c20
    public final TextView a() {
        byte b = this.E;
        KeyEvent.Callback callback = this.G;
        Context context = this.F;
        switch (b) {
            case 0:
                mm6 mm6Var = new mm6((Activity) context);
                nrb.X(mm6Var, pqb.Fj, ((i20) callback).J0);
                mm6Var.setTextSize(1, 17.0f);
                mm6Var.setTypeface(gl.o());
                mm6Var.setEllipsize(TextUtils.TruncateAt.END);
                mm6Var.setSingleLine(true);
                return mm6Var;
            case 1:
                mm6 mm6Var2 = new mm6((Activity) context);
                i20 i20Var = (i20) callback;
                nrb.X(mm6Var2, pqb.Jj, i20Var.J0);
                mm6Var2.setTextSize(1, 13.0f);
                mm6Var2.setEllipsize(TextUtils.TruncateAt.END);
                mm6Var2.setSingleLine(true);
                mm6Var2.setPadding(gl.M(6.0f), 0, gl.M(6.0f), gl.M(1.0f));
                int i = pqb.i6;
                hf0 Y = pqb.Y(pqb.v0(i, i20Var.J0), gl.M(4.0f), gl.M(4.0f));
                jrb M = nrb.M(i);
                kqb kqbVar = i20Var.J0;
                mm6Var2.setBackground(Y);
                nrb.j(mm6Var2, Y, null, M, kqbVar);
                mm6Var2.setOnClickListener(new t(this, mm6Var2, (byte) 21));
                return mm6Var2;
            default:
                mm6 mm6Var3 = new mm6(context);
                nrb.X(mm6Var3, pqb.Jj, ((f1a) callback).O);
                mm6Var3.setTextSize(1, 12.0f);
                mm6Var3.setEllipsize(TextUtils.TruncateAt.END);
                mm6Var3.setSingleLine(true);
                mm6Var3.setPadding(gl.M(0.0f), 0, gl.M(0.0f), gl.M(0.0f));
                return mm6Var3;
        }
    }
}
