// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w79 implements TextView.OnEditorActionListener {
    public final /* synthetic */ s52 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ c89 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ ov0 e;
    public final /* synthetic */ mkc f;
    public final /* synthetic */ wd[] g;
    public final /* synthetic */ View h;

    public w79(s52 s52Var, int i, c89 c89Var, TextView textView, ov0 ov0Var, mkc mkcVar, wd[] wdVarArr, View view) {
        this.a = s52Var;
        this.b = i;
        this.c = c89Var;
        this.d = textView;
        this.e = ov0Var;
        this.f = mkcVar;
        this.g = wdVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        s52 s52Var = this.a;
        String obj = s52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            ul.B3(s52Var);
            return true;
        }
        d89 f = d89.f(this.b);
        c89 c89Var = this.c;
        int i2 = c89Var == null ? -1 : c89Var.a;
        c89 d = f.d(obj);
        if (d != null && d.a != i2) {
            ul.B3(s52Var);
            this.d.setText(fg6.M0(2131752636, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        wd[] wdVarArr = this.g;
        wd wdVar = wdVarArr[0];
        if (wdVar != null) {
            wdVar.dismiss();
        }
        if (wdVarArr[0] == z79.f) {
            z79.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
