// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xr0 extends on9 {
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    public final void E(dv6 dv6Var) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        for (int i = 0; i < dv6Var.m(); i++) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) dv6Var.n(i);
            for (int i2 = 0; i2 < botInfo.commands.size(); i2++) {
                TLRPC.BotCommand botCommand = botInfo.commands.get(i2);
                if (botCommand != null && botCommand.command != null) {
                    arrayList.add("/" + botCommand.command);
                    arrayList2.add(botCommand.description);
                    arrayList3.add(Boolean.valueOf(botCommand.ephemeral));
                }
            }
        }
        f();
    }

    @Override // un9
    public final int b() {
        return this.c.size();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        wr0 wr0Var = (wr0) qo9Var.a;
        String str = (String) this.c.get(i);
        if (((Boolean) this.e.get(i)).booleanValue()) {
            gr2 gr2Var = new gr2(R.drawable.mini_ephemeral_hidden_14, 0);
            gr2Var.a(fqd.u6);
            gr2Var.n = 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.append((CharSequence) " *");
            spannableStringBuilder.setSpan(gr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            wr0Var.a.setText(spannableStringBuilder);
        } else {
            wr0Var.a.setText(str);
        }
        wr0Var.b.setText((CharSequence) this.d.get(i));
        wr0Var.c = str;
    }
}
