// default package

import android.text.Editable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv3 implements qic {
    public final /* synthetic */ aw3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ vv3(aw3 aw3Var, int i, int i2) {
        this.a = aw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // qic
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        aw3 aw3Var = this.a;
        Editable text = aw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        aw3Var.setSelection(i, charSequence.length() + i);
    }
}
