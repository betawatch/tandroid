// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wca implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ykb b;
    public final /* synthetic */ jb1 c;

    public /* synthetic */ wca(jb1 jb1Var, ykb ykbVar, byte b) {
        this.a = b;
        this.c = jb1Var;
        this.b = ykbVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ykb ykbVar = this.b;
        jb1 jb1Var = this.c;
        switch (b) {
            case 0:
                jb1Var.y0(ykbVar.country);
                break;
            default:
                jb1Var.y0(ykbVar.country);
                break;
        }
        return true;
    }
}
