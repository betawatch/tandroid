// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df3 b;

    public /* synthetic */ xe3(df3 df3Var, byte b) {
        this.a = b;
        this.b = df3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        df3 df3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                df3Var.Z0(false);
                break;
            default:
                Context context2 = df3Var.getContext();
                ave aveVar = df3Var.K0;
                int i = df3Var.a;
                long j = df3Var.k2;
                ArrayList<Long> arrayList = df3Var.l2.joined_chat_ids;
                ye3 ye3Var = new ye3(df3Var, (byte) 5);
                Pattern pattern = sk.a;
                LinearLayout j2 = s98.j(context2, 1);
                bf[] bfVarArr = new bf[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context2);
                String M0 = md6.M0(2131751882, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = pm.X2(md6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", pth.r(i, j)));
                alertDialog$Builder.j(md6.M0(2131747363, null), null);
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    bf bfVar2 = bfVar;
                    long longValue = l2.longValue();
                    jlb O0 = rd7.w1(i).O0(l2);
                    nlb P0 = rd7.w1(i).P0(longValue);
                    if (O0 == null) {
                        bfVar = bfVar2;
                    } else {
                        a10 a10Var = new a10(aveVar, context2, z2);
                        int i3 = size;
                        ((TextView) a10Var.c).setText(pth.l(O0));
                        TextView textView = (TextView) a10Var.d;
                        if (P0 != null) {
                            context = context2;
                            z = false;
                            charSequence = md6.G(P0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((vf0) a10Var.b).h(O0, new md0(O0));
                        a10Var.setBackground(eve.L0(z));
                        a10Var.setOnClickListener(new yh(bfVarArr, ye3Var, longValue, (byte) 1));
                        j2.addView(a10Var, f2i.o(-1, -2));
                        bfVar = bfVar2;
                        z2 = z;
                        context2 = context;
                        size = i3;
                    }
                }
                bf bfVar3 = bfVar;
                bfVarArr[z2 ? 1 : 0] = bfVar3;
                bfVar3.show();
                break;
        }
    }
}
