// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class va4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ ua4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ pa7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ de[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ ya4 g;

    public va4(ya4 ya4Var, ua4 ua4Var, int i, pa7 pa7Var, boolean z, de[] deVarArr, View view) {
        this.g = ya4Var;
        this.a = ua4Var;
        this.b = i;
        this.c = pa7Var;
        this.d = z;
        this.e = deVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        ua4 ua4Var = this.a;
        if (ua4Var.getText().toString().length() > this.b) {
            bm.C3(ua4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ua4Var.getText()};
        ya4 ya4Var = this.g;
        tL_textWithEntities.entities = dy6.d0(ya4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        ya4Var.a(this.c, tL_textWithEntities, this.d);
        de[] deVarArr = this.e;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == ya4.i) {
            ya4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
