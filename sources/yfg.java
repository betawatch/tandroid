// default package

import android.content.Context;
import android.os.Bundle;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yfg extends peg implements g35, h35 {
    public static final jt5 l = dgg.a;
    public final Context c;
    public final v99 d;
    public final jt5 e;
    public final Set f;
    public final ee4 i;
    public sia j;
    public mfg k;

    public yfg(Context context, v99 v99Var, ee4 ee4Var) {
        super((byte) 1);
        this.c = context;
        this.d = v99Var;
        this.i = ee4Var;
        this.f = (Set) ee4Var.b;
        this.e = l;
    }

    @Override // peg
    public final void U(sgg sggVar) {
        this.d.post(new qt4((Object) this, (Object) sggVar, false, (byte) 16));
    }

    @Override // g35
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override // h35
    public final void onConnectionFailed(ks2 ks2Var) {
        this.k.b(ks2Var);
    }

    @Override // g35
    public final void onConnectionSuspended(int i) {
        mfg mfgVar = this.k;
        kfg kfgVar = (kfg) mfgVar.f.s.get(mfgVar.b);
        if (kfgVar != null) {
            if (kfgVar.k) {
                kfgVar.k(new ks2(17, null, null));
            } else {
                kfgVar.onConnectionSuspended(i);
            }
        }
    }
}
