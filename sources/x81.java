// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x81 implements lgc, mgc, qu7 {
    public final /* synthetic */ k91 a;

    public /* synthetic */ x81(k91 k91Var) {
        this.a = k91Var;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        return this.a.onInsetsInternal(view, a7dVar);
    }

    @Override // mgc
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = accVar.H;
        if (obj instanceof h91) {
            this.a.Z(((h91) obj).c, (g91) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((acc) obj, (View) obj2);
    }
}
