// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class x3d implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ dtc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ jl0 d;

    public x3d(String[] strArr, dtc dtcVar, Runnable[] runnableArr, jl0 jl0Var) {
        this.a = strArr;
        this.b = dtcVar;
        this.c = runnableArr;
        this.d = jl0Var;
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
        jl0 jl0Var = this.d;
        bm.r(jl0Var);
        bm.h3(jl0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
