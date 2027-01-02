// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class yyf implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ nsf b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ rl0 d;

    public yyf(String[] strArr, nsf nsfVar, Runnable[] runnableArr, rl0 rl0Var) {
        this.a = strArr;
        this.b = nsfVar;
        this.c = runnableArr;
        this.d = rl0Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.a[0] = editable.toString();
        this.b.run();
        Runnable[] runnableArr = this.c;
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            runnable.run();
            runnableArr[0] = null;
        }
        rl0 rl0Var = this.d;
        pm.r(rl0Var);
        pm.i3(rl0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
