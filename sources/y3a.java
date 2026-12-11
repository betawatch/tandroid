// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y3a implements TextView.OnEditorActionListener {
    public final /* synthetic */ x3a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ ce[] d;
    public final /* synthetic */ View e;

    public y3a(x3a x3aVar, int i, TLRPC.Reaction reaction, ce[] ceVarArr, View view) {
        this.a = x3aVar;
        this.b = i;
        this.c = reaction;
        this.d = ceVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        x3a x3aVar = this.a;
        String obj = x3aVar.getText().toString();
        if (obj.length() > 12) {
            am.C3(x3aVar);
            return true;
        }
        li7.s1(this.b).x4(sc9.d(this.c), obj);
        ce[] ceVarArr = this.d;
        ce ceVar = ceVarArr[0];
        if (ceVar != null) {
            ceVar.dismiss();
        }
        if (ceVarArr[0] == d4a.I) {
            d4a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
