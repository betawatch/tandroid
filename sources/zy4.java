// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zy4 extends yy4 {
    public final /* synthetic */ az4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy4(az4 az4Var, wue wueVar) {
        super(wueVar);
        this.r = az4Var;
    }

    @Override // yy4
    public final void E() {
        az4 az4Var = this.r;
        String str = az4Var.U1;
        new j41(az4Var.c, az4Var.K0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && az4Var.R1.to_id == -1) ? rf6.M0(2131753289, null) : rf6.M0(2131753288, null)).k(true);
    }

    @Override // yy4
    public final void F(TLObject tLObject) {
        az4 az4Var = this.r;
        bqd bqdVar = az4Var.R1;
        e eVar = az4Var.q1;
        az4Var.dismiss();
        if (tLObject instanceof iqb) {
            eVar.presentFragment(wu1.ra(-((iqb) tLObject).id));
            return;
        }
        if (tLObject instanceof s8d) {
            eVar.presentFragment(wu1.ra(((s8d) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -nth.n(bqdVar.from_id));
        bundle.putInt("message_id", bqdVar.giveaway_msg_id);
        eVar.presentFragment(new wu1(bundle));
    }
}
