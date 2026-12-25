// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zc extends tn9 {
    public final /* synthetic */ fd c;

    public zc(fd fdVar) {
        this.c = fdVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 0;
    }

    @Override // zn9
    public final int b() {
        return this.c.V.size();
    }

    @Override // zn9
    public final int d(int i) {
        return ((cd) this.c.V.get(i)).a;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        TL_agent.agentModel agentmodel;
        fd fdVar = this.c;
        cd cdVar = (cd) fdVar.V.get(i);
        View view = vo9Var.a;
        if (!(view instanceof ed) || (agentmodel = cdVar.b) == null) {
            if (cdVar.a == 3 && (view instanceof TextView)) {
                ((TextView) view).setText(cdVar.c);
                return;
            }
            return;
        }
        ed edVar = (ed) view;
        String str = fdVar.P;
        if (str == null) {
            TL_agent.settings settingsVar = fdVar.y.d;
            str = settingsVar != null ? settingsVar.model : null;
        }
        edVar.a(agentmodel, TextUtils.equals(agentmodel.id, str));
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        int i2 = d7c.y8;
        fd fdVar = this.c;
        int q1 = d7c.q1(0.5f, d7c.u0(i2, fdVar.d));
        int i3 = 55;
        if (i == 0) {
            view = new ed(fdVar, context);
        } else if (i == 1) {
            view = new dd(fdVar, context);
        } else {
            if (i == 3) {
                TextView k = hd9.k(context, 1, 13.0f);
                k.setTypeface(cn.o());
                k.setTextColor(q1);
                k.setSingleLine();
                k.setGravity((uo6.a0 ? 5 : 3) | 80);
                k.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(3.0f));
                i3 = 26;
                view = k;
            } else {
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                textView.setTextColor(q1);
                textView.setGravity((uo6.a0 ? 5 : 3) | 16);
                textView.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                textView.setText(uo6.M0(2131754270, null));
                i3 = 48;
                view = textView;
            }
        }
        view.setLayoutParams(new ho9(-1, i == 0 ? -2 : cn.M(i3)));
        return new en9(view);
    }
}
