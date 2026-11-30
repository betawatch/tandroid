// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class w84 implements TextView.OnEditorActionListener {
    public final /* synthetic */ v84 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ y57 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ hd[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ z84 g;

    public w84(z84 z84Var, v84 v84Var, int i, y57 y57Var, boolean z, hd[] hdVarArr, View view) {
        this.g = z84Var;
        this.a = v84Var;
        this.b = i;
        this.c = y57Var;
        this.d = z;
        this.e = hdVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        v84 v84Var = this.a;
        if (v84Var.getText().toString().length() > this.b) {
            gl.A3(v84Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {v84Var.getText()};
        z84 z84Var = this.g;
        tL_textWithEntities.entities = ot6.d0(z84Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        z84Var.a(this.c, tL_textWithEntities, this.d);
        hd[] hdVarArr = this.e;
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            hdVar.dismiss();
        }
        if (hdVarArr[0] == z84.i) {
            z84.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
