// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vf4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ uf4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ vh7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ df[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ yf4 g;

    public vf4(yf4 yf4Var, uf4 uf4Var, int i, vh7 vh7Var, boolean z, df[] dfVarArr, View view) {
        this.g = yf4Var;
        this.a = uf4Var;
        this.b = i;
        this.c = vh7Var;
        this.d = z;
        this.e = dfVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        uf4 uf4Var = this.a;
        if (uf4Var.getText().toString().length() > this.b) {
            an.E3(uf4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {uf4Var.getText()};
        yf4 yf4Var = this.g;
        tL_textWithEntities.entities = q57.e0(yf4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        yf4Var.a(this.c, tL_textWithEntities, this.d);
        df[] dfVarArr = this.e;
        df dfVar = dfVarArr[0];
        if (dfVar != null) {
            dfVar.dismiss();
        }
        if (dfVarArr[0] == yf4.i) {
            yf4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
