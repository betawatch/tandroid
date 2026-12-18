// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ye4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ xe4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ug7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ee[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ bf4 g;

    public ye4(bf4 bf4Var, xe4 xe4Var, int i, ug7 ug7Var, boolean z, ee[] eeVarArr, View view) {
        this.g = bf4Var;
        this.a = xe4Var;
        this.b = i;
        this.c = ug7Var;
        this.d = z;
        this.e = eeVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        xe4 xe4Var = this.a;
        if (xe4Var.getText().toString().length() > this.b) {
            cm.C3(xe4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {xe4Var.getText()};
        bf4 bf4Var = this.g;
        tL_textWithEntities.entities = l47.d0(bf4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        bf4Var.a(this.c, tL_textWithEntities, this.d);
        ee[] eeVarArr = this.e;
        ee eeVar = eeVarArr[0];
        if (eeVar != null) {
            eeVar.dismiss();
        }
        if (eeVarArr[0] == bf4.i) {
            bf4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
