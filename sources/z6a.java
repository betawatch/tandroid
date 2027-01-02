// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z6a extends z79 {
    public final /* synthetic */ byte c;
    public int d;
    public final Object e;
    public final List f;
    public Object h;
    public final /* synthetic */ Object n;

    public z6a(e4f e4fVar) {
        this.c = (byte) 1;
        this.n = e4fVar;
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        byte b = this.c;
        return true;
    }

    @Override // d89
    public final int b() {
        switch (this.c) {
            case 0:
                return this.f.size();
            default:
                return ((ArrayList) this.e).size();
        }
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        List list = this.f;
        switch (b) {
            case 0:
                ylc ylcVar = (ylc) obj;
                b7a b7aVar = (b7a) z89Var.a;
                luc lucVar = (luc) list.get(i);
                ylc ylcVar2 = lucVar.peer;
                long j = ylcVar2.channel_id;
                long j2 = j != 0 ? -j : 0L;
                if (j2 == 0) {
                    long j3 = ylcVar2.user_id;
                    if (j3 != 0) {
                        j2 = j3;
                    }
                }
                rd7 rd7Var = (rd7) this.h;
                if (j2 >= 0) {
                    w8d b2 = rd7Var.b2(Long.valueOf(j2));
                    if (b2 != null) {
                        b7aVar.b.setText(hif.r(b2));
                        b7aVar.c.setText(md6.M0(2131742695, null));
                        b7aVar.a.setAvatar(b2);
                    }
                    dka dkaVar = b7aVar.a;
                    if (ylcVar == null ? i != 0 : ylcVar.user_id != ylcVar2.user_id) {
                        r2 = false;
                    }
                    dkaVar.a(r2, false);
                    break;
                } else {
                    jlb O0 = rd7Var.O0(Long.valueOf(-j2));
                    if (O0 != null) {
                        if (lucVar.premium_required) {
                            StringBuilder sb = new StringBuilder();
                            String str = O0.title;
                            TextView textView = b7aVar.b;
                            sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.d - pm.M(100.0f), TextUtils.TruncateAt.END));
                            sb.append(" d");
                            SpannableString spannableString = new SpannableString(sb.toString());
                            jm2 jm2Var = new jm2(R.drawable.msg_mini_premiumlock, 0);
                            jm2Var.n = 1;
                            jm2Var.c(pm.M(14.0f));
                            jm2Var.a(eve.w6);
                            spannableString.setSpan(jm2Var, spannableString.length() - 1, spannableString.length(), 33);
                            textView.setEllipsize(null);
                            textView.setText(spannableString);
                        } else {
                            b7aVar.b.setEllipsize(TextUtils.TruncateAt.END);
                            b7aVar.b.setText(O0.title);
                        }
                        b7aVar.c.setText(md6.G(O0.participants_count, (!lc2.T(O0) || O0.megagroup) ? "Members" : "Subscribers", new Object[0]));
                        b7aVar.a.setAvatar(O0);
                    }
                    dka dkaVar2 = b7aVar.a;
                    if (ylcVar == null ? i != 0 : ylcVar.channel_id != ylcVar2.channel_id) {
                        r2 = false;
                    }
                    dkaVar2.a(r2, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) this.e;
                jlb jlbVar = (jlb) arrayList.get(i);
                String str2 = (String) ((ArrayList) list).get(i);
                xe5 xe5Var = (xe5) z89Var.a;
                xe5Var.e(jlbVar, jlbVar.title, str2, i != arrayList.size() - 1);
                xe5Var.c(((e4f) obj).x.contains(Long.valueOf(jlbVar.id)), false);
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                return new k79(new b7a(viewGroup.getContext(), (ave) this.e));
            default:
                return new k79(new xe5(viewGroup.getContext(), 1, 0, false));
        }
    }

    public z6a(ave aveVar, List list, rd7 rd7Var, int i, ylc ylcVar) {
        this.c = (byte) 0;
        this.e = aveVar;
        this.f = list;
        this.h = rd7Var;
        this.d = i;
        this.n = ylcVar;
    }
}
