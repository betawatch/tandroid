// default package

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wx2 implements o79 {
    public final /* synthetic */ ave a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ zx2 c;

    public wx2(zx2 zx2Var, ave aveVar, Context context) {
        this.c = zx2Var;
        this.a = aveVar;
        this.b = context;
    }

    @Override // o79
    public final void f(int i, View view) {
        ujd ujdVar;
        zx2 zx2Var = this.c;
        fr4 fr4Var = zx2Var.b2;
        HashMap hashMap = zx2Var.d2;
        if (i == 0 || (ujdVar = (ujd) zx2Var.X1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(ujdVar.iso2)) {
            fr4Var.c((we5) hashMap.remove(ujdVar.iso2));
        } else {
            int size = hashMap.size();
            int i2 = zx2Var.g2;
            if (size >= i2) {
                b50.w(md6.a0(null, null, 2131746643, Integer.valueOf(i2)), new d41(zx2Var.h2, this.a), R.raw.info, 36);
                return;
            }
            we5 we5Var = new we5(this.b, ujdVar);
            we5Var.setOnClickListener(new tx2(zx2Var, (byte) 4));
            fr4Var.a(we5Var);
            hashMap.put(ujdVar.iso2, we5Var);
            z = true;
        }
        if (view instanceof g2a) {
            ((g2a) view).c(z, true);
        }
        zx2Var.X1.O(true);
        zx2Var.Y1.c(hashMap.size(), true);
    }
}
