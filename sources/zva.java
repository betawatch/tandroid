// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zva extends on9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ bwa h;

    public zva(bwa bwaVar, Context context) {
        this.h = bwaVar;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f != 1;
    }

    public final TLRPC.TL_forumTopic E(int i) {
        int i2 = i - 1;
        if (this.d) {
            i2 = i - 2;
        }
        ArrayList arrayList = this.f;
        if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return (TLRPC.TL_forumTopic) this.f.get(i2);
    }

    @Override // un9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // un9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        long j;
        if (qo9Var.f == 0) {
            lwa lwaVar = (lwa) qo9Var.a;
            if (i == 1 && this.d) {
                lwaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                bwa bwaVar = this.h;
                TLRPC.Dialog dialog = bwaVar.w2;
                boolean z = E != null && bwaVar.O1.h((long) E.id) >= 0;
                cwa cwaVar = lwaVar.b;
                int i2 = lwaVar.f;
                vg0 vg0Var = lwaVar.a;
                TextView textView = lwaVar.c;
                if (dialog != null) {
                    TLRPC.Chat O0 = wp7.w1(i2).O0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (O0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (O0.monoforum) {
                        j = 0;
                        textView.setText(wp7.w1(i2).E1(cm3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (xg2.p0(O0)) {
                        vg0Var.setAnimatedEmojiDrawable(null);
                        vg0Var.setImageDrawable(null);
                        long n = cm3.n(E.from_id);
                        if (cm3.D(n)) {
                            TLRPC.User b2 = wp7.w1(i2).b2(Long.valueOf(n));
                            hrd.X(textView, fqd.d5, lwaVar.h);
                            cwaVar.q(b2);
                            if (b2 != null) {
                                textView.setText(a03.m(0, b2.first_name, b2.last_name));
                            } else {
                                textView.setText("");
                            }
                            vg0Var.g(b2, cwaVar);
                            vg0Var.setRoundRadius(an.M(28.0f));
                        } else {
                            TLRPC.Chat O02 = wp7.w1(i2).O0(Long.valueOf(n));
                            if (O02 != null) {
                                textView.setText(O02.title);
                            } else {
                                textView.setText("");
                            }
                            cwaVar.p(O02);
                            vg0Var.g(O0, cwaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        vg0Var.setImageDrawable(null);
                        vg0Var.setAnimatedEmojiDrawable(new pn(13, aee.w0, E.icon_emoji_id));
                    } else {
                        vg0Var.setAnimatedEmojiDrawable(null);
                        fx4 fx4Var = new fx4(E.icon_color);
                        nf6 nf6Var = new nf6(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        nf6Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        nf6Var.i = 1.8f;
                        jr2 jr2Var = new jr2(fx4Var, nf6Var, 0, 0);
                        jr2Var.x = true;
                        vg0Var.setImageDrawable(jr2Var);
                    }
                    vg0Var.setRoundRadius((O0 == null || !O0.forum || z) ? an.M(28.0f) : an.M(16.0f));
                    lwaVar.d = dialog.id;
                    lwaVar.e = E.id;
                }
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            lwa lwaVar = new lwa(context, this.h.K0);
            lwaVar.setLayoutParams(new co9(-1, an.M(100.0f)));
            view = lwaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new co9(-1, a.getCurrentActionBarHeight()));
        }
        return new zm9(view);
    }
}
