// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zc extends to9 {
    public final /* synthetic */ fd c;

    public zc(fd fdVar) {
        this.c = fdVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 0;
    }

    @Override // zo9
    public final int b() {
        return this.c.V.size();
    }

    @Override // zo9
    public final int d(int i) {
        return ((cd) this.c.V.get(i)).a;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        TL_agent.agentModel agentmodel;
        fd fdVar = this.c;
        cd cdVar = (cd) fdVar.V.get(i);
        View view = vp9Var.a;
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

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        int i2 = l8c.y8;
        fd fdVar = this.c;
        int q1 = l8c.q1(0.5f, l8c.u0(i2, fdVar.d));
        int i3 = 55;
        if (i == 0) {
            view = new ed(fdVar, context);
        } else if (i == 1) {
            view = new dd(fdVar, context);
        } else {
            if (i == 3) {
                TextView k = dg9.k(context, 1, 13.0f);
                k.setTypeface(cn.o());
                k.setTextColor(q1);
                k.setSingleLine();
                k.setGravity((xo6.a0 ? 5 : 3) | 80);
                k.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(3.0f));
                i3 = 26;
                view = k;
            } else {
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                textView.setTextColor(q1);
                textView.setGravity((xo6.a0 ? 5 : 3) | 16);
                textView.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                textView.setText(xo6.M0(2131754270, null));
                i3 = 48;
                view = textView;
            }
        }
        view.setLayoutParams(new hp9(-1, i == 0 ? -2 : cn.M(i3)));
        return new eo9(view);
    }
}
