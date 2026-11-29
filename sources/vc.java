// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vc extends t99 {
    public final /* synthetic */ bd c;

    public vc(bd bdVar) {
        this.c = bdVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 0;
    }

    @Override // aa9
    public final int b() {
        return this.c.S.size();
    }

    @Override // aa9
    public final int d(int i) {
        return ((yc) this.c.S.get(i)).a;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        TL_agent.agentModel agentmodel;
        bd bdVar = this.c;
        yc ycVar = (yc) bdVar.S.get(i);
        View view = xa9Var.a;
        if (!(view instanceof ad) || (agentmodel = ycVar.b) == null) {
            if (ycVar.a == 3 && (view instanceof TextView)) {
                ((TextView) view).setText(ycVar.c);
                return;
            }
            return;
        }
        String str = bdVar.M;
        if (str == null) {
            TL_agent.settings settingsVar = bdVar.y.d;
            str = settingsVar != null ? settingsVar.model : null;
        }
        ad adVar = (ad) view;
        boolean equals = TextUtils.equals(agentmodel.id, str);
        adVar.a.setText(agentmodel.name);
        adVar.b.setText(!TextUtils.isEmpty(agentmodel.description) ? agentmodel.description : agentmodel.id);
        adVar.c.setVisibility(equals ? 0 : 4);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        int i2 = brb.E8;
        bd bdVar = this.c;
        int p1 = brb.p1(0.5f, brb.v0(i2, bdVar.d));
        int i3 = 55;
        if (i == 0) {
            view = new ad(bdVar, context);
        } else if (i == 1) {
            view = new zc(bdVar, context);
        } else {
            if (i == 3) {
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(hm.o());
                textView.setTextColor(p1);
                textView.setSingleLine();
                textView.setGravity((nd6.a0 ? 5 : 3) | 80);
                textView.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(3.0f));
                i3 = 26;
                view = textView;
            } else {
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(p1);
                textView2.setGravity((nd6.a0 ? 5 : 3) | 16);
                textView2.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
                textView2.setText(nd6.M0(2131754278, null));
                i3 = 48;
                view = textView2;
            }
        }
        view.setLayoutParams(new ja9(-1, hm.L(i3)));
        return new e99(view);
    }
}
