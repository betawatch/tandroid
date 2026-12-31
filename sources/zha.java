// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zha extends qb9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ bia h;

    public zha(bia biaVar, Context context) {
        this.h = biaVar;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return rc9Var.f != 1;
    }

    public final fyb E(int i) {
        int i2 = i - 1;
        if (this.d) {
            i2 = i - 2;
        }
        ArrayList arrayList = this.f;
        if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return (fyb) this.f.get(i2);
    }

    @Override // vb9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // vb9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        long j;
        if (rc9Var.f == 0) {
            kia kiaVar = (kia) rc9Var.a;
            if (i == 1 && this.d) {
                kiaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                fyb E = E(i);
                bia biaVar = this.h;
                qub qubVar = biaVar.w2;
                boolean z = E != null && biaVar.O1.h((long) E.id) >= 0;
                cia ciaVar = kiaVar.b;
                int i2 = kiaVar.f;
                wf0 wf0Var = kiaVar.a;
                TextView textView = kiaVar.c;
                if (qubVar != null) {
                    iqb O0 = gg7.w1(i2).O0(Long.valueOf(-qubVar.id));
                    if (qubVar.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (O0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (O0.monoforum) {
                        j = 0;
                        textView.setText(gg7.w1(i2).E1(nth.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (gd2.p0(O0)) {
                        wf0Var.setAnimatedEmojiDrawable(null);
                        wf0Var.setImageDrawable(null);
                        long n = nth.n(E.from_id);
                        if (nth.D(n)) {
                            s8d b2 = gg7.w1(i2).b2(Long.valueOf(n));
                            bwe.X(textView, ave.d5, kiaVar.h);
                            ciaVar.p(b2);
                            if (b2 != null) {
                                textView.setText(uv2.m(0, b2.first_name, b2.last_name));
                            } else {
                                textView.setText("");
                            }
                            wf0Var.g(b2, ciaVar);
                            wf0Var.setRoundRadius(pm.M(28.0f));
                        } else {
                            iqb O02 = gg7.w1(i2).O0(Long.valueOf(n));
                            if (O02 != null) {
                                textView.setText(O02.title);
                            } else {
                                textView.setText("");
                            }
                            ciaVar.o(O02);
                            wf0Var.g(O0, ciaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        wf0Var.setImageDrawable(null);
                        wf0Var.setAnimatedEmojiDrawable(new en(13, zhf.w0, E.icon_emoji_id));
                    } else {
                        wf0Var.setAnimatedEmojiDrawable(null);
                        uq4 uq4Var = new uq4(E.icon_color);
                        g66 g66Var = new g66(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        g66Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        g66Var.i = 1.8f;
                        in2 in2Var = new in2(uq4Var, g66Var, 0, 0);
                        in2Var.x = true;
                        wf0Var.setImageDrawable(in2Var);
                    }
                    wf0Var.setRoundRadius((O0 == null || !O0.forum || z) ? pm.M(28.0f) : pm.M(16.0f));
                    kiaVar.d = qubVar.id;
                    kiaVar.e = E.id;
                }
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            kia kiaVar = new kia(context, this.h.K0);
            kiaVar.setLayoutParams(new dc9(-1, pm.M(100.0f)));
            view = kiaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new dc9(-1, a.getCurrentActionBarHeight()));
        }
        return new bb9(view);
    }
}
