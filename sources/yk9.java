// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yk9 extends pia {
    public final /* synthetic */ al9 i2;
    public final /* synthetic */ gia[] j2;
    public final /* synthetic */ bl9 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk9(bl9 bl9Var, bl9 bl9Var2, Activity activity, Integer num, al9 al9Var, gia[] giaVarArr) {
        super(bl9Var2, activity, false, num, 2, null);
        this.k2 = bl9Var;
        this.i2 = al9Var;
        this.j2 = giaVarArr;
    }

    @Override // pia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            bl9 bl9Var = this.k2;
            i = ((e) bl9Var).currentAccount;
            c57.e0(i).e2("animated_" + l);
            this.i2.a(true);
            gia giaVar = this.j2[0];
            if (giaVar != null) {
                bl9Var.n = null;
                giaVar.dismiss();
            }
        }
    }

    @Override // pia
    public final void p(zha zhaVar, kl9 kl9Var) {
        int i;
        bl9 bl9Var = this.k2;
        i = ((e) bl9Var).currentAccount;
        c57.e0(i).e2(kl9Var.f);
        this.i2.a(true);
        gia giaVar = this.j2[0];
        if (giaVar != null) {
            bl9Var.n = null;
            giaVar.dismiss();
        }
    }
}
